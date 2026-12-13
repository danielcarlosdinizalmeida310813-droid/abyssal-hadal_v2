package com.abyssal.hadal.worldgen;

import com.abyssal.hadal.AbyssalHadal;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;

public final class ModDimensions {
    public static final ResourceKey<Level> HADAL_TRENCH = ResourceKey.create(Registries.DIMENSION,
            ResourceLocation.fromNamespaceAndPath(AbyssalHadal.MOD_ID, "hadal_trench"));

    private ModDimensions() {}
}
