package com.newyear.mc.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.gui.overlay.ForgeGui;
import net.minecraftforge.client.gui.overlay.IGuiOverlay;

import java.util.HashMap;
import java.util.Map;

/**
 * 新年倒计时的画面层。
 *
 * <p>只在屏幕的两个角出现：左上 / 右下。每进入一个阶段随机挑一个角放播报图（PNG 原比例缩放），
 * 信息条放另一个角；不做全屏铺盖。
 * 全屏图来自 assets/newyear/textures/gui/countdown/&lt;阶段&gt;.png
 *（构建时自动从 新年/asstes/*.png 收进来，文件名小写、空格换下划线）；没图自动退回文字。
 */
public final class CountdownHud implements IGuiOverlay {

    private static final int AMBER = 0xFFFFC46B;
    private static final int AMBER_DIM = 0xFFC9A268;
    private static final int CYAN = 0xFF9FE6FF;

    /** 边距。 */
    private static final int MARGIN = 10;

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
        if (minecraft.player == null || minecraft.options.hideGui || !CountdownState.visible()) {
            return;
        }

        long now = System.currentTimeMillis();
        boolean zero = CountdownState.stage() == CountdownState.STAGE_ZERO;
        boolean artTop = CountdownState.artTopLeft();

        String artName = null;
        if (zero) {
            artName = CountdownState.showArrival(now) ? ART_ARRIVED : ART[CountdownState.STAGE_ZERO];
        } else if (CountdownState.index() >= 0) {
            artName = ART[CountdownState.index()];
        }

        boolean drewArt = drawArt(graphics, minecraft, artName, width, height, artTop);

        if (!zero) {
            // 有图就把信息条放对侧，没图就占回同一个角
            drawStrip(graphics, minecraft, width, height, drewArt ? !artTop : artTop);
        }
    }

    /* ===================== 角落：播报图 ===================== */

    private static boolean drawArt(GuiGraphics graphics, Minecraft minecraft, String name,
                                   int width, int height, boolean topLeft) {
        if (name == null || !hasArt(minecraft, name)) {
            return false;
        }
        ResourceLocation id = new ResourceLocation("newyear", "textures/gui/countdown/" + name + ".png");

        // 素材统一 800x500，按原比例缩到角落，宽不超过屏宽 26%
        float scale = Math.min(width * 0.26F / 800.0F, height * 0.30F / 500.0F);
        int aw = Math.max(1, (int) (800 * scale));
        int ah = Math.max(1, (int) (500 * scale));
        int ax = topLeft ? MARGIN : width - aw - MARGIN;
        int ay = topLeft ? MARGIN : height - ah - MARGIN;

        graphics.blit(id, ax, ay, aw, ah, 0.0F, 0.0F, 800, 500, 800, 500);
        return true;
    }

    /* ===================== 角落：信息条 ===================== */

    private void drawStrip(GuiGraphics graphics, Minecraft minecraft, int width, int height, boolean topLeft) {
        int pw = 200;
        int ph = 34;
        int x = topLeft ? MARGIN : width - pw - MARGIN;
        int y = topLeft ? MARGIN : height - ph - MARGIN;

        graphics.fillGradient(x, y, x + pw, y + ph, 0xC0101720, 0x8C0A0F16);
        graphics.fill(x, y, x + pw, y + 1, AMBER);
        graphics.fill(x, y + ph - 1, x + pw, y + ph, 0x55FFC46B);
        graphics.fill(x, y, x + 1, y + ph, 0x33FFC46B);
        graphics.fill(x + pw - 1, y, x + pw, y + ph, 0x33FFC46B);

        Font font = minecraft.font;
        drawComponent(graphics, font, Component.translatable("newyear.countdown.title"), x + 5, y + 4, 0.7F, AMBER_DIM);
        drawRight(graphics, font, "T- " + clock(CountdownState.remaining()), x + pw - 5, y + 4, 0.7F, CYAN);
        drawCenter(graphics, font, CountdownState.word(), x + pw / 2, y + 12, 1.4F, AMBER);

        int barX = x + 5;
        int barW = pw - 10;
        int barY = y + ph - 7;
        graphics.fill(barX, barY, barX + barW, barY + 3, 0x403C5A78);
        int fill = (int) (barW * CountdownState.progress());
        if (fill > 0) {
            graphics.fill(barX, barY, barX + fill, barY + 3, AMBER);
        }
    }

    /* ===================== 工具 ===================== */

    private static String clock(long ms) {
        long v = Math.max(0L, ms);
        long h = v / 3_600_000L;
        long m = v % 3_600_000L / 60_000L;
        long s = v % 60_000L / 1_000L;
        return pad(h) + ":" + pad(m) + ":" + pad(s);
    }

    private static String pad(long value) {
        return value < 10 ? "0" + value : String.valueOf(value);
    }

    private static void drawCenter(GuiGraphics graphics, Font font, String text, int centerX, int y, float scale, int color) {
        drawInternal(graphics, font, Component.literal(text), centerX - font.width(text) * scale / 2.0F, y, scale, color);
    }

    private static void drawRight(GuiGraphics graphics, Font font, String text, int right, int y, float scale, int color) {
        drawInternal(graphics, font, Component.literal(text), right - font.width(text) * scale, y, scale, color);
    }

    private static void drawComponent(GuiGraphics graphics, Font font, Component text, int x, int y, float scale, int color) {
        drawInternal(graphics, font, text, x, y, scale, color);
    }

    private static void drawInternal(GuiGraphics graphics, Font font, Component text, float x, int y, float scale, int color) {
        graphics.pose().pushPose();
        graphics.pose().translate(x, y, 0.0F);
        graphics.pose().scale(scale, scale, 1.0F);
        graphics.drawString(font, text, 0, 0, color, true);
        graphics.pose().popPose();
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
