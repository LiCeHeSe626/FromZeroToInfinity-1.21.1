package com.tangtaizong.from_zero_to_infinity.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;

public class PBFRecipeSerializer implements RecipeSerializer<PBFRecipe> {

    public static final MapCodec<PBFRecipe> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
            Ingredient.CODEC.listOf(1, 6).fieldOf("inputs").forGetter(PBFRecipe::getInputIngredients),
            Ingredient.CODEC.fieldOf("fuel").forGetter(PBFRecipe::getFuel),
            ItemStack.CODEC.fieldOf("result").forGetter(PBFRecipe::getResultItemRaw),
            Codec.INT.fieldOf("processingTime").forGetter(PBFRecipe::getProcessingTime)
    ).apply(inst, PBFRecipe::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, PBFRecipe> STREAM_CODEC =
            StreamCodec.composite(
                    Ingredient.CONTENTS_STREAM_CODEC.apply(ByteBufCodecs.list(6)), PBFRecipe::getInputIngredients,
                    Ingredient.CONTENTS_STREAM_CODEC, PBFRecipe::getFuel,
                    ItemStack.STREAM_CODEC, PBFRecipe::getResultItemRaw,
                    ByteBufCodecs.VAR_INT, PBFRecipe::getProcessingTime,
                    PBFRecipe::new
            );

    @Override
    public MapCodec<PBFRecipe> codec() {
        return CODEC;
    }

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, PBFRecipe> streamCodec() {
        return STREAM_CODEC;
    }
}