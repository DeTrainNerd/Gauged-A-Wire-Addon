package net.interrouted.gaugedwires.content.registries;

import net.interrouted.gaugedwires.GaugedWires;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import org.patryk3211.powergrid.config.ThermalValues;

import javax.annotation.Nullable;
import java.util.function.DoubleSupplier;

@EventBusSubscriber(modid = GaugedWires.MODID)
public class ModThermalSetup {
    @SubscribeEvent
    public static void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            ThermalValues.register(new ThermalValues.Provider() {
                public @Nullable DoubleSupplier getPower(Block block) {
                    if (isBattery(block)) {
                        return () -> 100d;
                    }
                    return null;
                }

                public @Nullable DoubleSupplier getMass(Block block) {
                    if (isBattery(block)) {
                        return () -> 5d;
                    }
                    return null;
                }
            });
        });
    }

    private static boolean isBattery(Block block) {
        return block == ModBlocks.LITHIUM_BATTERY_12V.get()
                || block == ModBlocks.LITHIUM_BATTERY_24V.get()
                || block == ModBlocks.LITHIUM_BATTERY_48V.get()
                || block == ModBlocks.LITHIUM_BATTERY_120V.get()
                || block == ModBlocks.LITHIUM_BATTERY_240V.get();
    };
}
