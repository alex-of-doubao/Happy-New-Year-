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

/** 红灯笼：新年版右键点亮/熄灭。 */
public class RedLanternBlock extends Block {

    public static final BooleanProperty LIT = BooleanProperty.create("lit");

    public RedLanternBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(LIT, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(LIT);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player,
                                 InteractionHand hand, BlockHitResult hit) {
        if (!NewYearConfig.newYear("red_lantern")) {
            if (!level.isClientSide && player != null) {
                Msg.action(player, Component.translatable("message.newyear.plain_block"));
            }
            return InteractionResult.PASS;
        }
        if (!level.isClientSide) {
            boolean lit = state.getValue(LIT);
            level.setBlock(pos, state.setValue(LIT, !lit), 3);
            level.playSound(null, pos, lit ? SoundEvents.LANTERN_BREAK : SoundEvents.LANTERN_PLACE,
                    SoundSource.BLOCKS, 1.0F, lit ? 1.2F : 0.9F);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
