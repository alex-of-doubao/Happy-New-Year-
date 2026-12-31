package com.newyear.mc.client;

import com.newyear.mc.config.NewYearConfig;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

/**
 * F9 新年控制台。
 *
 * <p>一行一个内容，点一下在「新年版 / 平时版」之间切换，即改即存。
 * 底部可跳转 Cloth Config 配置页（同一份配置）。
 */
public class ConsoleScreen extends Screen {

    private static final int ROW_H = 24;

    private final Screen parent;

    public ConsoleScreen(Screen parent) {
        super(Component.translatable("newyear.ui.title"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int left = centerX - 150;
        int right = centerX + 6;
        int colW = 144;

        addRenderableWidget(Button.builder(enabledLabel(), button -> {
                    NewYearConfig.toggleEnabled();
                    rebuildWidgets();
                })
                .bounds(centerX - 100, 40, 200, 20)
                .build());

        int index = 0;
        for (String path : NewYearConfig.PATHS) {
            int x = (index % 2 == 0) ? left : right;
            int y = 70 + (index / 2) * ROW_H;
            addRenderableWidget(Button.builder(itemLabel(path), button -> {
                        NewYearConfig.toggle(path);
                        rebuildWidgets();
                    })
                    .bounds(x, y, colW, 20)
                    .build());
            index++;
        }

        // 临时调出倒计时：点一下换下一张图，关掉菜单直接看（2 秒后淡出）
        addRenderableWidget(Button.builder(Component.translatable("newyear.ui.btn.preview"), button -> {
                    CountdownState.previewNext();
                    this.onClose();
                })
                .bounds(centerX - 100, 172, 200, 20)
                .build());

        int bottom = this.height - 34;
        addRenderableWidget(Button.builder(Component.translatable("newyear.ui.btn.cloth"), button ->
                        ClientSetup.openClothConfig(this))
                .bounds(centerX - 150, bottom, colW, 20)
                .build());

        addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, button -> this.onClose())
                .bounds(centerX + 6, bottom, colW, 20)
                .build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics);

        // 红底金边：新年味儿
        graphics.fillGradient(0, 0, this.width, this.height, 0x50A00000, 0x60080000);

        super.render(graphics, mouseX, mouseY, partialTick);

        graphics.drawCenteredString(this.font, this.title, this.width / 2, 18, 0xFFD24A);
        graphics.drawCenteredString(this.font,
                Component.translatable("newyear.ui.hint"), this.width / 2, 208, 0xE8C58A);
    }

    private static Component enabledLabel() {
        return Component.translatable("newyear.ui.row",
                Component.translatable("newyear.ui.global"),
                Component.translatable(NewYearConfig.enabled()
                        ? "newyear.ui.state.newyear" : "newyear.ui.state.plain"));
    }

    private static Component itemLabel(String path) {
        return Component.translatable("newyear.ui.row",
                Component.translatable("newyear.ui.item." + path),
                Component.translatable(NewYearConfig.newYear(path)
                        ? "newyear.ui.state.newyear" : "newyear.ui.state.plain"));
    }

    @Override
    public void onClose() {
        this.minecraft.setScreen(this.parent);
    }
}
