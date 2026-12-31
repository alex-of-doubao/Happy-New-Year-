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
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;

/** 福字：新年版右键在正贴/倒贴之间切换。 */
public class FuSignBlock extends Block {

    public static final BooleanProperty UPSIDE_DOWN = BooleanProperty.create("upside_down");

    public FuSignBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(UPSIDE_DOWN, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(UPSIDE_DOWN);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player,
                                 InteractionHand hand, BlockHitResult hit) {
        if (!NewYearConfig.newYear("fu_sign")) {
            if (!level.isClientSide && player != null) {
                Msg.action(player, Component.translatable("message.newyear.plain_block"));
            }
            return InteractionResult.PASS;
        }
        if (!level.isClientSide) {
            boolean upside = state.getValue(UPSIDE_DOWN);
            level.setBlock(pos, state.setValue(UPSIDE_DOWN, !upside), 3);
            level.playSound(null, pos, SoundEvents.ITEM_FRAME_ROTATE_ITEM, SoundSource.BLOCKS, 1.0F, 1.0F);
            if (player != null) {
                Msg.action(player, Component.translatable(upside
                        ? "message.newyear.fu_normal" : "message.newyear.fu_upside"));
            }
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
