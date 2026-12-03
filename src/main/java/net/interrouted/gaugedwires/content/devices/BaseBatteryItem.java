package net.interrouted.gaugedwires.content.devices;

import net.minecraft.world.item.BlockItem;

public class BaseBatteryItem extends BlockItem {
    public BaseBatteryItem(BaseBatteryBlock block, Properties properties) {
        super(block, properties);
    }

    public BaseBatteryBlock getBlock() {
        return (BaseBatteryBlock) super.getBlock();
    }
}
