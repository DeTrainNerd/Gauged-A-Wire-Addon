package net.interrouted.gaugedwires.content.devices.powerelectromagnet;

import com.simibubi.create.content.kinetics.belt.behaviour.TransportedItemStackHandlerBehaviour;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import net.createmod.catnip.math.VecHelper;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.patryk3211.powergrid.collections.ModdedSoundEvents;
import org.patryk3211.powergrid.electricity.electromagnet.MagnetizationParticleData;
import org.patryk3211.powergrid.electricity.electromagnet.MagnetizingBehaviour;

public class PowerElectromagnetMagnetizingBehavior extends MagnetizingBehaviour {
    public static final int CYCLE = 5;
    public static final int COLLAPSE_TIME = 4;
    public static final int ENTITY_SCAN = 5;

    public Mode mode;
    public int prevRunningTicks;
    public int runningTicks;
    public boolean running;
    private int entityScanCooldown;
    public Vec3 target;

    public final MagnetizingBehaviourSpecifics specifics;
    public <T extends SmartBlockEntity & MagnetizingBehaviourSpecifics> PowerElectromagnetMagnetizingBehavior(T be) {
        super(be);
        this.specifics = be;
    }

    @Override
    public void tick() {
        // super.tick();

        var world = getWorld();
        var pos = getPos();

        if(!running || world == null) {
            if(world != null && (!world.isClientSide || blockEntity.isVirtual())) {
                if(specifics.getFieldStrength() == 0)
                    return;
                if(entityScanCooldown > 0)
                    entityScanCooldown--;
                if(entityScanCooldown <= 0) {
                    entityScanCooldown = ENTITY_SCAN;

                    if(BlockEntityBehaviour.get(world, pos.below(2), TransportedItemStackHandlerBehaviour.TYPE) != null)
                        return;

                    for(var itemEntity : world.getEntitiesOfClass(ItemEntity.class, new AABB(pos.below()).deflate(.125f))) {
                        if(!itemEntity.isAlive() || !itemEntity.onGround())
                            continue;
                        if(!specifics.tryProcessInWorld(itemEntity, true))
                            continue;
                        start(Mode.WORLD, itemEntity.position().add(0, 0.25f, 0));
                        return;
                    }
                }

            }
            return;
        }

        if(world.isClientSide && runningTicks == -COLLAPSE_TIME) {
            prevRunningTicks = COLLAPSE_TIME;
            return;
        }

        if(world.isClientSide) {
            var r = world.random;

            var particleChance = specifics.getFieldStrength() / 8f;
            if(runningTicks < COLLAPSE_TIME - 10 && r.nextFloat() < particleChance) {
                var pos0 = pos.getCenter().relative(Direction.DOWN, 1.1f);
                var pos1 = target != null ? target.relative(Direction.DOWN, -0.1f) : pos0.relative(Direction.DOWN, 1.0f);
                var particlePos = VecHelper.lerp(r.nextFloat(), pos0, pos1).add(
                        (r.nextFloat() - 0.5f) * 0.2f,
                        (r.nextFloat() - 0.5f) * 0.2f,
                        (r.nextFloat() - 0.5f) * 0.2f
                );
                world.addParticle(new MagnetizationParticleData(pos), particlePos.x, particlePos.y, particlePos.z, 0, 0, 0);
            }
        }

        if(runningTicks == COLLAPSE_TIME && specifics.getFieldStrength() != 0) {
            if(mode == Mode.WORLD)
                applyInWorld();

            if(!world.isClientSide)
                blockEntity.sendData();
        }

        if((!world.isClientSide || blockEntity.isVirtual()) && runningTicks > CYCLE) {
            running = false;
            specifics.onMagnetizationComplete();
            blockEntity.sendData();
            return;
        }

        prevRunningTicks = runningTicks;
        runningTicks += getRunningTickSpeed();
        if(prevRunningTicks < COLLAPSE_TIME && runningTicks >= COLLAPSE_TIME) {
            runningTicks = COLLAPSE_TIME;
            // Pause the ticks until a packet is received
            if(world.isClientSide && !blockEntity.isVirtual())
                runningTicks = -COLLAPSE_TIME;
        }

        if(prevRunningTicks < COLLAPSE_TIME - 5 && runningTicks >= COLLAPSE_TIME - 5) {
            ModdedSoundEvents.MAGNETIZING.playOnServer(getWorld(), getPos(), 0.5f, 1);
        }

        if(running && specifics.getFieldStrength() == 0) {
            running = false;
            blockEntity.sendData();
        }
    }

}
