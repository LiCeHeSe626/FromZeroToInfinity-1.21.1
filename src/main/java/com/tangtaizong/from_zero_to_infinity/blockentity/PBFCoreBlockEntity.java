package com.tangtaizong.from_zero_to_infinity.blockentity;

import com.tangtaizong.from_zero_to_infinity.recipe.ModRecipes;
import com.tangtaizong.from_zero_to_infinity.recipe.PBFRecipe;
import com.tangtaizong.from_zero_to_infinity.recipe.PBFRecipeInput;
import com.tangtaizong.from_zero_to_infinity.structure.PBF;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemStackHandler;

import java.util.Optional;

public class PBFCoreBlockEntity extends BlockEntity {

    private final ItemStackHandler inventory = new ItemStackHandler(8) {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
        }
    };

    private boolean formed;
    private int progress;
    private int maxProgress;

    public PBFCoreBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.PBF_CORE.get(), pos, state);   // 原 PBFBlockEntities.PBF_CORE.get()
    }

    public IItemHandler getInventory() { return inventory; }
    public boolean isFormed() { return formed; }
    public int getProgress() { return progress; }
    public int getMaxProgress() { return maxProgress; }

    public static void serverTick(Level level, BlockPos pos, BlockState state, PBFCoreBlockEntity be) {
        boolean wasFormed = be.formed;
        be.formed = PBF.isFormed(level, pos);
        if (wasFormed != be.formed) {
            be.setChangedAndSync();
        }
        if (!be.formed) {
            be.resetProgress();
            return;
        }

        RecipeManager recipes = level.getRecipeManager();
        PBFRecipeInput input = new PBFRecipeInput(
                be.inventory.getStackInSlot(0),
                be.inventory.getStackInSlot(1),
                be.inventory.getStackInSlot(2),
                be.inventory.getStackInSlot(3),
                be.inventory.getStackInSlot(4),
                be.inventory.getStackInSlot(5),
                be.inventory.getStackInSlot(7)
        );

        Optional<RecipeHolder<PBFRecipe>> optional =
                recipes.getRecipeFor(ModRecipes.PBF_TYPE.get(), input, level);

        if (optional.isEmpty()) {
            be.resetProgress();
            return;
        }

        PBFRecipe recipe = optional.get().value();

        if (optional.isEmpty()) {
            be.resetProgress();
            return;
        }


        ItemStack result = recipe.assemble(input, level.registryAccess());

        ItemStack outputSlot = be.inventory.getStackInSlot(6);
        if (!outputSlot.isEmpty()) {
            if (!ItemStack.isSameItemSameComponents(outputSlot, result)) {
                be.resetProgress();
                return;
            }
            if (outputSlot.getCount() + result.getCount() > outputSlot.getMaxStackSize()) {
                be.resetProgress();
                return;
            }
        }

        if (be.maxProgress != recipe.getProcessingTime()) {
            be.progress = 0;
            be.maxProgress = recipe.getProcessingTime();
            be.setChangedAndSync();
        }

        be.progress++;
        if (be.progress % 20 == 0) {
            be.setChangedAndSync();
        }

        if (be.progress < be.maxProgress) {
            be.setChanged();
            return;
        }

        int usedInputs = recipe.getInputIngredients().size();
        for (int i = 0; i < usedInputs; i++) {
            be.inventory.extractItem(i, 1, false);
        }
        be.inventory.extractItem(7, 1, false);

        if (outputSlot.isEmpty()) {
            be.inventory.setStackInSlot(6, result);
        } else {
            outputSlot.grow(result.getCount());
            be.inventory.setStackInSlot(6, outputSlot);
        }

        be.progress = 0;
        be.maxProgress = 0;
        be.setChangedAndSync();
    }

    private void resetProgress() {
        if (this.progress != 0 || this.maxProgress != 0) {
            this.progress = 0;
            this.maxProgress = 0;
            this.setChangedAndSync();
        }
    }

    private void setChangedAndSync() {
        this.setChanged();
        if (this.level != null) {
            this.level.sendBlockUpdated(this.worldPosition, this.getBlockState(),
                    this.getBlockState(), Block.UPDATE_CLIENTS);
        }
    }

    @Override
    public void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putBoolean("Formed", this.formed);
        tag.putInt("Progress", this.progress);
        tag.putInt("MaxProgress", this.maxProgress);
        tag.put("Inventory", this.inventory.serializeNBT(registries));
    }

    @Override
    public void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        this.formed = tag.getBoolean("Formed");
        this.progress = tag.getInt("Progress");
        this.maxProgress = tag.getInt("MaxProgress");
        this.inventory.deserializeNBT(registries, tag.getCompound("Inventory"));
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        CompoundTag tag = new CompoundTag();
        tag.putInt("Progress", this.progress);
        tag.putInt("MaxProgress", this.maxProgress);
        tag.putBoolean("Formed", this.formed);
        return tag;
    }
}