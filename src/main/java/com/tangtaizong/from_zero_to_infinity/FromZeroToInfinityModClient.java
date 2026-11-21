package com.tangtaizong.from_zero_to_infinity;

import com.tangtaizong.from_zero_to_infinity.fluid.BaseFluidType;
import com.tangtaizong.from_zero_to_infinity.fluid.ModFluidTypes;
import com.tangtaizong.from_zero_to_infinity.fluid.ModFluids;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.concurrent.CompletableFuture;

import static com.tangtaizong.from_zero_to_infinity.fluid.ModFluidTypes.LCL_FLUID_TYPE;

// This class will not load on dedicated servers. Accessing client side code from here is safe.
@Mod(value = FromZeroToInfinityMod.MOD_ID, dist = Dist.CLIENT)
// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = FromZeroToInfinityMod.MOD_ID, value = Dist.CLIENT)
public class FromZeroToInfinityModClient {
    public FromZeroToInfinityModClient(ModContainer container) {
        // Allows NeoForge to create a config screen for this mod's configs.
        // The config screen is accessed by going to the Mods screen > clicking on your mod > clicking on config.
        // Do not forget to add translations for your config options to the en_us.json file.
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        // Some client setup code
        FromZeroToInfinityMod.LOGGER.info("HELLO FROM CLIENT SETUP");
        FromZeroToInfinityMod.LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
        event.enqueueWork(() -> {
            ItemBlockRenderTypes.setRenderLayer(ModFluids.STILL_LCL.get(), RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer(ModFluids.FLOWING_LCL.get(), RenderType.translucent());
        });

    }
    @SubscribeEvent
    public static void onClientExtensions(RegisterClientExtensionsEvent event) {
        event.registerFluidType(((BaseFluidType) ModFluidTypes.LCL_FLUID_TYPE.get()).getClientExtensions(),
                ModFluidTypes.LCL_FLUID_TYPE.get());
    }


}
