package net.interrouted.gaugedwires.content.registries;

import net.interrouted.gaugedwires.GaugedWires;
import net.interrouted.gaugedwires.content.devices.BaseBatteryBlock;
import net.interrouted.gaugedwires.content.devices.BatteryParameters;
import net.interrouted.gaugedwires.content.devices.powerelectromagnet.PowerElectromagnetBlock;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.patryk3211.powergrid.electricity.battery.BatterySpec;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.createBlocks(GaugedWires.MODID);

    public static final DeferredBlock<BaseBatteryBlock> LITHIUM_BATTERY_12V = createBattery("lithium_battery_12v", BatteryParameters.LITHIUM_BATTERY_12V);
    public static final DeferredBlock<BaseBatteryBlock> LITHIUM_BATTERY_24V = createBattery("lithium_battery_24v", BatteryParameters.LITHIUM_BATTERY_24V);
    public static final DeferredBlock<BaseBatteryBlock> LITHIUM_BATTERY_48V = createBattery("lithium_battery_48v", BatteryParameters.LITHIUM_BATTERY_48V);
    public static final DeferredBlock<BaseBatteryBlock> LITHIUM_BATTERY_120V = createBattery("lithium_battery_120v", BatteryParameters.LITHIUM_BATTERY_120V);
    public static final DeferredBlock<BaseBatteryBlock> LITHIUM_BATTERY_240V = createBattery("lithium_battery_240v", BatteryParameters.LITHIUM_BATTERY_240V);

    public static final DeferredBlock<PowerElectromagnetBlock> POWER_ELECTROMAGNET = (DeferredBlock<PowerElectromagnetBlock>) BLOCKS.register("power_electromagnet", PowerElectromagnetBlock::new);

    private static DeferredBlock<BaseBatteryBlock> createBattery(String id, BatterySpec spec) {
        return (DeferredBlock<BaseBatteryBlock>) BLOCKS.register(id, () -> new BaseBatteryBlock(spec));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
