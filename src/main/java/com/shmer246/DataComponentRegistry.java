package com.shmer246;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.DyeColor;

import java.util.function.UnaryOperator;

public class DataComponentRegistry {
    private static <T> DataComponentType<T> register(final String id, final UnaryOperator<DataComponentType.Builder<T>> builder) {
        return Registry.register(BuiltInRegistries.DATA_COMPONENT_TYPE, id, ((DataComponentType.Builder<T>)builder.apply(DataComponentType.builder())).build());
    }
    public static final DataComponentType<BlockPos> DETONATION_POS = register(
            "detonation_pos", b -> b.persistent(BlockPos.CODEC).networkSynchronized(BlockPos.STREAM_CODEC)
    );
    public static void initialize(){}

}
