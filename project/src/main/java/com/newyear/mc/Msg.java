package com.newyear.mc;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;

/**
 * 提示消息统一走动作栏（物品栏上方那行），不往聊天框里刷屏。
 */
public final class Msg {

    private Msg() {
    }

    public static void action(Player player, Component text) {
        if (player != null) {
            player.displayClientMessage(text, true);
        }
    }
}
