package com.newyear.mc.registry;

import com.newyear.mc.NewYearMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

/** 创造标签「Happy New Year!」。 */
public final class ModCreativeTabs {

    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, NewYearMod.MODID);

    public static final RegistryObject<CreativeModeTab> MAIN = TABS.register("main",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.newyear"))
                    .icon(() -> new ItemStack(ModItems.NIAN_GAO.get()))
                    .displayItems((params, output) -> {
                        output.accept(ModBlocks.RED_LANTERN_ITEM.get());
                        output.accept(ModBlocks.SPRING_COUPLET_ITEM.get());
                        output.accept(ModBlocks.FU_SIGN_ITEM.get());
                        output.accept(ModBlocks.GIFT_BOX_ITEM.get());
                        output.accept(ModItems.FIRECRACKER.get());
                        output.accept(ModItems.RED_ENVELOPE.get());
                        output.accept(ModItems.NIAN_GAO.get());
                    })
                    .build());

    private ModCreativeTabs() {
    }
}
