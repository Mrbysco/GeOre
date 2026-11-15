package com.shynieke.geore.datagen.server;

import com.shynieke.geore.Reference;
import com.shynieke.geore.registry.GeOreBlockReg;
import com.shynieke.geore.registry.GeOreRegistry;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ItemTagsProvider;

import java.util.concurrent.CompletableFuture;

public class GeOreItemTagsProvider extends ItemTagsProvider {
	public GeOreItemTagsProvider(PackOutput packOutput, CompletableFuture<Provider> lookupProvider) {
		super(packOutput, lookupProvider, Reference.MOD_ID);
	}

	public static final TagKey<Item> GEORE_BUDDING = modTag("geore_budding");
	public static final TagKey<Item> GEORE_CLUSTERS = modTag("geore_clusters");
	public static final TagKey<Item> GEORE_SMALL_BUDS = modTag("geore_small_buds");
	public static final TagKey<Item> GEORE_MEDIUM_BUDS = modTag("geore_medium_buds");
	public static final TagKey<Item> GEORE_LARGE_BUDS = modTag("geore_large_buds");
	public static final TagKey<Item> GEORE_SHARDS = modTag("geore_shards");
	public static final TagKey<Item> GEORE_BLOCKS = modTag("geore_blocks");
	public static final TagKey<Item> SPYGLASSES = modTag("spyglasses");

	@SuppressWarnings("unchecked")
	@Override
	protected void addTags(HolderLookup.Provider provider) {
		this.tag(ItemTags.COALS).add(GeOreRegistry.COAL_GEORE.getShard().key());

		for (GeOreBlockReg reg : GeOreRegistry.getGeOres()) {
			this.addGeore(reg);
			this.addStorage(reg);
			this.tag(Tags.BlockItems.GLASS_BLOCKS_TINTED.item()).add(reg.getTintedGlass().get().asItem().builtInRegistryHolder().key());
			this.tag(SPYGLASSES).add(reg.getSpyglass().key());
		}

		this.tag(Tags.BlockItems.BUDDING_BLOCKS.item()).addTag(GEORE_BUDDING);
		this.tag(Tags.BlockItems.BUDS.item()).addTags(GEORE_SMALL_BUDS, GEORE_MEDIUM_BUDS, GEORE_LARGE_BUDS);
		this.tag(Tags.BlockItems.CLUSTERS.item()).addTag(GEORE_CLUSTERS);
	}

	private void addStorage(GeOreBlockReg blockReg) {
		TagKey<Item> itemTag = modTag("storage_blocks/" + "geore_" + blockReg.getName());
		this.tag(itemTag).add(blockReg.getBlock().get().asItem().builtInRegistryHolder().key());
	}

	private void addGeore(GeOreBlockReg blockReg) {
		this.tag(GEORE_BUDDING).add(blockReg.getBudding().get().asItem().builtInRegistryHolder().key());

		TagKey<Item> smallBudsTag = modTag("geore_small_buds/" + blockReg.getName());
		this.tag(GEORE_SMALL_BUDS).addTag(smallBudsTag);
		this.tag(smallBudsTag).add(blockReg.getSmallBud().get().asItem().builtInRegistryHolder().key());

		TagKey<Item> mediumBudsTag = modTag("geore_medium_buds/" + blockReg.getName());
		this.tag(GEORE_MEDIUM_BUDS).addTag(mediumBudsTag);
		this.tag(mediumBudsTag).add(blockReg.getMediumBud().get().asItem().builtInRegistryHolder().key());

		TagKey<Item> largeBudsTag = modTag("geore_large_buds/" + blockReg.getName());
		this.tag(GEORE_LARGE_BUDS).addTag(largeBudsTag);
		this.tag(largeBudsTag).add(blockReg.getLargeBud().get().asItem().builtInRegistryHolder().key());

		TagKey<Item> clusterTag = modTag("geore_clusters/" + blockReg.getName());
		this.tag(GEORE_CLUSTERS).addTag(clusterTag);
		this.tag(clusterTag).add(blockReg.getCluster().get().asItem().builtInRegistryHolder().key());

		TagKey<Item> shardTag = modTag("geore_shards/" + blockReg.getName());
		this.tag(GEORE_SHARDS).addTag(shardTag);
		this.tag(shardTag).add(blockReg.getShard().get().builtInRegistryHolder().key());

		TagKey<Item> blockTag = modTag("geore_blocks/" + blockReg.getName());
		this.tag(GEORE_BLOCKS).addTag(blockTag);
		this.tag(blockTag).add(blockReg.getBlock().get().asItem().builtInRegistryHolder().key());
	}

	private static TagKey<Item> modTag(String name) {
		return ItemTags.create(Reference.modLoc(name));
	}
}
