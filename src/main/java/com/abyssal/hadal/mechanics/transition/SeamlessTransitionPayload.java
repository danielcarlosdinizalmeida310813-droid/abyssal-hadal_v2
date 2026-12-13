package com.abyssal.hadal.mechanics.transition;

import com.abyssal.hadal.AbyssalHadal;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record SeamlessTransitionPayload() implements CustomPacketPayload {
    public static final SeamlessTransitionPayload INSTANCE = new SeamlessTransitionPayload();
    public static final CustomPacketPayload.Type<SeamlessTransitionPayload> TYPE =
            new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(AbyssalHadal.MOD_ID, "seamless"));
    public static final StreamCodec<ByteBuf, SeamlessTransitionPayload> CODEC = StreamCodec.unit(INSTANCE);

    @Override
    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
