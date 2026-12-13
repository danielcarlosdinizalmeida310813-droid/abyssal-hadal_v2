package com.abyssal.hadal.items;

import com.abyssal.hadal.AbyssalHadal;
import com.abyssal.hadal.blocks.ModBlocks;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(AbyssalHadal.MOD_ID);

    public static final DeferredItem<BlockItem> HADAL_BASALT = ITEMS.register("hadal_basalt",
            () -> new BlockItem(ModBlocks.HADAL_BASALT.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ABYSSAL_BASALT = ITEMS.register("abyssal_basalt",
            () -> new BlockItem(ModBlocks.ABYSSAL_BASALT.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ORGANIC_SEDIMENT = ITEMS.register("organic_sediment",
            () -> new BlockItem(ModBlocks.ORGANIC_SEDIMENT.get(), new Item.Properties()));

    private ModItems() {}
}
