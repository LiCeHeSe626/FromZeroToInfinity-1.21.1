package com.tangtaizong.from_zero_to_infinity.recipe;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;

import java.util.List;

public class PBFRecipe implements Recipe<PBFRecipeInput> {

    private final List<Ingredient> inputs;   // 1~6，未声明槽必须为空
    private final Ingredient fuel;
    private final ItemStack result;
    private final int processingTime;        // 所需 tick 数

    public PBFRecipe(List<Ingredient> inputs, Ingredient fuel, ItemStack result, int processingTime) {
        if (inputs.isEmpty() || inputs.size() > 6) {
            throw new IllegalArgumentException("PBF recipe needs 1~6 inputs, got " + inputs.size());
        }
        if (processingTime <= 0) {
            throw new IllegalArgumentException("processingTime must be > 0, got " + processingTime);
        }
        this.inputs = List.copyOf(inputs);
        this.fuel = fuel;
        this.result = result;
        this.processingTime = processingTime;
    }

    public List<Ingredient> getInputIngredients() { return this.inputs; }
    public Ingredient getFuel() { return this.fuel; }
    public ItemStack getResultItemRaw() { return this.result; }
    public int getProcessingTime() { return this.processingTime; }

    @Override
    public boolean matches(PBFRecipeInput input, Level level) {
        int declared = this.inputs.size();
        for (int i = 0; i < 6; i++) {
            ItemStack stack = input.getItem(i);
            if (i < declared) {
                if (!this.inputs.get(i).test(stack)) return false;
            } else {
                if (!stack.isEmpty()) return false;
            }
        }
        return this.fuel.test(input.getItem(6));
    }

    @Override
    public ItemStack assemble(PBFRecipeInput input, HolderLookup.Provider registries) {
        return this.result.copy();
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider registries) {
        return this.result;
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        NonNullList<Ingredient> list = NonNullList.create();
        list.addAll(this.inputs);
        list.add(this.fuel);
        return list;
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return true;
    }

    @Override
    public RecipeType<?> getType() {
        return ModRecipes.PBF_TYPE.get();
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipes.PBF_SERIALIZER.get();
    }
}