package com.abyssal.hadal.blocks;

import com.abyssal.hadal.AbyssalHadal;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(AbyssalHadal.MOD_ID);

    public static final DeferredBlock<Block> HADAL_BASALT = BLOCKS.registerSimpleBlock("hadal_basalt",
            BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK)
                    .strength(4.0F, 12.0F).requiresCorrectToolForDrops().sound(SoundType.BASALT));

    public static final DeferredBlock<Block> ABYSSAL_BASALT = BLOCKS.registerSimpleBlock("abyssal_basalt",
            BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY)
                    .strength(3.0F, 9.0F).requiresCorrectToolForDrops().sound(SoundType.BASALT));

    public static final DeferredBlock<Block> ORGANIC_SEDIMENT = BLOCKS.registerSimpleBlock("organic_sediment",
            BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BROWN)
                    .strength(0.7F).sound(SoundType.MUD));

    private ModBlocks() {}
}
