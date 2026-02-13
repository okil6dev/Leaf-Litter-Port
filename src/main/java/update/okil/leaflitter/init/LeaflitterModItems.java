/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package update.okil.leaflitter.init;

import update.okil.leaflitter.LeaflitterMod;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

public class LeaflitterModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(LeaflitterMod.MODID);
	public static final DeferredItem<Item> LEAFLITTER = block(LeaflitterModBlocks.LEAFLITTER);

	// Start of user code block custom items
	// End of user code block custom items
	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), new Item.Properties()));
	}
}