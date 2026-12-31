package com.newyear.mc.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.ModLoadingContext;
import org.lwjgl.glfw.GLFW;

/** 客户端：F9 控制台 / F10 倒计时开关 / 倒计时悬浮窗 / Cloth 配置页挂载。 */
public final class ClientSetup {

    public static final KeyMapping OPEN_CONSOLE = new KeyMapping(
            "key.newyear.console",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_F9,
            "key.categories.newyear");

    public static final KeyMapping TOGGLE_COUNTDOWN = new KeyMapping(
            "key.newyear.countdown",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_F10,
            "key.categories.newyear");

    private ClientSetup() {
    }

    public static void init(IEventBus modBus) {
        modBus.addListener(ClientSetup::onRegisterKeys);
        modBus.addListener(ClientSetup::onRegisterOverlays);
        MinecraftForge.EVENT_BUS.addListener(ClientSetup::onClientTick);
        registerConfigScreen();
    }

    private static void onRegisterKeys(RegisterKeyMappingsEvent event) {
        event.register(OPEN_CONSOLE);
        event.register(TOGGLE_COUNTDOWN);
    }

    private static void onRegisterOverlays(RegisterGuiOverlaysEvent event) {
        event.registerAboveAll("newyear_countdown", new CountdownHud());
    }

    private static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        while (OPEN_CONSOLE.consumeClick()) {
            if (minecraft.screen == null) {
                minecraft.setScreen(new ConsoleScreen(null));
            }
        }
        while (TOGGLE_COUNTDOWN.consumeClick()) {
            CountdownState.toggleHud();
        }
        CountdownState.tick();
    }

    private static void registerConfigScreen() {
        if (!ModList.get().isLoaded("cloth_config")) {
            return;
        }
        ModLoadingContext.get().registerExtensionPoint(
                ConfigScreenHandler.ConfigScreenFactory.class,
                () -> new ConfigScreenHandler.ConfigScreenFactory(
                        (minecraft, parent) -> ClothConfigScreen.create(parent)));
    }

    /** 从 F9 控制台跳到 Cloth 配置页；没装 Cloth 就提示一句。 */
    public static void openClothConfig(Screen parent) {
        Minecraft minecraft = Minecraft.getInstance();
        if (ModList.get().isLoaded("cloth_config")) {
            minecraft.setScreen(ClothConfigScreen.create(parent));
        } else if (minecraft.player != null) {
            minecraft.player.sendSystemMessage(Component.translatable("newyear.ui.no_cloth"));
        }
    }
}
