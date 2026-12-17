package com.example.examplemod.item;

import com.example.examplemod.ExampleMod;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class SmithingTemplates {
    public static final DeferredRegister.Items SMITHINGTEMPLATE = DeferredRegister.createItems(ExampleMod.MOD_ID);

    public static final DeferredItem<Item> STONE_UPGRADE = SMITHINGTEMPLATE.register(
            "stone_upgrade",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> GOLD_UPGRADE = SMITHINGTEMPLATE.register(
        "gold_upgrade",
        () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> IRON_UPGRADE = SMITHINGTEMPLATE.register(
        "iron_template",
        () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> DIAMOND_UPGRADE = SMITHINGTEMPLATE.register(
        "diamond_upgrade",
        () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        SMITHINGTEMPLATE.register(eventBus);
    }
}
