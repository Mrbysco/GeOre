package com.shynieke.geore.datagen.server;

import com.shynieke.geore.Reference;
import com.shynieke.geore.registry.GeOreBlockReg;
import com.shynieke.geore.registry.GeOreRegistry;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class GeOreBlockTagsProvider extends BlockTagsProvider {
	public GeOreBlockTagsProvider(PackOutput packOutput, CompletableFuture<Provider> lookupProvider) {
		super(packOutput, lookupProvider, Reference.MOD_ID);
	}

	private static final TagKey<Block> BUDDING_GEORE = modTag("budding_geore");
	public static final TagKey<Block> NON_MOVABLE = BlockTags.create(Identifier.fromNamespaceAndPath("create", "non_movable"));

	private static TagKey<Block> modTag(String name) {
		return BlockTags.create(Reference.modLoc(name));
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		for (GeOreBlockReg reg : GeOreRegistry.getGeOres()) {
			this.addMineable(reg);
			this.addCrystalSounds(reg);
			this.addGeore(reg);
			this.tag(Tags.BlockItems.GLASS_BLOCKS_TINTED.block()).add(reg.getTintedGlass().key());
		}
		this.tag(Tags.Blocks.RELOCATION_NOT_SUPPORTED).addTag(BUDDING_GEORE);
		this.tag(NON_MOVABLE).addTag(BUDDING_GEORE);
	}

	private void addMineable(GeOreBlockReg blockReg) {
		this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(
				blockReg.getCluster().key(),
				blockReg.getSmallBud().key(),
				blockReg.getMediumBud().key(),
				blockReg.getLargeBud().key(),
				blockReg.getBlock().key(),
				blockReg.getBudding().key()
		);
	}

	private void addCrystalSounds(GeOreBlockReg blockReg) {
		this.tag(BlockTags.CRYSTAL_SOUND_BLOCKS).add(blockReg.getBlock().key(), blockReg.getBudding().key());
	}

	private void addGeore(GeOreBlockReg blockReg) {
		TagKey<Block> budsTag = modTag("buds/" + "geore_" + blockReg.getName());
		this.tag(budsTag).add(blockReg.getSmallBud().key(), blockReg.getMediumBud().key(), blockReg.getLargeBud().key());
		this.tag(Tags.BlockItems.BUDS.block()).addTag(budsTag);

		TagKey<Block> clustersTag = modTag("clusters/" + "geore_" + blockReg.getName());
		this.tag(clustersTag).add(blockReg.getCluster().key());
		this.tag(Tags.BlockItems.CLUSTERS.block()).addTag(clustersTag);
		this.tag(Tags.BlockItems.BUDDING_BLOCKS.block()).add(blockReg.getBudding().key());
		this.tag(BUDDING_GEORE).add(blockReg.getBudding().key());

		TagKey<Block> blockTag = modTag("storage_blocks/" + "geore_" + blockReg.getName());
		this.tag(blockTag).add(blockReg.getBlock().key());
	}
}
