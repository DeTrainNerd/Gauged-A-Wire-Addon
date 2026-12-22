package net.interrouted.gaugedwires.content.devices.powerelectromagnet;

import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import net.interrouted.gaugedwires.content.registries.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import org.patryk3211.powergrid.electricity.base.ThermalBehaviour;
import org.patryk3211.powergrid.electricity.electromagnet.ElectromagnetBlockEntity;
import org.patryk3211.powergrid.electricity.electromagnet.MagnetizingBehaviour;
import org.patryk3211.powergrid.electricity.sim.ElectricWire;

import javax.annotation.Nullable;
import java.util.List;

public class PowerElectromagnetBlockEntity extends ElectromagnetBlockEntity {
    protected ElectricWire wire;
    protected PowerElectromagnetMagnetizingBehavior magnetizingBehaviour;
    protected final float resistance = 23.0f;

    public PowerElectromagnetBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.POWER_ELECTROMAGNET.get(), pos, state);
    }

    @Override
    public @Nullable ThermalBehaviour specifyThermalBehaviour() {
        return ThermalBehaviour.forMaxPower(this, 5f, 10000f);
    }

    @Override
    public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
        magnetizingBehaviour = new PowerElectromagnetMagnetizingBehavior(this);
        behaviours.add(magnetizingBehaviour);
    }

    @Override
    public void tick() {
        super.tick();
        if(magnetizingBehaviour.running) {
            wire.setResistance(resistance * 0.05f);
        } else {
            wire.setResistance(resistance);
        }
    }

    public void buildCircuit(CircuitBuilder builder) {
        builder.setTerminalCount(2);
        wire = builder.connect(resistance, builder.terminalNode(0), builder.terminalNode(1));
    }

    public PowerElectromagnetMagnetizingBehavior getMagnetizingBehaviour() {
        return magnetizingBehaviour;
    }
}
