package com.tangtaizong.from_zero_to_infinity.menu;

import com.tangtaizong.from_zero_to_infinity.block.ModBlocks;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.neoforged.neoforge.items.SlotItemHandler;

public class PBFCoreMenu extends AbstractContainerMenu {

    public static final int INPUT_COUNT = 6;
    public static final int SLOT_OUTPUT = 6;
    public static final int SLOT_FUEL = 7;

    private final IItemHandler handler;
    private final ContainerLevelAccess access;

    // 客户端构造器
    public PBFCoreMenu(int containerId, Inventory playerInv) {
        this(containerId, playerInv, new ItemStackHandler(8), ContainerLevelAccess.NULL);
    }

    // 服务端构造器
    public PBFCoreMenu(int containerId, Inventory playerInv, IItemHandler handler, ContainerLevelAccess access) {
        super(ModMenus.PBF_CORE.get(), containerId);
        this.handler = handler;
        this.access = access;

        // 6 输入槽
        for (int i = 0; i < INPUT_COUNT; i++) {
            this.addSlot(new SlotItemHandler(handler, i, 26 + i * 18, 20));
        }
        // 输出槽
        this.addSlot(new SlotItemHandler(handler, SLOT_OUTPUT, 134, 56) {
            @Override public boolean mayPlace(ItemStack stack) { return false; }
        });
        // 燃料槽
        this.addSlot(new SlotItemHandler(handler, SLOT_FUEL, 26, 56));

        // 玩家背包
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                this.addSlot(new Slot(playerInv, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
            }
        }
        // 快捷栏
        for (int col = 0; col < 9; col++) {
            this.addSlot(new Slot(playerInv, col, 8 + col * 18, 142));
        }
    }

    @Override
    public boolean stillValid(Player player) {
        return AbstractContainerMenu.stillValid(this.access, player, ModBlocks.PBF_CORE.get());
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = this.slots.get(index);
        if (slot == null || !slot.hasItem()) return ItemStack.EMPTY;

        ItemStack raw = slot.getItem();
        ItemStack copy = raw.copy();

        if (index == SLOT_OUTPUT) {
            if (!this.moveItemStackTo(raw, 8, 44, true)) return ItemStack.EMPTY;
            slot.onQuickCraft(raw, copy);
        } else if (index >= 8 && index < 44) {
            if (this.isFuel(raw) && this.handler.getStackInSlot(SLOT_FUEL).isEmpty()) {
                if (!this.moveItemStackTo(raw, SLOT_FUEL, SLOT_FUEL + 1, false)) return ItemStack.EMPTY;
            } else if (!this.moveItemStackTo(raw, 0, INPUT_COUNT, false)) {
                return ItemStack.EMPTY;
            }
        } else if (index < INPUT_COUNT || index == SLOT_FUEL) {
            if (!this.moveItemStackTo(raw, 8, 44, false)) return ItemStack.EMPTY;
        }

        if (raw.isEmpty()) slot.set(ItemStack.EMPTY);
        else slot.setChanged();

        slot.onTake(player, raw);
        return copy;
    }

    private boolean isFuel(ItemStack stack) {
        return stack.getItem() == Items.COAL || stack.getItem() == Items.CHARCOAL;
    }
}