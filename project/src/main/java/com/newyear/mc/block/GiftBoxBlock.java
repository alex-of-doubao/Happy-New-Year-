package com.newyear.mc.block;


import com.newyear.mc.Msg;
import com.newyear.mc.config.NewYearConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;

import java.util.List;

/** 礼盒：新年版右键开盒掉年货，开过就变成打开的礼盒。 */
public class GiftBoxBlock extends Block {

    /** 年货池。 */
    private static final List<ItemStack> LOOT = List.of(
            new ItemStack(Items.BREAD, 2),
            new ItemStack(Items.COOKIE, 4),
            new ItemStack(Items.GOLD_NUGGET, 8),
            new ItemStack(Items.EMERALD, 1),
            new ItemStack(Items.GOLD_INGOT, 1),
            new ItemStack(Items.CAKE));

    public static final BooleanProperty OPENED = BooleanProperty.create("opened");

    public GiftBoxBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(OPENED, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(OPENED);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player,
                                 InteractionHand hand, BlockHitResult hit) {
        if (!NewYearConfig.newYear("gift_box")) {
            if (!level.isClientSide && player != null) {
                Msg.action(player, Component.translatable("message.newyear.plain_block"));
            }
            return InteractionResult.PASS;
        }
        if (!level.isClientSide) {
            if (state.getValue(OPENED)) {
                if (player != null) {
                    Msg.action(player, Component.translatable("message.newyear.gift_empty"));
                }
                return InteractionResult.SUCCESS;
            }
            ItemStack gift = LOOT.get(level.random.nextInt(LOOT.size())).copy();
            popResource(level, pos.above(), gift);
            level.setBlock(pos, state.setValue(OPENED, true), 3);
            level.playSound(null, pos, SoundEvents.ARMOR_EQUIP_GENERIC, SoundSource.BLOCKS, 1.0F, 1.4F);
            if (player != null) {
                Msg.action(player, Component.translatable("message.newyear.gift_open",
                        gift.getHoverName()));
            }
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
