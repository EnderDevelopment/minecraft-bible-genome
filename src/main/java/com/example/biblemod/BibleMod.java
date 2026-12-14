package com.example.biblemod;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.network.Filterable;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.WrittenBookItem;

/**
 * Entry point of Bible Mod. Registers the Bible item (a written book holding
 * all 66 books of the Bible as sections) and the /bible command.
 */
public class BibleMod implements ModInitializer {
    public static final String MOD_ID = "biblemod";

    public static final ResourceKey<Item> BIBLE_KEY = ResourceKey.create(
        Registries.ITEM, Identifier.fromNamespaceAndPath(MOD_ID, "bible"));

    public static final Item BIBLE = new WrittenBookItem(
        new Item.Properties()
            .stacksTo(1)
            .rarity(net.minecraft.world.item.Rarity.EPIC)
            .setId(BIBLE_KEY)
            .component(DataComponents.WRITTEN_BOOK_CONTENT, BibleBookBuilder.build()));

    @Override
    public void onInitialize() {
        Registry.register(BuiltInRegistries.ITEM, BIBLE_KEY, BIBLE);
        BibleCommands.register();
    }

    public static ItemStack createBibleStack() {
        ItemStack stack = new ItemStack(BIBLE);
        return stack;
    }
}
