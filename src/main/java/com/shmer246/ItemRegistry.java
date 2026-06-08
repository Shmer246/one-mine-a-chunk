package com.shmer246;

import com.shmer246.items.Nicki;
import com.shmer246.items.OneChunkPick;
import com.shmer246.items.RemoteDetonator;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

import java.util.function.Function;

import static com.shmer246.OneMineAChunk.MOD_ID;

public class ItemRegistry {
    public static <T extends Item> T register(String name, Function<Item.Properties, T> itemFactory, Item.Properties settings) {
        // Create the item key.
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MOD_ID, name));

        // Create the item instance.
        T item = itemFactory.apply(settings.setId(itemKey));

        // Register the item.
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }
    public static void initialize(){}

    public static final Nicki GMONE = register("gnome", Nicki::new,new Item.Properties());
    public static final OneChunkPick ONE_MINE_A_CHUNK = register("oops", OneChunkPick::new,new Item.Properties());
    public static final RemoteDetonator DETONATOR = register("remote_detonator",  RemoteDetonator::new,new Item.Properties());
}


