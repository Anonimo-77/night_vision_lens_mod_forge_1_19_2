
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.anonimo77.nightvision.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.item.Item;

import net.anonimo77.nightvision.item.NightVisionLensItem;
import net.anonimo77.nightvision.NightvisionMod;

public class NightvisionModItems {
	public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, NightvisionMod.MODID);
	public static final RegistryObject<Item> NIGHT_VISION_LENS = REGISTRY.register("night_vision_lens", () -> new NightVisionLensItem());
}
