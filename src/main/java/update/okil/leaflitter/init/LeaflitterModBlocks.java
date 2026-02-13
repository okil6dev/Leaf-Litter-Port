/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package update.okil.leaflitter.init;

import update.okil.leaflitter.block.LeaflitterBlock;
import update.okil.leaflitter.LeaflitterMod;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

import net.minecraft.world.level.block.Block;

public class LeaflitterModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(LeaflitterMod.MODID);
	public static final DeferredBlock<Block> LEAFLITTER;
	static {
		LEAFLITTER = REGISTRY.register("leaflitter", LeaflitterBlock::new);
	}
	// Start of user code block custom blocks
	// End of user code block custom blocks
}