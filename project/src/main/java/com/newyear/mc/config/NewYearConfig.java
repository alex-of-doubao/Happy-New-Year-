package com.newyear.mc.config;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 新年MOD 配置。
 *
 * <p>两层：{@code enabled} 总开关 + 每件物品的 {@code <path>NewYear} 布尔值。
 * {@code true} = 新年版（红金配色、完整玩法），{@code false} = 平时版（素色、只看不用）。
 */
public final class NewYearConfig {

    /** 七件内容的注册路径，顺序即 F9 控制台里的显示顺序。 */
    public static final List<String> PATHS = List.of(
            "red_lantern", "spring_couplet", "fu_sign", "gift_box",
            "firecracker", "red_envelope", "nian_gao");

    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    public static final ForgeConfigSpec.BooleanValue ENABLED;
    public static final ForgeConfigSpec.BooleanValue COUNTDOWN;
    public static final Map<String, ForgeConfigSpec.BooleanValue> MODES = new LinkedHashMap<>();
    public static final ForgeConfigSpec SPEC;

    static {
        BUILDER.comment("Happy New Year! 新年MOD").push("newyear");

        ENABLED = BUILDER
                .comment("总开关：关掉后所有内容一律按「平时版」显示与运行")
                .define("enabled", true);

        BUILDER.comment("新年倒计时（按本机系统时间，目标为下一个 1 月 1 日 00:00:00）").push("countdown");
        COUNTDOWN = BUILDER
                .comment("屏幕上方倒计时悬浮窗：距新年 3 小时内自动出现，F10 可临时开关")
                .define("hud", true);
        BUILDER.pop();

        BUILDER.comment("每件内容的形态：true = 新年版，false = 平时版").push("styles");
        for (String path : PATHS) {
            MODES.put(path, BUILDER
                    .comment(commentOf(path))
                    .define(path + "NewYear", true));
        }
        BUILDER.pop();
        BUILDER.pop();
        SPEC = BUILDER.build();
    }

    private NewYearConfig() {
    }

    /** 某件内容当前是否按新年版运行。配置未加载时退回新年版，避免主菜单阶段报错。 */
    public static boolean newYear(String path) {
        try {
            if (!ENABLED.get()) {
                return false;
            }
            ForgeConfigSpec.BooleanValue value = MODES.get(path);
            return value != null && value.get();
        } catch (Throwable ignored) {
            return true;
        }
    }

    /** 按物品堆栈判断（物品/方块物品通用）。 */
    public static boolean newYear(ItemStack stack) {
        ResourceLocation id = ForgeRegistries.ITEMS.getKey(stack.getItem());
        return id != null && MODID_ID.equals(id.getNamespace()) && newYear(id.getPath());
    }

    /** 写回配置（F9 控制台改完立刻落盘）。 */
    public static void flush() {
        try {
            SPEC.save();
        } catch (Throwable ignored) {
            // 配置未加载（例如主菜单早期）时忽略
        }
    }

    public static void toggle(String path) {
        ForgeConfigSpec.BooleanValue value = MODES.get(path);
        if (value == null) {
            return;
        }
        value.set(!newYear(path));
        flush();
    }

    public static void toggleEnabled() {
        try {
            ENABLED.set(!ENABLED.get());
            flush();
        } catch (Throwable ignored) {
            // 忽略
        }
    }

    /** Cloth 配置页用：直接写入，不落盘（由 savingRunnable 统一保存）。 */
    public static void setEnabled(boolean value) {
        try {
            ENABLED.set(value);
        } catch (Throwable ignored) {
            // 忽略
        }
    }

    public static void setMode(String path, boolean newYear) {
        ForgeConfigSpec.BooleanValue value = MODES.get(path);
        if (value == null) {
            return;
        }
        try {
            value.set(newYear);
        } catch (Throwable ignored) {
            // 忽略
        }
    }

    public static boolean enabled() {
        try {
            return ENABLED.get();
        } catch (Throwable ignored) {
            return true;
        }
    }

    /** 倒计时悬浮窗是否启用（配置未加载时默认开）。 */
    public static boolean countdown() {
        try {
            return COUNTDOWN.get();
        } catch (Throwable ignored) {
            return true;
        }
    }

    public static void setCountdown(boolean value) {
        try {
            COUNTDOWN.set(value);
        } catch (Throwable ignored) {
            // 忽略
        }
    }

    private static final String MODID_ID = "newyear";

    private static String commentOf(String path) {
        switch (path) {
            case "red_lantern":
                return "红灯笼：新年版点一下会亮起";
            case "spring_couplet":
                return "春联：新年版右键切换上下联";
            case "fu_sign":
                return "福字：新年版右键切换正贴/倒贴";
            case "gift_box":
                return "礼盒：新年版右键开盒出年货";
            case "firecracker":
                return "鞭炮：新年版右键点燃放炮";
            case "red_envelope":
                return "红包：新年版右键拆红包";
            case "nian_gao":
                return "年糕：新年版吃下带一段增益";
            default:
                return path;
        }
    }
}
