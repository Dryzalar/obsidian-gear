package io.github.dryzalar.obsidiangear.events.init;

import net.mine_diver.unsafeevents.listener.EventListener;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.modificationstation.stationapi.api.event.recipe.RecipeRegisterEvent;
import net.modificationstation.stationapi.api.recipe.CraftingRegistry;

public class RecipeListener {
    @EventListener
    public static void registerRecipes(RecipeRegisterEvent event) {
        if (event.recipeId == RecipeRegisterEvent.Vanilla.CRAFTING_SHAPED.type()) {
            CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.OBSIDIAN_SWORD),
                    "OOO", "OIO", "OOO",
                    'O', Block.OBSIDIAN,
                    'I', Item.DIAMOND_SWORD);
        }

        if (event.recipeId == RecipeRegisterEvent.Vanilla.CRAFTING_SHAPED.type()) {
            CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.OBSIDIAN_PICKAXE),
                    "OOO", "OIO", "OOO",
                    'O', Block.OBSIDIAN,
                    'I', Item.DIAMOND_PICKAXE);
        }

        if (event.recipeId == RecipeRegisterEvent.Vanilla.CRAFTING_SHAPED.type()) {
            CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.OBSIDIAN_AXE),
                    "OOO", "OIO", "OOO",
                    'O', Block.OBSIDIAN,
                    'I', Item.DIAMOND_AXE);
        }

        if (event.recipeId == RecipeRegisterEvent.Vanilla.CRAFTING_SHAPED.type()) {
            CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.OBSIDIAN_SHOVEL),
                    "OOO", "OIO", "OOO",
                    'O', Block.OBSIDIAN,
                    'I', Item.DIAMOND_SHOVEL);
        }

        if (event.recipeId == RecipeRegisterEvent.Vanilla.CRAFTING_SHAPED.type()) {
            CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.OBSIDIAN_HOE),
                    "OOO", "OIO", "OOO",
                    'O', Block.OBSIDIAN,
                    'I', Item.DIAMOND_HOE);
        }



        if (event.recipeId == RecipeRegisterEvent.Vanilla.CRAFTING_SHAPED.type()) {
            CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.OBSIDIAN_HELMET),
                    "OOO", "OIO", "OOO",
                    'O', Block.OBSIDIAN,
                    'I', Item.DIAMOND_HELMET);
        }

        if (event.recipeId == RecipeRegisterEvent.Vanilla.CRAFTING_SHAPED.type()) {
            CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.OBSIDIAN_CHESTPLATE),
                    "OOO", "OIO", "OOO",
                    'O', Block.OBSIDIAN,
                    'I', Item.DIAMOND_CHESTPLATE);
        }

        if (event.recipeId == RecipeRegisterEvent.Vanilla.CRAFTING_SHAPED.type()) {
            CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.OBSIDIAN_LEGGINGS),
                    "OOO", "OIO", "OOO",
                    'O', Block.OBSIDIAN,
                    'I', Item.DIAMOND_LEGGINGS);
        }

        if (event.recipeId == RecipeRegisterEvent.Vanilla.CRAFTING_SHAPED.type()) {
            CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.OBSIDIAN_BOOTS),
                    "OOO", "OIO", "OOO",
                    'O', Block.OBSIDIAN,
                    'I', Item.DIAMOND_BOOTS);
        }
    }
}
