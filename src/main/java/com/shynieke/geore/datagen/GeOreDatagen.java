package com.shynieke.geore.datagen;

import com.shynieke.geore.datagen.client.GeOreLanguageProvider;
import com.shynieke.geore.datagen.client.GeOreModelProvider;
import com.shynieke.geore.datagen.server.GeOreBiomeTagsProvider;
import com.shynieke.geore.datagen.server.GeOreBlockTagsProvider;
import com.shynieke.geore.datagen.server.GeOreItemTagsProvider;
import com.shynieke.geore.datagen.server.GeOreLootProvider;
import com.shynieke.geore.datagen.server.GeOreRecipeProvider;
import com.shynieke.geore.features.GeOreFeatureSetup;
import com.shynieke.geore.features.GeOrePlacedFeatures;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

@EventBusSubscriber
public class GeOreDatagen {
	@SubscribeEvent
	static void onGatherRegistries(GatherDataRegistryEntriesEvent event) {
		event.lootTable(new LootTableProvider.SubProviderEntry(GeOreLootProvider.GeOreBlockTables::new, LootContextParamSets.BLOCK));
		event.recipe(GeOreRecipeProvider::new);

		event.add(Registries.FEATURE, GeOreFeatureSetup::bootstrap);
		event.add(Registries.PLACED_FEATURE, GeOrePlacedFeatures::bootstrap);
		event.add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, GeOreBiomeModifiers::bootstrap);
	}

	@SubscribeEvent
	public static void gatherData(GatherDataEvent.Client event) {
		event.createProvider(GeOreBlockTagsProvider::new);
		event.createProvider(GeOreItemTagsProvider::new);
		event.createProvider(GeOreBiomeTagsProvider::new);

		event.createProvider(GeOreLanguageProvider::new);
		event.createProvider(GeOreModelProvider::new);

	}
}
