package net.interrouted.gaugedwires.content.devices;

import net.interrouted.gaugedwires.content.registries.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import org.patryk3211.powergrid.electricity.base.ThermalBehaviour;
import org.patryk3211.powergrid.electricity.battery.MultiBlockBatteryEntity;

import javax.annotation.Nullable;

public class BaseBatteryBlockEntity extends MultiBlockBatteryEntity {
    public BaseBatteryBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.BASE_BATTERY.get(), pos, state);
    }

    @Override
    public @Nullable ThermalBehaviour specifyThermalBehaviour() {
        return ThermalBehaviour.forMaxPower(this, 5f, 1000f);
    }
}