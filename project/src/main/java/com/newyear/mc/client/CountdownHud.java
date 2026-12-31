package com.newyear.mc.client;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.gui.overlay.ForgeGui;
import net.minecraftforge.client.gui.overlay.IGuiOverlay;

import java.util.HashMap;
import java.util.Map;

/**
 * 新年倒计时的画面层：只在阶段切换时闪一张播报图。
 *
 * <p>不常驻、不显示文字 / 计时 / 进度条，倒计时本身在后台跑（见 {@link CountdownState}）。
 * 每进入一个阶段随机挑一个角（左上或右下）贴图，<b>停留 2 秒后透明度淡出</b>，
 * 之后屏幕上什么都不留，直到下一个阶段。
 *
 * <p>图来自 assets/newyear/textures/gui/countdown/&lt;阶段&gt;.png
 *（构建时自动从 新年/asstes/*.png 收进来，文件名小写、空格换下划线）；没图就什么也不画。
 */
public final class CountdownHud implements IGuiOverlay {

    /** 边距。 */
    private static final int MARGIN = 10;

    /** 每张播报图停留时长（毫秒）。 */
    private static final long HOLD_MS = 2_000L;
    /** 停留结束后的淡出时长（毫秒）。 */
    private static final long FADE_MS = 600L;

    /** 与 CountdownState.WORDS 一一对应的美术文件名（不含扩展名）。 */
    private static final String[] ART = {
            "3hours", "2hours", "1hours",
            "30minutes", "20minutes", "10minutes",
            "1minute",
            "30seconds", "20seconds", "10seconds", "3seconds", "2seconds", "1second",
            "0second"
    };

    /** 跨年后的那张图。 */
    private static final String ART_ARRIVED = "2027_has_arrived";

    private static final Map<String, Boolean> ART_CACHE = new HashMap<>();

    @Override
    public void render(ForgeGui gui, GuiGraphics graphics, float partialTick, int width, int height) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || minecraft.options.hideGui) {
            return;
        }

        long now = System.currentTimeMillis();

        // 1) F9 里手动调出来的预览：优先显示，同样 2 秒 + 淡出
        int preview = CountdownState.previewIndex(now);
        if (preview >= 0) {
            float previewAlpha = alphaAt(now - CountdownState.previewSince());
            if (previewAlpha > 0.0F) {
                String previewName = preview == CountdownState.PREVIEW_ARRIVED ? ART_ARRIVED : ART[preview];
                drawArt(graphics, minecraft, previewName, width, height, CountdownState.artTopLeft(), previewAlpha);
            }
            return;
        }

        // 2) 自动播报：只在阶段切换后的那一小段时间里出现
        if (!CountdownState.visible()) {
            return;
        }

        long since = CountdownState.artSince(now);
        if (since < 0L) {
            return;
        }

        float alpha = alphaAt(now - since);
        if (alpha <= 0.0F) {
            return;
        }

        String artName;
        if (CountdownState.stage() == CountdownState.STAGE_ZERO) {
            artName = CountdownState.showArrival(now) ? ART_ARRIVED : ART[CountdownState.STAGE_ZERO];
        } else {
            int index = CountdownState.index();
            if (index < 0) {
                return;
            }
            artName = ART[index];
        }

        drawArt(graphics, minecraft, artName, width, height, CountdownState.artTopLeft(), alpha);
    }

    /** 已显示 elapsed 毫秒时的不透明度：前 2 秒不透明，之后 0.6 秒线性淡出。 */
    private static float alphaAt(long elapsed) {
        if (elapsed < 0L || elapsed >= HOLD_MS + FADE_MS) {
            return 0.0F;
        }
        if (elapsed <= HOLD_MS) {
            return 1.0F;
        }
        return 1.0F - (elapsed - HOLD_MS) / (float) FADE_MS;
    }

    /* ===================== 角落：播报图 ===================== */

    private static void drawArt(GuiGraphics graphics, Minecraft minecraft, String name,
                                int width, int height, boolean topLeft, float alpha) {
        if (!hasArt(minecraft, name)) {
            return;
        }
        ResourceLocation id = new ResourceLocation("newyear", "textures/gui/countdown/" + name + ".png");

        // 素材统一 800x500，按原比例缩到角落，宽不超过屏宽 26%
        float scale = Math.min(width * 0.26F / 800.0F, height * 0.30F / 500.0F);
        int aw = Math.max(1, (int) (800 * scale));
        int ah = Math.max(1, (int) (500 * scale));
        int ax = topLeft ? MARGIN : width - aw - MARGIN;
        int ay = topLeft ? MARGIN : height - ah - MARGIN;

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, alpha);
        graphics.blit(id, ax, ay, aw, ah, 0.0F, 0.0F, 800, 500, 800, 500);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.disableBlend();
    }

    private static boolean hasArt(Minecraft minecraft, String name) {
        Boolean cached = ART_CACHE.get(name);
        if (cached != null) {
            return cached;
        }
        boolean exists;
        try {
            exists = minecraft.getResourceManager()
                    .getResource(new ResourceLocation("newyear", "textures/gui/countdown/" + name + ".png"))
                    .isPresent();
        } catch (Throwable ignored) {
            exists = false;
        }
        ART_CACHE.put(name, exists);
        return exists;
    }
}
