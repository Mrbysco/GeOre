package com.shynieke.geore.features;

import com.shynieke.geore.Reference;
import com.shynieke.geore.registry.GeOreRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.ScatteredOreFeature;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockMatchTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;

public class GeOreFeatureSetup {

	public static final ResourceKey<Feature> BUDDING_ANCIENT_DEBRIS = createFeatureKey("budding_ancient_debris");

	public static void bootstrap(BootstrapContext<Feature> context) {
		GeOreFeatures.COAL_GEORE.setupFeature(context, GeOreRegistry.COAL_GEORE);
		GeOreFeatures.COPPER_GEORE.setupFeature(context, GeOreRegistry.COPPER_GEORE);
		GeOreFeatures.DIAMOND_GEORE.setupFeature(context, GeOreRegistry.DIAMOND_GEORE);
		GeOreFeatures.EMERALD_GEORE.setupFeature(context, GeOreRegistry.EMERALD_GEORE);
		GeOreFeatures.GOLD_GEORE.setupFeature(context, GeOreRegistry.GOLD_GEORE);
		GeOreFeatures.IRON_GEORE.setupFeature(context, GeOreRegistry.IRON_GEORE);
		GeOreFeatures.LAPIS_GEORE.setupFeature(context, GeOreRegistry.LAPIS_GEORE);
		GeOreFeatures.QUARTZ_GEORE.setupFeature(context, GeOreRegistry.QUARTZ_GEORE);
		GeOreFeatures.REDSTONE_GEORE.setupFeature(context, GeOreRegistry.REDSTONE_GEORE);
		GeOreFeatures.RUBY_GEORE.setupFeature(context, GeOreRegistry.RUBY_GEORE);
		GeOreFeatures.SAPPHIRE_GEORE.setupFeature(context, GeOreRegistry.SAPPHIRE_GEORE);
		GeOreFeatures.TOPAZ_GEORE.setupFeature(context, GeOreRegistry.TOPAZ_GEORE);
		GeOreFeatures.ZINC_GEORE.setupFeature(context, GeOreRegistry.ZINC_GEORE);
		GeOreFeatures.URANINITE_GEORE.setupFeature(context, GeOreRegistry.URANINITE_GEORE);
		GeOreFeatures.BLACK_QUARTZ_GEORE.setupFeature(context, GeOreRegistry.BLACK_QUARTZ_GEORE);
		GeOreFeatures.MONAZITE_GEORE.setupFeature(context, GeOreRegistry.MONAZITE_GEORE);
		GeOreFeatures.ALUMINUM_GEORE.setupFeature(context, GeOreRegistry.ALUMINUM_GEORE);
		GeOreFeatures.LEAD_GEORE.setupFeature(context, GeOreRegistry.LEAD_GEORE);
		GeOreFeatures.NICKEL_GEORE.setupFeature(context, GeOreRegistry.NICKEL_GEORE);
		GeOreFeatures.OSMIUM_GEORE.setupFeature(context, GeOreRegistry.OSMIUM_GEORE);
		GeOreFeatures.PLATINUM_GEORE.setupFeature(context, GeOreRegistry.PLATINUM_GEORE);
		GeOreFeatures.SILVER_GEORE.setupFeature(context, GeOreRegistry.SILVER_GEORE);
		GeOreFeatures.TIN_GEORE.setupFeature(context, GeOreRegistry.TIN_GEORE);
		GeOreFeatures.TUNGSTEN_GEORE.setupFeature(context, GeOreRegistry.TUNGSTEN_GEORE);
		GeOreFeatures.URANIUM_GEORE.setupFeature(context, GeOreRegistry.URANIUM_GEORE);

		GeOreFeatures.ALLTHEMODIUM_GEORE.setupFeature(context, GeOreRegistry.ALLTHEMODIUM_GEORE);
		GeOreFeatures.VIBRANIUM_GEORE.setupFeature(context, GeOreRegistry.VIBRANIUM_GEORE);
		GeOreFeatures.UNOBTAINIUM_GEORE.setupFeature(context, GeOreRegistry.UNOBTAINIUM_GEORE);

		RuleTest netherrackRule = new BlockMatchTest(Blocks.NETHERRACK);
		context.register(BUDDING_ANCIENT_DEBRIS,
				new ScatteredOreFeature(netherrackRule,
						GeOreRegistry.ANCIENT_DEBRIS_GEORE.getBudding().get().defaultBlockState(),
						1, 1.0F)
		);
	}

	public static ResourceKey<Feature> createFeatureKey(String name) {
		return ResourceKey.create(Registries.FEATURE, Reference.modLoc(name));
	}
}
