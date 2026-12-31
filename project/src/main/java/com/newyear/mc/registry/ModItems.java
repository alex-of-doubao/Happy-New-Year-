package com.newyear.mc.registry;

import com.newyear.mc.NewYearMod;
import com.newyear.mc.item.FirecrackerItem;
import com.newyear.mc.item.NianGaoItem;
import com.newyear.mc.item.RedEnvelopeItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/** 纯物品（非方块）。 */
public final class ModItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, NewYearMod.MODID);

    public static final RegistryObject<Item> FIRECRACKER =
            ITEMS.register("firecracker", () -> new FirecrackerItem(new Item.Properties()));

    public static final RegistryObject<Item> RED_ENVELOPE =
            ITEMS.register("red_envelope", () -> new RedEnvelopeItem(new Item.Properties()));

    public static final RegistryObject<Item> NIAN_GAO =
            ITEMS.register("nian_gao", () -> new NianGaoItem(new Item.Properties()));

    private ModItems() {
    }
}
