package io.github.dryzalar.obsidiangear.item;

import io.github.dryzalar.obsidiangear.events.init.InitListener;
import net.minecraft.item.ArmorItem;
import net.modificationstation.stationapi.api.client.item.ArmorTextureProvider;
import net.modificationstation.stationapi.api.template.item.TemplateArmorItem;
import net.modificationstation.stationapi.api.util.Identifier;

public class ObsidianArmor extends TemplateArmorItem implements ArmorTextureProvider {

    private final String name;

    public ObsidianArmor(Identifier identifier, int durability, int slot, String name) {
        super(identifier, durability, slot, slot);
        this.name = name;
    }

    @Override
    public Identifier getTexture(ArmorItem armorItem) {
        return InitListener.NAMESPACE.id(name);
    }
}
