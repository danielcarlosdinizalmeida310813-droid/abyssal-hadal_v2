package com.abyssal.hadal.items;

import com.abyssal.hadal.AbyssalHadal;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, AbyssalHadal.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN = TABS.register("main",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup." + AbyssalHadal.MOD_ID))
                    .icon(() -> new ItemStack(ModItems.HADAL_BASALT.get()))
                    .displayItems((params, out) -> {
                        out.accept(ModItems.HADAL_BASALT.get());
                        out.accept(ModItems.ABYSSAL_BASALT.get());
                        out.accept(ModItems.ORGANIC_SEDIMENT.get());
                    })
                    .build());

    private ModCreativeTabs() {}
}
