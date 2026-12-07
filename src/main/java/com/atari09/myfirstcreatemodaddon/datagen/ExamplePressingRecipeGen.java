package com.atari09.myfirstcreatemodaddon.datagen;

import java.util.concurrent.CompletableFuture;

import com.atari09.myfirstcreatemodaddon.item.ModItems;
import com.atari09.myfirstcreatemodaddon.MyFirstCreateAddonMod;
import com.simibubi.create.api.data.recipe.PressingRecipeGen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Items;

/**
 * Pressing recipe generator.
 */
public class ExamplePressingRecipeGen extends PressingRecipeGen {

    GeneratedRecipe EXAMPLE = create("example_pressing", b -> b
            .require(Items.IRON_INGOT)
            .output(ModItems.EXAMPLE_ITEM.get()));

    public ExamplePressingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, MyFirstCreateAddonMod.MOD_ID);
    }
}
