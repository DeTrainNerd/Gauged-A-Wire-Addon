package net.interrouted.gaugedwires.content.registries;

import net.interrouted.gaugedwires.GaugedWires;
import net.interrouted.gaugedwires.content.devices.BaseBatteryBlockEntity;
import net.interrouted.gaugedwires.content.devices.powerelectromagnet.PowerElectromagnetBlockEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, GaugedWires.MODID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<BaseBatteryBlockEntity>> BASE_BATTERY = BLOCK_ENTITIES.register(
            "base_battery",
            () -> BlockEntityType.Builder.of(
                    BaseBatteryBlockEntity::new,
                    ModBlocks.LITHIUM_BATTERY_12V.get(),
                    ModBlocks.LITHIUM_BATTERY_24V.get(),
                    ModBlocks.LITHIUM_BATTERY_48V.get(),
                    ModBlocks.LITHIUM_BATTERY_120V.get(),
                    ModBlocks.LITHIUM_BATTERY_240V.get()
            ).build(null)
    );

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PowerElectromagnetBlockEntity>> POWER_ELECTROMAGNET = BLOCK_ENTITIES.register(
            "power_electromagnet",
            () -> BlockEntityType.Builder.of(
                    PowerElectromagnetBlockEntity::new,
                    ModBlocks.POWER_ELECTROMAGNET.get()
            ).build(null)
    );

    public static void register(IEventBus eventBus) {BLOCK_ENTITIES.register(eventBus);}
}
