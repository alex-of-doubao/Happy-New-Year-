package com.newyear.mc.client;

import com.newyear.mc.config.NewYearConfig;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/**
 * Cloth Config 辅助的图形配置页：和 F9 控制台读写同一份配置。
 * 装 Cloth 才生效（本模组已 JAR-IN-JAR 内置）。
 */
public final class ClothConfigScreen {

    private ClothConfigScreen() {
    }

    public static Screen create(Screen parent) {
        ConfigBuilder builder = ConfigBuilder.create()
                .setParentScreen(parent)
                .setTitle(Component.translatable("newyear.config.title"))
                .setSavingRunnable(NewYearConfig::flush);

        ConfigEntryBuilder entries = builder.entryBuilder();

        ConfigCategory general = builder.getOrCreateCategory(
                Component.translatable("newyear.config.category.general"));
        general.addEntry(entries
                .startBooleanToggle(Component.translatable("newyear.config.enabled"), NewYearConfig.enabled())
                .setDefaultValue(true)
                .setTooltip(Component.translatable("newyear.config.enabled.tip"))
                .setSaveConsumer(NewYearConfig::setEnabled)
                .build());
        general.addEntry(entries
                .startBooleanToggle(Component.translatable("newyear.config.countdown"), NewYearConfig.countdown())
                .setDefaultValue(true)
                .setTooltip(Component.translatable("newyear.config.countdown.tip"))
                .setSaveConsumer(NewYearConfig::setCountdown)
                .build());

        ConfigCategory items = builder.getOrCreateCategory(
                Component.translatable("newyear.config.category.items"));
        for (String path : NewYearConfig.PATHS) {
            items.addEntry(entries
                    .startBooleanToggle(Component.translatable("newyear.ui.item." + path),
                            NewYearConfig.newYear(path))
                    .setDefaultValue(true)
                    .setTooltip(Component.translatable("newyear.config.item.tip"))
                    .setSaveConsumer(value -> NewYearConfig.setMode(path, value))
                    .build());
        }

        return builder.build();
    }
}
