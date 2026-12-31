package com.newyear.mc;

import com.newyear.mc.client.ClientSetup;
import com.newyear.mc.config.NewYearConfig;
import com.newyear.mc.registry.ModBlocks;
import com.newyear.mc.registry.ModCreativeTabs;
import com.newyear.mc.registry.ModItems;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Happy New Year! 新年MOD —— Forge 1.20.1。
 *
 * <p>七件可交互内容，每件都有「平时版」和「新年版」两种形态：
 * 红灯笼、春联、福字、礼盒、鞭炮、红包、年糕。
 * 版本由配置决定，F9 控制台或 Cloth Config 配置页随时切换。
 */
@Mod(NewYearMod.MODID)
public class NewYearMod {

    public static final String MODID = "newyear";
    public static final Logger LOGGER = LoggerFactory.getLogger(MODID);

    public NewYearMod() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModBlocks.BLOCKS.register(modBus);
        ModBlocks.BLOCK_ITEMS.register(modBus);
        ModItems.ITEMS.register(modBus);
        ModCreativeTabs.TABS.register(modBus);

        // COMMON：主菜单阶段就能读到值，F9 控制台与 Cloth 页共用同一份
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, NewYearConfig.SPEC);

        if (FMLEnvironment.dist == Dist.CLIENT) {
            ClientSetup.init(modBus);
        }
    }
}
