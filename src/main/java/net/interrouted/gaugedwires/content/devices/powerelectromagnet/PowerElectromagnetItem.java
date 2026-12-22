package net.interrouted.gaugedwires.content.devices.powerelectromagnet;

import net.minecraft.world.item.BlockItem;

public class PowerElectromagnetItem extends BlockItem {
    public PowerElectromagnetItem(PowerElectromagnetBlock block, Properties properties) {
        super(block, properties);
    }

    public PowerElectromagnetBlock getBlock() {
        return (PowerElectromagnetBlock) super.getBlock();
    }
}
