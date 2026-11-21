package com.tangtaizong.from_zero_to_infinity.fluid;

import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;

public abstract class LCLFluid extends BaseFlowingFluid {
    public LCLFluid() {
        super(ModFluids.LCL_PROPERTIES);
    }
    public static class Source extends LCLFluid {



        @Override
        public boolean isSource(FluidState fluidState) {
            return true;
        }

        @Override
        public int getAmount(FluidState fluidState) {
            return 8;
        }
    }
    public static class Flowing extends LCLFluid {


        @Override
        public boolean isSource(FluidState state) {
            return false;
        }

        @Override
        public int getAmount(FluidState state) {
            return state.getValue(LEVEL);
        }
        @Override
        protected  void createFluidStateDefinition(StateDefinition.Builder<Fluid,FluidState> builder) {
            super.createFluidStateDefinition(builder);
            builder.add(LEVEL);
        }
    }
}
