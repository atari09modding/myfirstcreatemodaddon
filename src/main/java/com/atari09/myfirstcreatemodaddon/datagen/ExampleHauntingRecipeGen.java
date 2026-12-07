package com.atari09.myfirstcreatemodaddon.datagen;

import java.util.concurrent.CompletableFuture;

import com.atari09.myfirstcreatemodaddon.item.ModItems;
import com.atari09.myfirstcreatemodaddon.MyFirstCreateAddonMod;
import com.simibubi.create.api.data.recipe.HauntingRecipeGen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;

/**
 * Haunting recipe generator. The convert helper is shorthand for a single-input,
 * single-output recipe.
 */
public class ExampleHauntingRecipeGen extends HauntingRecipeGen {

    GeneratedRecipe EXAMPLE = convert(ModItems.EXAMPLE_ITEM.get(), ModItems.EXAMPLE_RESULT.get());

    public ExampleHauntingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, MyFirstCreateAddonMod.MOD_ID);
    }
}
