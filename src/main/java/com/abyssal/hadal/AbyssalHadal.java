package com.abyssal.hadal;

import com.abyssal.hadal.blocks.ModBlocks;
import com.abyssal.hadal.config.AbyssalConfig;
import com.abyssal.hadal.create_integration.DeepSeasCompat;
import com.abyssal.hadal.items.ModCreativeTabs;
import com.abyssal.hadal.items.ModItems;
import com.abyssal.hadal.mechanics.transition.ModNetwork;
import com.abyssal.hadal.worldgen.ModFeatures;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

@Mod(AbyssalHadal.MOD_ID)
public class AbyssalHadal {
    public static final String MOD_ID = "abyssal_hadal";

    public AbyssalHadal(IEventBus modBus, ModContainer container) {
        container.registerConfig(ModConfig.Type.COMMON, AbyssalConfig.COMMON_SPEC);
        container.registerConfig(ModConfig.Type.CLIENT, AbyssalConfig.CLIENT_SPEC);

        ModBlocks.BLOCKS.register(modBus);
        ModItems.ITEMS.register(modBus);
        ModCreativeTabs.TABS.register(modBus);
        ModFeatures.FEATURES.register(modBus);

        modBus.addListener(ModNetwork::register);
        modBus.addListener((FMLCommonSetupEvent e) -> e.enqueueWork(DeepSeasCompat::init));
    }
}
