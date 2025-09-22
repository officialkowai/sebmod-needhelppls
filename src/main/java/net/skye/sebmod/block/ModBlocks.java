package net.skye.sebmod.block;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import net.skye.sebmod.SEBMod;

public class ModBlocks {

    public static final Block CHISELED_OAK_PLANKS = registerBlock("chiseled_oak_planks", new Block(AbstractBlock.Settings.create().strength(3F)
            .requiresTool().sounds(BlockSoundGroup.WOOD).burnable().registryKey(RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(SEBMod.MOD_ID,"chiseled_oak_planks")))));


    //Helper Function
    private static Block registerBlock(String name, Block block){
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, Identifier.of(SEBMod.MOD_ID, name), block);
    }

    //Helper Function
    private static void registerBlockItem(String name, Block block){
        Registry.register(Registries.ITEM, Identifier.of(SEBMod.MOD_ID, name), new BlockItem(block, new Item.Settings()));
    }

    public static void registerModBlocks(){
        SEBMod.LOGGER.info("Registering Mod Blocks for " + SEBMod.MOD_ID);

        //Adds block to Creative Menu
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {
            entries.add(CHISELED_OAK_PLANKS);
        });
    }
}
