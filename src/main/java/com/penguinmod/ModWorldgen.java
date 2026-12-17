package com.penguinmod;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.biome.v1.OverworldBiomes;
import net.fabricmc.fabric.api.biome.v1.OverworldClimate;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;

public class ModWorldgen {
	public static final RegistryKey<Biome> FROZEN_COAST =
			RegistryKey.of(RegistryKeys.BIOME, Identifier.of(PenguinMod.MOD_ID, "frozen_coast"));

	public static void register() {
		// Inserta la Costa Helada en la generación normal del Overworld (clima helado).
		OverworldBiomes.addContinentalBiome(FROZEN_COAST, OverworldClimate.ICY, 0.6);

		// Spawn de pingüinos: bioma propio + playas y llanuras nevadas vanilla.
		BiomeModifications.addSpawn(
				BiomeSelectors.includeByKey(FROZEN_COAST, BiomeKeys.SNOWY_BEACH, BiomeKeys.SNOWY_PLAINS),
				SpawnGroup.CREATURE, ModEntities.PENGUIN, 12, 3, 6);
	}
}
