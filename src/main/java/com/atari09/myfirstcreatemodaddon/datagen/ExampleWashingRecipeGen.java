package com.atari09.myfirstcreatemodaddon.datagen;

import java.util.concurrent.CompletableFuture;

import com.atari09.myfirstcreatemodaddon.item.ModItems;
import com.atari09.myfirstcreatemodaddon.MyFirstCreateAddonMod;
import com.simibubi.create.api.data.recipe.WashingRecipeGen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Items;

/**
 * Splashing recipe generator.
 */
public class ExampleWashingRecipeGen extends WashingRecipeGen {

    GeneratedRecipe EXAMPLE = create("example_washing",
            b -> b.require(Items.DIRT).output(ModItems.EXAMPLE_ITEM.get()));

    public ExampleWashingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, MyFirstCreateAddonMod.MOD_ID);
    }
}
