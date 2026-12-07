package com.atari09.myfirstcreatemodaddon;

import java.util.concurrent.CompletableFuture;

import com.atari09.myfirstcreatemodaddon.block.ModBlocks;
import com.atari09.myfirstcreatemodaddon.block.entity.ModBlockEntityTypes;
import com.atari09.myfirstcreatemodaddon.capabilities.ModCapabilities;
import com.atari09.myfirstcreatemodaddon.datagen.*;
import com.atari09.myfirstcreatemodaddon.display.ModDisplaySources;
import com.atari09.myfirstcreatemodaddon.item.ModItems;
import com.atari09.myfirstcreatemodaddon.ponder.ExamplePonderPlugin;
import com.atari09.myfirstcreatemodaddon.util.ModCreativeModeTabs;
import com.tterrag.registrate.providers.ProviderType;
import net.createmod.ponder.foundation.PonderIndex;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.simibubi.create.foundation.item.ItemDescription;
import com.simibubi.create.foundation.item.KineticStats;
import com.simibubi.create.foundation.item.TooltipModifier;
import net.createmod.catnip.lang.FontHelper;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(MyFirstCreateAddonMod.MOD_ID)
public class MyFirstCreateAddonMod {
    public static final String MOD_ID = "myfirstcreatemodaddon";
    public static final Logger LOGGER = LogManager.getLogger(MOD_ID);

    public static final CreateRegistrate REGISTRATE = CreateRegistrate.create(MOD_ID)
            .setTooltipModifierFactory(item ->
                    new ItemDescription.Modifier(item, FontHelper.Palette.STANDARD_CREATE)
                            .andThen(TooltipModifier.mapNull(KineticStats.create(item)))
            );

    public MyFirstCreateAddonMod(IEventBus modBus) {
        REGISTRATE.registerEventListeners(modBus);

        ModCreativeModeTabs.register();
        REGISTRATE.setCreativeTab(ModCreativeModeTabs.MAIN_TAB);
        registerLangPartials();
        registerPonderLang();
        ModItems.register();
        ModDisplaySources.register();
        ModBlocks.register();
        ModBlockEntityTypes.register();

        modBus.addListener(this::onCommonSetup);
        modBus.addListener(this::onClientSetup);
        modBus.addListener(this::onGatherData);
        modBus.addListener(ModCapabilities::register);
    }

    public static ResourceLocation res(String loc) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, loc);
    }

    public static ResourceLocation asResource(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }

    private void onCommonSetup(FMLCommonSetupEvent event) {
        LOGGER.info("Common setup...");
    }

    private void onClientSetup(FMLClientSetupEvent event) {
        LOGGER.info("Client setup...");
        event.enqueueWork(() -> {
            // Ponder is client-only
            PonderIndex.addPlugin(new ExamplePonderPlugin());
        });
    }

    /**
     * Feeds the hand-authored language partials (assets/examplemod/lang/default/*.json)
     * into Registrate's lang provider so runData merges them with the generated block and
     * item names into a single en_us.json. Keeps English copy out of Java, mirroring how
     * Create authors its own translations.
     */
    private void registerLangPartials() {
        REGISTRATE.addDataGenerator(ProviderType.LANG, provider ->
                ExampleLangMerger.mergeInto(provider::add));
    }

    /**
     * Feeds the Ponder scenes' text (titles and captions) into Registrate's lang provider
     * so runData writes it into the same en_us.json as the block and item names. The
     * registered callback only runs during data generation, so it is safe to touch the
     * client-only PonderIndex from here.
     */
    private void registerPonderLang() {
        REGISTRATE.addDataGenerator(ProviderType.LANG, provider -> {
            PonderIndex.addPlugin(new ExamplePonderPlugin());
            PonderIndex.getLangAccess().provideLang(MOD_ID, provider::add);
        });
    }

    /**
     * Registers the data generators. Running gradlew runData writes their output into
     * src/generated/resources.
     */
    private void onGatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> registries = event.getLookupProvider();

        generator.addProvider(event.includeServer(), new ExampleSequencedAssemblyGen(output, registries));
        generator.addProvider(event.includeServer(), new ExampleWashingRecipeGen(output, registries));
        generator.addProvider(event.includeServer(), new ExampleHauntingRecipeGen(output, registries));
        generator.addProvider(event.includeServer(), new ExampleCrushingRecipeGen(output, registries));
        generator.addProvider(event.includeServer(), new ExampleMillingRecipeGen(output, registries));
        generator.addProvider(event.includeServer(), new ExamplePressingRecipeGen(output, registries));
        generator.addProvider(event.includeServer(), new ExampleCuttingRecipeGen(output, registries));
        generator.addProvider(event.includeServer(), new ExampleMixingRecipeGen(output, registries));
        generator.addProvider(event.includeServer(), new ExampleCompactingRecipeGen(output, registries));
        generator.addProvider(event.includeServer(), new ExampleFillingRecipeGen(output, registries));
        generator.addProvider(event.includeServer(), new ExampleEmptyingRecipeGen(output, registries));
        generator.addProvider(event.includeServer(), new ExampleDeployingRecipeGen(output, registries));

        BlockTagsProvider blockTagsProvider = new ModBlockTagProvider(output,registries,existingFileHelper);
        generator.addProvider(event.includeServer(),blockTagsProvider);

        ItemTagsProvider itemTagsProvider = new ModItemTagProvider(output,registries,blockTagsProvider.contentsGetter(),existingFileHelper);
        generator.addProvider(event.includeServer(), itemTagsProvider);
    }
}
