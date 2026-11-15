package com.shynieke.geore.datagen.server;

import com.shynieke.geore.registry.GeOreBlockReg;
import com.shynieke.geore.registry.GeOreRegistry;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.MatchTool;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

import static com.shynieke.geore.registry.GeOreRegistry.BLOCKS;

public class GeOreLootProvider {

	public static class GeOreBlockTables extends BlockLootSubProvider {

		public GeOreBlockTables(Context context) {
			super(Set.of(), FeatureFlags.REGISTRY.allFlags(), context);
		}

		@Override
		protected void generate() {
			for (GeOreBlockReg reg : GeOreRegistry.getGeOres()) {
				switch (reg.getName()) {
					case "ancient_debris" -> addHarderGeOreTables(GeOreRegistry.ANCIENT_DEBRIS_GEORE);
					case "allthemodium" -> addHarderGeOreTables(GeOreRegistry.ALLTHEMODIUM_GEORE);
					case "vibranium" -> addHarderGeOreTables(GeOreRegistry.VIBRANIUM_GEORE);
					case "unobtainium" -> addHarderGeOreTables(GeOreRegistry.UNOBTAINIUM_GEORE);
					default -> addGeOreTables(reg);
				}
			}
		}

		protected void addGeOreTables(GeOreBlockReg blockReg) {
			this.dropSelf(blockReg.getBlock().get());
			this.add(blockReg.getCluster().get(), (block) ->
					createSilkTouchDispatchTable(block,
							LootItem.lootTableItem(blockReg.getShard().get())
									.apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(4)))
									.apply(ApplyBonusCount.addOreBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE)))
									.when(MatchTool.toolMatches(ItemPredicate.Builder.item().of(
											items, ItemTags.CLUSTER_MAX_HARVESTABLES
									)))
									.otherwise(applyExplosionDecay(block, LootItem.lootTableItem(blockReg.getShard().get())
											.apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(2)))))));
			this.dropWhenSilkTouch(blockReg.getSmallBud().get());
			this.dropWhenSilkTouch(blockReg.getMediumBud().get());
			this.dropWhenSilkTouch(blockReg.getLargeBud().get());
			this.add(blockReg.getBudding().get(), noDrop());
			this.dropSelf(blockReg.getTintedGlass().get());
		}

		private void addHarderGeOreTables(GeOreBlockReg blockReg) {
			this.dropSelf(blockReg.getBlock().get());
			this.add(blockReg.getCluster().get(), (block) ->
					createSilkTouchDispatchTable(block,
							LootItem.lootTableItem(blockReg.getShard().get())
									.apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(1)))
					));

			this.dropWhenSilkTouch(blockReg.getSmallBud().get());
			this.dropWhenSilkTouch(blockReg.getMediumBud().get());
			this.dropWhenSilkTouch(blockReg.getLargeBud().get());
			this.add(blockReg.getBudding().get(), noDrop());
			this.dropSelf(blockReg.getTintedGlass().get());
		}

		@NotNull
		@Override
		protected Iterable<Block> getKnownBlocks() {
			return BLOCKS.getEntries().stream().map(holder -> (Block) holder.get())::iterator;
		}
	}
}
