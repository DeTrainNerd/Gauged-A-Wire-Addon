package net.interrouted.gaugedwires.content.devices.powerelectromagnet;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import org.patryk3211.powergrid.electricity.electromagnet.ElectromagnetBlock;

public class PowerElectromagnetBlock extends ElectromagnetBlock {
    public PowerElectromagnetBlock() {
        super(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(2.0f, 5.0f));
    }
}
