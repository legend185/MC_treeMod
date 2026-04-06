package com.liuwy.treecapitator.registry;

import com.liuwy.treecapitator.ModShared;
import com.liuwy.treecapitator.block.DisassemblyTableBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

public final class ModBlocks {
    private static final Identifier DISASSEMBLY_TABLE_ID =
            Identifier.fromNamespaceAndPath(ModShared.MOD_ID, "disassembly_table");
    private static final ResourceKey<Block> DISASSEMBLY_TABLE_KEY =
            ResourceKey.create(Registries.BLOCK, DISASSEMBLY_TABLE_ID);
    private static final ResourceKey<Item> DISASSEMBLY_TABLE_ITEM_KEY =
            ResourceKey.create(Registries.ITEM, DISASSEMBLY_TABLE_ID);

    public static final Block DISASSEMBLY_TABLE = Registry.register(
            BuiltInRegistries.BLOCK,
            DISASSEMBLY_TABLE_ID,
            new DisassemblyTableBlock(Block.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.5f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()
                    .setId(DISASSEMBLY_TABLE_KEY)));

    public static final Item DISASSEMBLY_TABLE_ITEM = Registry.register(
            BuiltInRegistries.ITEM,
            DISASSEMBLY_TABLE_ID,
            new BlockItem(DISASSEMBLY_TABLE, new Item.Properties().setId(DISASSEMBLY_TABLE_ITEM_KEY)));

    private ModBlocks() {
    }

    public static void register() {
    }
}
