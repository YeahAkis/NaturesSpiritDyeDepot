package org.notionsmp.nsdyedepot;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.notionsmp.nsdyedepot.block.ModBlocks;
import org.notionsmp.nsdyedepot.item.ModCreativeTabs;
import org.notionsmp.nsdyedepot.item.ModItems;

@Mod(NaturesSpiritDyeDepot.MOD_ID)
public class NaturesSpiritDyeDepot {

    public static final String MOD_ID = "nsdyedepot";
    public static final Logger LOGGER = LogManager.getLogger(MOD_ID);

    public NaturesSpiritDyeDepot() {
        IEventBus modEventBus = ModLoadingContext.get().getActiveContainer().getEventBus();

        modEventBus.addListener(this::commonSetup);

        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModCreativeTabs.register(modEventBus);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        LOGGER.info("NaturesSpiritDyeDepot common setup complete");
    }
}
