package org.notionsmp.nsdyedepot.block;

import com.ninni.dye_depot.registry.DDDyes;
import net.hibiscus.naturespirit.blocks.PaperLanternBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.notionsmp.nsdyedepot.NaturesSpiritDyeDepot;

import java.util.LinkedHashMap;
import java.util.Map;

public class ModBlocks {

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(NaturesSpiritDyeDepot.MOD_ID);

    public static final Map<String, DeferredBlock<Block>> KAOLIN = new LinkedHashMap<>();
    public static final Map<String, DeferredBlock<SlabBlock>> KAOLIN_SLAB = new LinkedHashMap<>();
    public static final Map<String, DeferredBlock<StairBlock>> KAOLIN_STAIRS = new LinkedHashMap<>();
    public static final Map<String, DeferredBlock<Block>> KAOLIN_BRICKS = new LinkedHashMap<>();
    public static final Map<String, DeferredBlock<SlabBlock>> KAOLIN_BRICK_SLAB = new LinkedHashMap<>();
    public static final Map<String, DeferredBlock<StairBlock>> KAOLIN_BRICK_STAIRS = new LinkedHashMap<>();
    public static final Map<String, DeferredBlock<Block>> CHALK = new LinkedHashMap<>();
    public static final Map<String, DeferredBlock<SlabBlock>> CHALK_SLAB = new LinkedHashMap<>();
    public static final Map<String, DeferredBlock<StairBlock>> CHALK_STAIRS = new LinkedHashMap<>();
    public static final Map<String, DeferredBlock<PaperLanternBlock>> PAPER_LANTERN = new LinkedHashMap<>();

    private static BlockBehaviour.Properties kaolinProperties(MapColor mapColor) {
        return BlockBehaviour.Properties.of().mapColor(mapColor).instrument(NoteBlockInstrument.BASEDRUM)
                .requiresCorrectToolForDrops().strength(1.25F, 4.2F);
    }

    private static BlockBehaviour.Properties chalkProperties(MapColor mapColor) {
        return BlockBehaviour.Properties.of().mapColor(mapColor).instrument(NoteBlockInstrument.BASEDRUM)
                .requiresCorrectToolForDrops().strength(0.5F);
    }

    private static BlockBehaviour.Properties paperLanternProperties() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.QUARTZ).forceSolidOn().strength(0.5F)
                .sound(SoundType.LANTERN).lightLevel(state -> 15).noOcclusion().pushReaction(PushReaction.DESTROY);
    }

    static {
        for (DDDyes dye : DDDyes.values()) {
            String name = dye.getName();
            MapColor mapColor = dye.getMapColor();

            DeferredBlock<Block> kaolin = BLOCKS.register(name + "_kaolin", () -> new Block(kaolinProperties(mapColor)));
            KAOLIN.put(name, kaolin);

            KAOLIN_SLAB.put(name, BLOCKS.register(name + "_kaolin_slab", () -> new SlabBlock(kaolinProperties(mapColor))));

            KAOLIN_STAIRS.put(name, BLOCKS.register(name + "_kaolin_stairs",
                    () -> new StairBlock(kaolin.get().defaultBlockState(), kaolinProperties(mapColor))));

            DeferredBlock<Block> bricks = BLOCKS.register(name + "_kaolin_bricks", () -> new Block(kaolinProperties(mapColor)));
            KAOLIN_BRICKS.put(name, bricks);

            KAOLIN_BRICK_SLAB.put(name, BLOCKS.register(name + "_kaolin_brick_slab",
                    () -> new SlabBlock(kaolinProperties(mapColor))));

            KAOLIN_BRICK_STAIRS.put(name, BLOCKS.register(name + "_kaolin_brick_stairs",
                    () -> new StairBlock(bricks.get().defaultBlockState(), kaolinProperties(mapColor))));

            DeferredBlock<Block> chalk = BLOCKS.register(name + "_chalk", () -> new Block(chalkProperties(mapColor)));
            CHALK.put(name, chalk);

            CHALK_SLAB.put(name, BLOCKS.register(name + "_chalk_slab", () -> new SlabBlock(chalkProperties(mapColor))));

            CHALK_STAIRS.put(name, BLOCKS.register(name + "_chalk_stairs",
                    () -> new StairBlock(chalk.get().defaultBlockState(), chalkProperties(mapColor))));

            PAPER_LANTERN.put(name, BLOCKS.register(name + "_paper_lantern",
                    () -> new PaperLanternBlock(paperLanternProperties())));
        }
    }
}
