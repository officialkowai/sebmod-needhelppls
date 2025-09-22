package net.skye.sebmod;

import net.fabricmc.api.ModInitializer;

import net.skye.sebmod.block.ModBlocks;
import net.skye.sebmod.item.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SEBMod implements ModInitializer {
	public static final String MOD_ID = "sebmod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
        ModBlocks.registerModBlocks();
        ModItems.registerModItems();
	}
}