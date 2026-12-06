package io.github.dryzalar.obsidiangear.item;

import net.minecraft.item.ToolMaterial;
import net.modificationstation.stationapi.api.item.tool.ToolLevel;
import net.modificationstation.stationapi.api.item.tool.ToolMaterialFactory;

public abstract class  ObsidianGear {

public static final ToolMaterial OBSIDIAN_MATERIAL = ToolMaterialFactory.create(
        "obsidian",
        4,
        2500,
        12.5f,
        3
).toolLevel(ToolLevel.getNumeric(3));
}
