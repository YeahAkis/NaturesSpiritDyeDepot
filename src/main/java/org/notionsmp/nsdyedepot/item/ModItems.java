package org.notionsmp.nsdyedepot.item;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.notionsmp.nsdyedepot.NaturesSpiritDyeDepot;
import org.notionsmp.nsdyedepot.block.ModBlocks;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ModItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(NaturesSpiritDyeDepot.MOD_ID);

    public static final Map<String, DeferredItem<BlockItem>> BLOCK_ITEMS = new LinkedHashMap<>();

    private record BlockGroup(String suffix, Map<String, ? extends DeferredBlock<? extends Block>> blocks) {
    }

    static {
        List<BlockGroup> groups = List.of(
                new BlockGroup("_kaolin", ModBlocks.KAOLIN),
                new BlockGroup("_kaolin_slab", ModBlocks.KAOLIN_SLAB),
                new BlockGroup("_kaolin_stairs", ModBlocks.KAOLIN_STAIRS),
                new BlockGroup("_kaolin_bricks", ModBlocks.KAOLIN_BRICKS),
                new BlockGroup("_kaolin_brick_slab", ModBlocks.KAOLIN_BRICK_SLAB),
                new BlockGroup("_kaolin_brick_stairs", ModBlocks.KAOLIN_BRICK_STAIRS),
                new BlockGroup("_chalk", ModBlocks.CHALK),
                new BlockGroup("_chalk_slab", ModBlocks.CHALK_SLAB),
                new BlockGroup("_chalk_stairs", ModBlocks.CHALK_STAIRS),
                new BlockGroup("_paper_lantern", ModBlocks.PAPER_LANTERN)
        );

        for (BlockGroup group : groups) {
            for (Map.Entry<String, ? extends DeferredBlock<? extends Block>> entry : group.blocks().entrySet()) {
                String id = entry.getKey() + group.suffix();
                DeferredBlock<? extends Block> block = entry.getValue();
                BLOCK_ITEMS.put(id, ITEMS.register(id, () -> new BlockItem(block.get(), new Item.Properties())));
            }
        }
    }
}
