package com.tangtaizong.from_zero_to_infinity.fluid;

import com.tangtaizong.from_zero_to_infinity.FromZeroToInfinityMod;
import com.tangtaizong.from_zero_to_infinity.block.ModBlocks;
import com.tangtaizong.from_zero_to_infinity.item.ModItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModFluids {
    public static final DeferredRegister<Fluid> FLUIDS =
            DeferredRegister.create(BuiltInRegistries.FLUID, FromZeroToInfinityMod.MOD_ID);
    public static final Supplier<FlowingFluid> STILL_LCL=FLUIDS.register("lcl",
    LCLFluid.Source::new);
    public static final Supplier<FlowingFluid> FLOWING_LCL = FLUIDS.register("flowing_lcl",
    LCLFluid.Flowing::new);
    public static final BaseFlowingFluid.Properties LCL_PROPERTIES = new BaseFlowingFluid.Properties(
    ModFluidTypes.LCL_FLUID_TYPE,STILL_LCL,FLOWING_LCL)
            .slopeFindDistance(2)
            .levelDecreasePerBlock(1)
            .block(ModBlocks.LCL_FLUID_BLOCK)
            .bucket(ModItems.LCL_BUCKET)
            ;
    public static  void register(IEventBus eventBus) {
        FLUIDS.register(eventBus);
    }
}
