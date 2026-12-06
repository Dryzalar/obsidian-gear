package io.github.dryzalar.obsidiangear.events.init;

import io.github.dryzalar.obsidiangear.item.*;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.minecraft.item.Item;
import net.modificationstation.stationapi.api.event.registry.ItemRegistryEvent;
import static io.github.dryzalar.obsidiangear.item.ObsidianGear.OBSIDIAN_MATERIAL;

public class ItemListener {
    public static Item[] items;
    public static Item OBSIDIAN_SWORD;
    public static Item OBSIDIAN_PICKAXE;
    public static Item OBSIDIAN_AXE;
    public static Item OBSIDIAN_SHOVEL;
    public static Item OBSIDIAN_HOE;
    public static Item OBSIDIAN_HELMET;
    public static Item OBSIDIAN_CHESTPLATE;
    public static Item OBSIDIAN_LEGGINGS;
    public static Item OBSIDIAN_BOOTS;

    @EventListener
    public void registerItems(ItemRegistryEvent event) {
        OBSIDIAN_SWORD = new ObsidianSword(InitListener.NAMESPACE.id("obsidian_sword"), OBSIDIAN_MATERIAL).setTranslationKey(InitListener.NAMESPACE,"obsidian_sword");
        OBSIDIAN_PICKAXE = new ObsidianPickaxe(InitListener.NAMESPACE.id("obsidian_pickaxe"), OBSIDIAN_MATERIAL).setTranslationKey(InitListener.NAMESPACE, "obsidian_pickaxe");
        OBSIDIAN_AXE = new ObsidianAxe(InitListener.NAMESPACE.id("obsidian_axe"), OBSIDIAN_MATERIAL).setTranslationKey(InitListener.NAMESPACE,"obsidian_axe");
        OBSIDIAN_SHOVEL = new ObsidianShovel(InitListener.NAMESPACE.id("obsidian_shovel"), OBSIDIAN_MATERIAL).setTranslationKey(InitListener.NAMESPACE,"obsidian_shovel");
        OBSIDIAN_HOE = new ObsidianHoe(InitListener.NAMESPACE.id("obsidian_hoe"), OBSIDIAN_MATERIAL).setTranslationKey(InitListener.NAMESPACE,"obsidian_hoe");

        OBSIDIAN_HELMET = new ObsidianArmor(InitListener.NAMESPACE.id("obsidian_helmet"), 4, 0, "obsidian").setTranslationKey(InitListener.NAMESPACE,"obsidian_helmet");
        OBSIDIAN_CHESTPLATE = new ObsidianArmor(InitListener.NAMESPACE.id("obsidian_chestplate"), 4, 1, "obsidian").setTranslationKey(InitListener.NAMESPACE,"obsidian_chestplate");
        OBSIDIAN_LEGGINGS = new ObsidianArmor(InitListener.NAMESPACE.id("obsidian_leggings"), 4, 2, "obsidian").setTranslationKey(InitListener.NAMESPACE,"obsidian_leggings");
        OBSIDIAN_BOOTS = new ObsidianArmor(InitListener.NAMESPACE.id("obsidian_boots"), 4, 3, "obsidian").setTranslationKey(InitListener.NAMESPACE,"obsidian_boots");

    }
}
