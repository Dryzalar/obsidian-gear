package io.github.dryzalar.obsidiangear.events.init.client;

import io.github.dryzalar.obsidiangear.events.init.InitListener;
import io.github.dryzalar.obsidiangear.events.init.ItemListener;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.modificationstation.stationapi.api.client.event.texture.TextureRegisterEvent;

public class TextureListener {

    @EventListener
    public void registerTextures(TextureRegisterEvent event) {
        ItemListener.OBSIDIAN_SWORD.setTexture(InitListener.NAMESPACE.id("item/obsidian_sword"));
        ItemListener.OBSIDIAN_PICKAXE.setTexture(InitListener.NAMESPACE.id("item/obsidian_pickaxe"));
        ItemListener.OBSIDIAN_AXE.setTexture(InitListener.NAMESPACE.id("item/obsidian_axe"));
        ItemListener.OBSIDIAN_SHOVEL.setTexture(InitListener.NAMESPACE.id("item/obsidian_shovel"));
        ItemListener.OBSIDIAN_HOE.setTexture(InitListener.NAMESPACE.id("item/obsidian_hoe"));

        ItemListener.OBSIDIAN_HELMET.setTexture(InitListener.NAMESPACE.id("item/obsidian_helmet"));
        ItemListener.OBSIDIAN_CHESTPLATE.setTexture(InitListener.NAMESPACE.id("item/obsidian_chestplate"));
        ItemListener.OBSIDIAN_LEGGINGS.setTexture(InitListener.NAMESPACE.id("item/obsidian_leggings"));
        ItemListener.OBSIDIAN_BOOTS.setTexture(InitListener.NAMESPACE.id("item/obsidian_boots"));

    }
}
