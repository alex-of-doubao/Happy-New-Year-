package com.newyear.mc.item;

import com.newyear.mc.config.NewYearConfig;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

import java.util.List;

/** 红包：新年版右键拆开，随机给一份压岁礼。 */
public class RedEnvelopeItem extends ThemedItem {

    private static final List<ItemStack> GIFTS = List.of(
            new ItemStack(Items.EMERALD, 2),
            new ItemStack(Items.GOLD_NUGGET, 12),
            new ItemStack(Items.GOLD_INGOT, 2),
            new ItemStack(Items.DIAMOND, 1),
            new ItemStack(Items.COOKIE, 6),
            new ItemStack(Items.HONEY_BOTTLE));

    public RedEnvelopeItem(Properties properties) {
        super(properties, "red_envelope");
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (!NewYearConfig.newYear(path)) {
            if (!level.isClientSide) {
                player.sendSystemMessage(Component.translatable("message.newyear.plain_use"));
            }
            return InteractionResultHolder.pass(stack);
        }

        if (!level.isClientSide) {
            ItemStack gift = GIFTS.get(level.random.nextInt(GIFTS.size())).copy();
            if (!player.getInventory().add(gift)) {
                player.drop(gift, false);
            }
            level.playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.ITEM_PICKUP, SoundSource.PLAYERS, 1.0F, 1.6F);
            player.sendSystemMessage(Component.translatable("message.newyear.envelope", gift.getHoverName()));
            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }
}
