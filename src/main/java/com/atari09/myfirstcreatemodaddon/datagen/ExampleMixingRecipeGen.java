package com.atari09.myfirstcreatemodaddon.datagen;

import java.util.concurrent.CompletableFuture;

import com.atari09.myfirstcreatemodaddon.item.ModItems;
import com.atari09.myfirstcreatemodaddon.MyFirstCreateAddonMod;
import com.simibubi.create.api.data.recipe.MixingRecipeGen;
import com.simibubi.create.content.processing.recipe.HeatCondition;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Items;

/**
 * Mixing recipe generator. This one requires heat; drop the requiresHeat call for a
 * recipe with no heat requirement.
 */
public class ExampleMixingRecipeGen extends MixingRecipeGen {

    GeneratedRecipe EXAMPLE = create("example_mixing", b -> b
            .require(Items.STONE)
            .require(Items.CLAY_BALL)
            .output(ModItems.EXAMPLE_RESULT.get())
            .requiresHeat(HeatCondition.HEATED));

    public ExampleMixingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, MyFirstCreateAddonMod.MOD_ID);
    }
}
