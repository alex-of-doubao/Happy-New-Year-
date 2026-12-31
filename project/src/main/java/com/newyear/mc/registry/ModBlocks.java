package com.newyear.mc.registry;

import com.newyear.mc.NewYearMod;
import com.newyear.mc.block.FuSignBlock;
import com.newyear.mc.block.GiftBoxBlock;
import com.newyear.mc.block.RedLanternBlock;
import com.newyear.mc.block.SpringCoupletBlock;
import com.newyear.mc.item.ThemedBlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/** 方块与对应的方块物品。 */
public final class ModBlocks {

    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, NewYearMod.MODID);

    public static final DeferredRegister<Item> BLOCK_ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, NewYearMod.MODID);

    public static final RegistryObject<Block> RED_LANTERN = BLOCKS.register("red_lantern",
            () -> new RedLanternBlock(BlockBehaviour.Properties.of()
                    .strength(0.3F)
                    .sound(SoundType.LANTERN)
                    .lightLevel(state -> state.getValue(RedLanternBlock.LIT) ? 15 : 3)));

    public static final RegistryObject<Block> SPRING_COUPLET = BLOCKS.register("spring_couplet",
            () -> new SpringCoupletBlock(BlockBehaviour.Properties.of()
                    .strength(0.2F)
                    .sound(SoundType.WOOL)));

    public static final RegistryObject<Block> FU_SIGN = BLOCKS.register("fu_sign",
            () -> new FuSignBlock(BlockBehaviour.Properties.of()
                    .strength(0.2F)
                    .sound(SoundType.WOOL)));

    public static final RegistryObject<Block> GIFT_BOX = BLOCKS.register("gift_box",
            () -> new GiftBoxBlock(BlockBehaviour.Properties.of()
                    .strength(0.6F)
                    .sound(SoundType.WOOD)));

    public static final RegistryObject<Item> RED_LANTERN_ITEM =
            BLOCK_ITEMS.register("red_lantern",
                    () -> new ThemedBlockItem(RED_LANTERN.get(), new Item.Properties(), "red_lantern"));

    public static final RegistryObject<Item> SPRING_COUPLET_ITEM =
            BLOCK_ITEMS.register("spring_couplet",
                    () -> new ThemedBlockItem(SPRING_COUPLET.get(), new Item.Properties(), "spring_couplet"));

    public static final RegistryObject<Item> FU_SIGN_ITEM =
            BLOCK_ITEMS.register("fu_sign",
                    () -> new ThemedBlockItem(FU_SIGN.get(), new Item.Properties(), "fu_sign"));

    public static final RegistryObject<Item> GIFT_BOX_ITEM =
            BLOCK_ITEMS.register("gift_box",
                    () -> new ThemedBlockItem(GIFT_BOX.get(), new Item.Properties(), "gift_box"));

    private ModBlocks() {
    }
}
