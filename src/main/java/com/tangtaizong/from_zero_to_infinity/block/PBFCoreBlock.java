package com.tangtaizong.from_zero_to_infinity.block;

import com.mojang.serialization.MapCodec;
import com.tangtaizong.from_zero_to_infinity.blockentity.PBFCoreBlockEntity;
import com.tangtaizong.from_zero_to_infinity.menu.PBFCoreMenu;
import com.tangtaizong.from_zero_to_infinity.structure.PBF;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

public class PBFCoreBlock extends BaseEntityBlock {

    public PBFCoreBlock(Properties props) { super(props); }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return null;
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new PBFCoreBlockEntity(pos, state);
    }

    @Override
    public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos,
                                            Player player, BlockHitResult hit) {
        if (level.isClientSide()) {
            return InteractionResult.SUCCESS;
        }

        if (PBF.isFormed(level, pos)) {
            if (player instanceof ServerPlayer sp) {
                sp.openMenu(state.getMenuProvider(level, pos));
            }
        } else {
            player.displayClientMessage(
                    Component.translatable("message.from_zero_to_infinity.pbf_not_formed"),
                    true);
        }
        return InteractionResult.CONSUME;
    }

    @Nullable
    @Override
    public MenuProvider getMenuProvider(BlockState state, Level level, BlockPos pos) {
        BlockEntity be = level.getBlockEntity(pos);
        if (!(be instanceof PBFCoreBlockEntity core)) return null;
        return new SimpleMenuProvider(
                (containerId, playerInv, player) -> new PBFCoreMenu(
                        containerId, playerInv,
                        core.getInventory(),                       // 原 core.inventory（private，编译失败）
                        ContainerLevelAccess.create(level, pos)
                ),                                                  // 原第 5 个参数 core 已删除
                Component.translatable("menu.from_zero_to_infinity.pbf_core"));
    }
}