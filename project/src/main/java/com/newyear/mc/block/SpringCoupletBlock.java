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

/** 春联：新年版右键在上下联之间切换。 */
public class SpringCoupletBlock extends Block {

    /** false = 上联，true = 下联。 */
    public static final BooleanProperty SECOND = BooleanProperty.create("second");

    public SpringCoupletBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(SECOND, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(SECOND);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player,
                                 InteractionHand hand, BlockHitResult hit) {
        if (!NewYearConfig.newYear("spring_couplet")) {
            if (!level.isClientSide && player != null) {
                Msg.action(player, Component.translatable("message.newyear.plain_block"));
            }
            return InteractionResult.PASS;
        }
        if (!level.isClientSide) {
            boolean second = state.getValue(SECOND);
            level.setBlock(pos, state.setValue(SECOND, !second), 3);
            level.playSound(null, pos, SoundEvents.BOOK_PAGE_TURN, SoundSource.BLOCKS, 1.0F, 1.0F);
            if (player != null) {
                Msg.action(player, Component.translatable(second
                        ? "message.newyear.couplet_upper" : "message.newyear.couplet_lower"));
            }
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
