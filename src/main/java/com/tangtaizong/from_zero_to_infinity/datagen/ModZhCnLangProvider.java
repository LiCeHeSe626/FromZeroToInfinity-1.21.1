package com.tangtaizong.from_zero_to_infinity.datagen;

import com.tangtaizong.from_zero_to_infinity.FromZeroToInfinityMod;
import com.tangtaizong.from_zero_to_infinity.block.ModBlocks;
import com.tangtaizong.from_zero_to_infinity.item.ModItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class ModZhCnLangProvider extends LanguageProvider {
    public ModZhCnLangProvider(PackOutput output) {
        super(output, FromZeroToInfinityMod.MOD_ID, "zh_cn");
    }

    @Override
    protected void addTranslations() {
        //add(ModItems.TRITANIUM_INGOT.get(), "三钛锭");
        add(ModItems.EARTHCORE_CRYSTAL.get(), "地核结晶");
        add(ModItems.FROSTDEW_CRYSTAL.get(), "霜露结晶");
        add(ModItems.VOID_CRYSTAL.get(), "虚空结晶");




    }
}