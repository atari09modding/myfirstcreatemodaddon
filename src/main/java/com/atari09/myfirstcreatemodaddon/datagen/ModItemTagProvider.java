package com.atari09.myfirstcreatemodaddon.datagen;

import com.atari09.myfirstcreatemodaddon.MyFirstCreateAddonMod;
import com.atari09.myfirstcreatemodaddon.util.ModTags;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.AllTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends ItemTagsProvider {
    public ModItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, MyFirstCreateAddonMod.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        //noinspection unchecked
        tag(ModTags.Items.ORES)
                .addTags(ItemTags.COAL_ORES)
                .addTags(ItemTags.IRON_ORES)
                .addTags(ItemTags.REDSTONE_ORES)
                .addTags(ItemTags.EMERALD_ORES)
                .addTags(ItemTags.DIAMOND_ORES)
                .addTags(ItemTags.COPPER_ORES)
                .addTags(ItemTags.GOLD_ORES)
                .addTags(ItemTags.LAPIS_ORES)
                .add(Items.NETHER_QUARTZ_ORE)
                .add(Items.NETHER_GOLD_ORE)
                .add(Items.ANCIENT_DEBRIS)
                .add(AllBlocks.ZINC_ORE.asItem())
                .add(AllBlocks.DEEPSLATE_ZINC_ORE.asItem());
    }
}
