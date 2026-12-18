package net.interrouted.gaugedwires.datagen.recipes;

import com.simibubi.create.AllItems;
import com.simibubi.create.api.data.recipe.SequencedAssemblyRecipeGen;
import com.simibubi.create.content.fluids.transfer.FillingRecipe;
import com.simibubi.create.content.kinetics.deployer.DeployerApplicationRecipe;
import com.simibubi.create.content.kinetics.press.PressingRecipe;
import com.simibubi.create.content.kinetics.saw.CuttingRecipe;
import net.interrouted.gaugedwires.GaugedWires;
import net.interrouted.gaugedwires.content.registries.ModBlocks;
import net.interrouted.gaugedwires.content.registries.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.material.FlowingFluid;
import org.patryk3211.powergrid.collections.ModdedBlocks;
import org.patryk3211.powergrid.collections.ModdedFluids;
import org.patryk3211.powergrid.data.recipes.RecipeTags;
import org.patryk3211.powergrid.electricity.electromagnet.recipe.MagnetizingRecipe;

import java.util.concurrent.CompletableFuture;

public class SequencedAssembly extends SequencedAssemblyRecipeGen {
    public SequencedAssembly(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, GaugedWires.MODID);
        buildRecipes();
    }

    private void buildRecipes() {
        create("sequenced_assembly/lithium_battery_12v", i -> i.require(ModdedBlocks.CONDUCTIVE_CASING)
                .transitionTo(ModItems.INCOMPLETE_LITHIUM_BATTERY)
                .addOutput(ModBlocks.LITHIUM_BATTERY_12V, 100)
                .addOutput(ModdedBlocks.CONDUCTIVE_CASING, 5)
                .addOutput(Items.CHARCOAL, 2)
                .addOutput(AllItems.IRON_SHEET.get(), 2)
                .addOutput(ModItems.BATTERY_ELECTRODE, 2)
                .loops(1)
                .addStep(CuttingRecipe::new, s -> s)
                .addStep(DeployerApplicationRecipe::new, d -> d.require(ModItems.BATTERY_ELECTRODE))
                .addStep(DeployerApplicationRecipe::new, d -> d.require(ModItems.BATTERY_ELECTRODE))
                .addStep(FillingRecipe::new, f -> f.require((FlowingFluid) ModdedFluids.acid(), 250))
                .addStep(MagnetizingRecipe::new, m -> m)
        );

        create("sequenced_assembly/battery_electrode", i -> i.require(RecipeTags.ironSheet())
                .transitionTo(ModItems.INCOMPLETE_BATTERY_ELECTRODE)
                .addOutput(ModItems.BATTERY_ELECTRODE, 100)
                .addOutput(Items.CHARCOAL, 5)
                .addOutput(AllItems.IRON_SHEET.get(), 2)
                .loops(1)
                .addStep(DeployerApplicationRecipe::new, d -> d.require(Items.CHARCOAL))
                .addStep(PressingRecipe::new, p -> p)
        );

        create("sequenced_assembly/lithium_battery_120v", i -> i.require(ModdedBlocks.CONDUCTIVE_CASING)
                .transitionTo(ModItems.INCOMPLETE_LITHIUM_BATTERY)
                .addOutput(ModBlocks.LITHIUM_BATTERY_120V, 100)
                .addOutput(ModdedBlocks.CONDUCTIVE_CASING, 5)
                .addOutput(Items.CHARCOAL, 2)
                .addOutput(AllItems.IRON_SHEET.get(), 2)
                .addOutput(ModItems.BATTERY_ELECTRODE, 5)
                .loops(1)
                .addStep(CuttingRecipe::new, s -> s)
                .addStep(DeployerApplicationRecipe::new, d -> d.require(ModItems.BATTERY_ELECTRODE))
                .addStep(DeployerApplicationRecipe::new, d -> d.require(ModItems.BATTERY_ELECTRODE))
                .addStep(DeployerApplicationRecipe::new, d -> d.require(ModItems.BATTERY_ELECTRODE))
                .addStep(DeployerApplicationRecipe::new, d -> d.require(ModItems.BATTERY_ELECTRODE))
                .addStep(FillingRecipe::new, f -> f.require((FlowingFluid) ModdedFluids.acid(), 500))
                .addStep(MagnetizingRecipe::new, m -> m)
        );
    }
}
