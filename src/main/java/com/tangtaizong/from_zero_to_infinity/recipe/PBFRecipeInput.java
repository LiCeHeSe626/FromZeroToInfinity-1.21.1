package com.tangtaizong.from_zero_to_infinity.recipe;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;

public record PBFRecipeInput(
        ItemStack input0, ItemStack input1, ItemStack input2,
        ItemStack input3, ItemStack input4, ItemStack input5,
        ItemStack fuel
) implements RecipeInput {

    @Override
    public ItemStack getItem(int slot) {
        return switch (slot) {
            case 0 -> input0;
            case 1 -> input1;
            case 2 -> input2;
            case 3 -> input3;
            case 4 -> input4;
            case 5 -> input5;
            case 6 -> fuel;
            default -> throw new IllegalArgumentException("No item for index " + slot);
        };
    }

    @Override
    public int size() {
        return 7;
    }
}