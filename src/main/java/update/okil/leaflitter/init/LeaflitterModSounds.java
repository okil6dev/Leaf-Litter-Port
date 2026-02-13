/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package update.okil.leaflitter.init;

import update.okil.leaflitter.LeaflitterMod;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

public class LeaflitterModSounds {
	public static final DeferredRegister<SoundEvent> REGISTRY = DeferredRegister.create(Registries.SOUND_EVENT, LeaflitterMod.MODID);
	public static final DeferredHolder<SoundEvent, SoundEvent> LEAF_LITTER_BREAK = REGISTRY.register("leaf_litter_break", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("leaflitter", "leaf_litter_break")));
	public static final DeferredHolder<SoundEvent, SoundEvent> LEAF_LITTER_PLACE = REGISTRY.register("leaf_litter_place", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("leaflitter", "leaf_litter_place")));
	public static final DeferredHolder<SoundEvent, SoundEvent> LEAF_LITTER_STEP = REGISTRY.register("leaf_litter_step", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("leaflitter", "leaf_litter_step")));
}