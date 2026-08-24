package org.notionsmp.nsdyedepot.item;

import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

public class ModCreativeTabs {

    public static void register(IEventBus modEventBus) {
        modEventBus.addListener(ModCreativeTabs::onBuildContents);
    }

    private static void onBuildContents(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            for (var item : ModItems.BLOCK_ITEMS.values()) {
                event.accept(item.get());
            }
        }
    }
}
