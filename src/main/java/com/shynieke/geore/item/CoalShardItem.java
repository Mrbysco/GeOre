package com.shynieke.geore.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

public class CoalShardItem extends Item {
	public CoalShardItem(Properties properties) {
		super(properties.cookingFuel(ContextIntProviders.COOKING_TIME_COAL));
	}
}
