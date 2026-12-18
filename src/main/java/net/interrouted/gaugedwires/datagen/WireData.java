package net.interrouted.gaugedwires.datagen;

import com.google.gson.JsonObject;
import com.mojang.serialization.JsonOps;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import org.patryk3211.powergrid.electricity.wire.registry.WireItemEntry;

import java.util.concurrent.CompletableFuture;

public class WireData {
    private CompletableFuture<?> saveWireEntry(CachedOutput cache, PackOutput packOutput, String wireName, WireItemEntry entry) {
        return DataProvider.saveStable(
                cache,
                WireItemEntry.CODEC.encode(entry, JsonOps.INSTANCE, new JsonObject()).result().orElseThrow(),
                packOutput.getOutputFolder().resolve("data/gauged_wires/powergrid/wire_types/" + wireName + ".json")
        );
    }


}
