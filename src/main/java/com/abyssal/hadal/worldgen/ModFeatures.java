package com.abyssal.hadal.worldgen;

import com.abyssal.hadal.AbyssalHadal;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModFeatures {
    public static final DeferredRegister<Feature<?>> FEATURES =
            DeferredRegister.create(Registries.FEATURE, AbyssalHadal.MOD_ID);

    public static final DeferredHolder<Feature<?>, HadalFissureFeature> HADAL_FISSURE =
            FEATURES.register("hadal_fissure", () -> new HadalFissureFeature(NoneFeatureConfiguration.CODEC));

    private ModFeatures() {}
}
