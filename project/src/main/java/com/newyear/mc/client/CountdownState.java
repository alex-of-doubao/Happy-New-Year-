package com.newyear.mc.client;

import com.newyear.mc.config.NewYearConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;

import java.time.LocalDate;
import java.time.ZoneId;

/**
 * 流浪地球风格的新年倒计时状态机。
 *
 * <p>以本机系统时间为准，目标是"下一个 1 月 1 日 00:00:00"（现在是 2026 年，即 2027-01-01）。
 * 播报序列与 asstes 里的阶段图一一对应：
 * 3 HOURS → 2 HOURS → 1 HOURS → 30 MINUTES → 20 MINUTES → 10 MINUTES → 1 MINUTES →
 * 30 SECONDS → 20 SECONDS → 10 SECONDS → 3 SECONDS → 2 SECONDS → 1 SECONDS → ZORE... → 2027！
 */
public final class CountdownState {

    /** 每个阶段显示的大字，顺序即播报顺序。 */
    public static final String[] WORDS = {
            "3 HOURS", "2 HOURS", "1 HOURS",
            "30 MINUTES", "20 MINUTES", "10 MINUTES",
            "1 MINUTES",
            "30 SECONDS", "20 SECONDS", "10 SECONDS", "3 SECONDS", "2 SECONDS", "1 SECONDS",
            "ZORE..."
    };

    /** 每阶段的触发阈值（剩余毫秒），与 WORDS 前 13 项一一对应。 */
    private static final long[] THRESHOLD_MS = {
            10_800_000L, 7_200_000L, 3_600_000L,
            1_800_000L, 1_200_000L, 600_000L,
            60_000L,
            30_000L, 20_000L, 10_000L, 3_000L, 2_000L, 1_000L
    };

    /** 还没进入 3 小时窗口。 */
    public static final int STAGE_STANDBY = -1;
    /** ZORE 阶段：跨过 0 点的那一下。 */
    public static final int STAGE_ZERO = 13;

    /** ZORE 图停留多久之后换成「2027 已抵达」。 */
    private static final long ZERO_MS = 1_200L;
    /** 跨年后整块字幕停留多久。 */
    private static final long CROSSED_MS = 12_000L;
    /** 倒计时窗口 = 3 小时。 */
    public static final long WINDOW_MS = 10_800_000L;

    private static int targetYear = LocalDate.now().getYear() + 1;
    private static long target = computeTarget();

    private static int stage = -2;
    private static long stageAt = 0L;
    private static long crossedAt = -1L;
    private static boolean hudOn = true;

    /** 每进一个阶段随机挑一个角：true = 左上，false = 右下。 */
    private static final java.util.Random RANDOM = new java.util.Random();
    private static boolean artTopLeft = true;

    /** 预览下标：0..13 对应 ART，14 = 跨年图；-1 = 没有预览。 */
    private static int previewArt = -1;
    private static long previewAt = 0L;
    /** 预览状态最多保留这么久（画面早已淡完，只是清掉状态）。 */
    private static final long PREVIEW_TTL_MS = 6_000L;
    /** 预览里「2027 已抵达」那张图的下标。 */
    public static final int PREVIEW_ARRIVED = 14;

    private CountdownState() {
    }

    private static long computeTarget() {
        return LocalDate.of(targetYear, 1, 1)
                .atStartOfDay(ZoneId.systemDefault())
                .toInstant().toEpochMilli();
    }

    public static int year() {
        return targetYear;
    }

    public static long remaining() {
        return target - System.currentTimeMillis();
    }

    public static int stage() {
        return stage;
    }

    /** 0..12 = 播报阶段，13 = ZORE，其它 = 无。 */
    public static int index() {
        return stage >= 0 && stage < WORDS.length ? stage : -1;
    }

    public static String word() {
        int i = index();
        return i < 0 ? "STANDBY" : WORDS[i];
    }

    /** 倒计时进度 0..1（3 小时窗口内）。 */
    public static double progress() {
        long remain = remaining();
        double p = 1.0D - (remain / (double) WINDOW_MS);
        if (p < 0) {
            return 0;
        }
        return Math.min(p, 1.0D);
    }

    public static boolean hudOn() {
        return hudOn;
    }

    /** 整个悬浮窗是否该显示。 */
    public static boolean visible() {
        if (!hudOn || !NewYearConfig.countdown()) {
            return false;
        }
        if (stage == STAGE_ZERO) {
            return System.currentTimeMillis() - crossedAt < CROSSED_MS;
        }
        return stage >= 0 && stage < STAGE_ZERO;
    }

    public static boolean crossedRecently(long now) {
        return stage == STAGE_ZERO && crossedAt > 0 && now - crossedAt < CROSSED_MS;
    }

    /** ZORE 图之后，是否该换成「2027 已抵达」。 */
    public static boolean showArrival(long now) {
        return stage == STAGE_ZERO && crossedAt > 0 && now - crossedAt >= ZERO_MS;
    }

    /** 当前这一阶段，播报图放左上（true）还是右下（false），每阶段随机。 */
    public static boolean artTopLeft() {
        return artTopLeft;
    }

    /**
     * 当前该显示的那张播报图的起始时刻（毫秒），没有可显示的图时返回 -1。
     * 画面层据此算「已显示多久」，从而决定停留与淡出。
     */
    public static long artSince(long now) {
        if (stage == STAGE_ZERO) {
            if (crossedAt <= 0L) {
                return -1L;
            }
            // 先闪 0second，之后换成「2027 已抵达」；两张图各自重新计时
            return showArrival(now) ? crossedAt + ZERO_MS : crossedAt;
        }
        if (stage >= 0 && stage < STAGE_ZERO) {
            return stageAt;
        }
        return -1L;
    }

    /** 每个客户端 tick 调用：检测阶段跳变，播音效、发字幕。 */
    public static void tick() {
        long now = System.currentTimeMillis();
        rolloverIfNeeded(now);
        int next = stageOf(remaining());        if (next == stage) {
            return;
        }
        int prev = stage;
        stage = next;
        stageAt = now;
        artTopLeft = RANDOM.nextBoolean();

        if (next == STAGE_ZERO) {
            crossedAt = now;
            playZero();
            notifyPlayer(WORDS[WORDS.length - 1] + " " + targetYear);
        } else if (prev != -2 && next >= 0 && next < WORDS.length) {
            playStage(next);
            notifyPlayer(WORDS[next]);
        }
    }

    /**
     * 每个 tick 校准目标。目标必须是「当前时间之后的下一个 1 月 1 日 00:00」，但：
     *
     * <ul>
     *   <li>跨年播报（ZORE → 2027）期间一律不动，否则 2027 那张图会被直接跳过；</li>
     *   <li>播报结束后才把目标推到下一年，不会整年卡在 ZORE；</li>
     *   <li>目标比「下一个 1 月 1 日」还晚时（系统时间被往回拨）立即重算，阶段清空重判，
     *       所以把时间改回去还能再走一轮，不会"弹一次就再也不弹"。</li>
     * </ul>
     */
    private static void rolloverIfNeeded(long now) {
        int year = LocalDate.now().getYear() + 1;
        long nextJan1 = LocalDate.of(year, 1, 1)
                .atStartOfDay(ZoneId.systemDefault())
                .toInstant().toEpochMilli();

        boolean celebrating = crossedAt > 0L && now - crossedAt <= CROSSED_MS;
        if (celebrating) {
            return;
        }

        boolean advance;
        if (crossedAt > 0L) {
            advance = true;                 // 播报已收完，推进到下一年
        } else {
            advance = target > nextJan1;    // 还没播报：只在目标明显不合理时纠正
        }

        if (advance && nextJan1 != target) {
            target = nextJan1;
            targetYear = year;
            stage = -2;
            crossedAt = -1L;
        }
    }

    private static int stageOf(long remain) {
        if (remain <= 0L) {
            return STAGE_ZERO;
        }
        // 阈值是从大到小排列的：要取「最后一个仍然满足 remain <= 阈值」的档，
        // 也就是最紧的那一档。只取第一个匹配项的话，整个 3 小时窗口都会停在 3 HOURS。
        int stage = STAGE_STANDBY;
        for (int i = 0; i < THRESHOLD_MS.length; i++) {
            if (remain <= THRESHOLD_MS[i]) {
                stage = i;
            } else {
                break;
            }
        }
        return stage;
    }

    /**
     * F9 菜单的「临时调出倒计时」：按一次换下一张播报图并立刻闪一次
     * （与自动播报同款：停留 2 秒 + 淡出，位置随机挑角）。
     */
    public static void previewNext() {
        previewArt = previewArt < 0 ? 0 : (previewArt + 1) % (PREVIEW_ARRIVED + 1);
        previewAt = System.currentTimeMillis();
        artTopLeft = RANDOM.nextBoolean();
    }

    /** 当前预览的图片下标（0..13 对应 ART，14 = 跨年图），没有预览返回 -1。 */
    public static int previewIndex(long now) {
        if (previewArt < 0 || now - previewAt > PREVIEW_TTL_MS) {
            return -1;
        }
        return previewArt;
    }

    /** 本次预览的起始时刻（毫秒）。 */
    public static long previewSince() {
        return previewAt;
    }

    /** F10：临时开关悬浮窗（不写配置）。 */
    public static void toggleHud() {
        hudOn = !hudOn;
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player != null) {
            minecraft.player.displayClientMessage(
                    Component.translatable(hudOn ? "newyear.countdown.hud_on" : "newyear.countdown.hud_off"), true);
        }
    }

    private static void notifyPlayer(String text) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player != null) {
            minecraft.player.displayClientMessage(Component.literal(text), true);
        }
    }

    private static void playStage(int index) {
        Minecraft minecraft = Minecraft.getInstance();
        try {
            minecraft.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.NOTE_BLOCK_BELL, 1.0F));
            if (index >= 7) {
                minecraft.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.NOTE_BLOCK_CHIME, 1.3F));
            }
        } catch (Throwable ignored) {
            // 音频设备异常不影响画面
        }
    }

    private static void playZero() {
        Minecraft minecraft = Minecraft.getInstance();
        try {
            minecraft.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.BELL_BLOCK, 0.6F));
            minecraft.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.FIREWORK_ROCKET_BLAST, 1.0F));
        } catch (Throwable ignored) {
            // 忽略
        }
    }
}
