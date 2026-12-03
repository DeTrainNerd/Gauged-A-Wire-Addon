package net.interrouted.gaugedwires.content.devices;

import net.interrouted.gaugedwires.content.registries.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import org.patryk3211.powergrid.collections.ModdedBlockEntities;
import org.patryk3211.powergrid.electricity.battery.BatteryBlock;
import org.patryk3211.powergrid.electricity.battery.BatterySpec;
import org.patryk3211.powergrid.electricity.battery.MultiBlockBatteryEntity;

public class BaseBatteryBlock extends BatteryBlock implements EntityBlock {
    public BaseBatteryBlock(BatterySpec spec) {
        super(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(2.0f, 3.0f));
        this.spec = spec;
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new BaseBatteryBlockEntity(pos, state);
    }
}
