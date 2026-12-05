package com.tangtaizong.from_zero_to_infinity.datagen;

import com.tangtaizong.from_zero_to_infinity.FromZeroToInfinityMod;
import com.tangtaizong.from_zero_to_infinity.item.ModItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModelsProvider extends ItemModelProvider {
    public ModItemModelsProvider(PackOutput output,  ExistingFileHelper existingFileHelper) {
        super(output, FromZeroToInfinityMod.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        //basicItem(ModItems.ADAMANTIUM_INGOT.get());
        basicItem(ModItems.EARTHCORE_CRYSTAL.get());
        basicItem(ModItems.FROSTDEW_CRYSTAL.get());
        basicItem(ModItems.VOID_CRYSTAL.get());



    }
}