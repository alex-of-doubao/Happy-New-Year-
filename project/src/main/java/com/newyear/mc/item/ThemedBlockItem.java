package com.newyear.mc.item;

import com.newyear.mc.config.NewYearConfig;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/** 方块物品版的双形态：名称、光效、提示行跟着 平时/新年 走。 */
public class ThemedBlockItem extends BlockItem {

    private final String path;

    public ThemedBlockItem(Block block, Properties properties, String path) {
        super(block, properties);
        this.path = path;
    }

    public String getPath() {
        return path;
    }

    @Override
    public Component getName(ItemStack stack) {
        return Component.translatable("block.newyear." + path
                + (NewYearConfig.newYear(path) ? "" : ".plain"));
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return NewYearConfig.newYear(path) || super.isFoil(stack);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level,
                                List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable(NewYearConfig.newYear(path)
                        ? "item.newyear.mode.newyear" : "item.newyear.mode.plain")
                .withStyle(NewYearConfig.newYear(path) ? ChatFormatting.GOLD : ChatFormatting.DARK_GRAY));
        super.appendHoverText(stack, level, tooltip, flag);
    }
}
