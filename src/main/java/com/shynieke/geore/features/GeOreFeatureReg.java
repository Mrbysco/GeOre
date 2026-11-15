package com.shynieke.geore.features;

import com.shynieke.geore.datagen.GeOreBiomeModifiers;
import com.shynieke.geore.modifier.AddConfigFeatureBiomeModifier;
import com.shynieke.geore.registry.GeOreBlockReg;
import com.shynieke.geore.worldgen.ConfigurableRarityFilter;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.GenerationStep.Decoration;
import net.minecraft.world.level.levelgen.GeodeBlockSettings;
import net.minecraft.world.level.levelgen.GeodeCrackSettings;
import net.minecraft.world.level.levelgen.GeodeLayerSettings;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.GeodeFeature;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.placement.BiomeFilter;
import net.minecraft.world.level.levelgen.placement.HeightRangePlacement;
import net.minecraft.world.level.levelgen.placement.InSquarePlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.neoforged.neoforge.common.world.BiomeModifier;

import java.util.List;

public class GeOreFeatureReg {
	protected final String NAME;

	protected final Block BLOCK;
	protected final Block BUDDING;
	protected final ResourceKey<Feature> GEODE_FEATURE;
	protected final ResourceKey<PlacedFeature> GEODE_PLACEMENT;

	public String getName() {
		return NAME;
	}

	public GeOreFeatureReg(String name, GeOreBlockReg blockReg) {
		NAME = name;
		BLOCK = blockReg.getBlock().get();
		BUDDING = blockReg.getBudding().get();

		GEODE_FEATURE = GeOreFeatureSetup.createFeatureKey(name + "_geode");
		GEODE_PLACEMENT = GeOrePlacedFeatures.createPlacedKey(name + "_geode");
	}

	public void setupFeature(BootstrapContext<Feature> context, GeOreBlockReg blockReg) {
		HolderGetter<Block> blocks = context.lookup(Registries.BLOCK);
		context.register(GEODE_FEATURE, new GeodeFeature(
				new GeodeBlockSettings(
						BlockStateProvider.holderOf(Blocks.AIR),
						BlockStateProvider.holderOf(BLOCK),
						BlockStateProvider.holderOf(BUDDING),
						BlockStateProvider.holderOf(Blocks.CALCITE),
						BlockStateProvider.holderOf(Blocks.SMOOTH_BASALT),
						List.of(
								blockReg.getSmallBud().get().defaultBlockState(),
								blockReg.getMediumBud().get().defaultBlockState(),
								blockReg.getLargeBud().get().defaultBlockState(),
								blockReg.getCluster().get().defaultBlockState()
						),
						blocks.getOrThrow(BlockTags.FEATURES_CANNOT_REPLACE),
						blocks.getOrThrow(BlockTags.GEODE_INVALID_BLOCKS)),
				new GeodeLayerSettings(1.7D, 2.2D, 3.2D, 4.2D),
				new GeodeCrackSettings(0.95D, 2.0D, 2),
				0.35D, 0.083D, true,
				UniformInt.of(4, 6), UniformInt.of(3, 4),
				UniformInt.of(1, 2), -16, 16, 0.05D, 1)
		);
	}

	public void setupPlaced(BootstrapContext<PlacedFeature> context, int rarity, int aboveBottom, int absolute) {
		HolderGetter<Feature> featureGetter = context.lookup(Registries.FEATURE);
		Holder<Feature> geodeHolder = featureGetter.getOrThrow(GEODE_FEATURE);
		PlacementUtils.register(context, GEODE_PLACEMENT, geodeHolder,
				new ConfigurableRarityFilter(NAME, rarity), InSquarePlacement.spread(),
				HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(aboveBottom), VerticalAnchor.absolute(absolute)), BiomeFilter.biome());
	}

	public void setupBiomeModifier(BootstrapContext<BiomeModifier> context, TagKey<Biome> tag, String configName) {
		final HolderGetter<Biome> biomeHolderGetter = context.lookup(Registries.BIOME);
		final HolderGetter<PlacedFeature> placedHolderGetter = context.lookup(Registries.PLACED_FEATURE);

		final AddConfigFeatureBiomeModifier addGeore = new AddConfigFeatureBiomeModifier(
				biomeHolderGetter.getOrThrow(tag),
				HolderSet.direct(placedHolderGetter.getOrThrow(GEODE_PLACEMENT)),
				Decoration.LOCAL_MODIFICATIONS, configName);

		context.register(GeOreBiomeModifiers.createModifierKey(configName + "_geode"), addGeore);
	}
}
