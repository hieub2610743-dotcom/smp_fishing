package com.smp.fishing.service;

import com.smp.fishing.item.ModItems;
import com.smp.fishing.model.BaitType;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.BlockTags;

/** Đào đất có 30% được giun. */
public final class WormDrop {
    public static void register() {
        PlayerBlockBreakEvents.AFTER.register((world, player, pos, state, blockEntity) -> {
            if (!world.isClient && !player.getAbilities().creativeMode
                && state.isIn(BlockTags.DIRT) && world.random.nextFloat() < 0.30f) {
                Block.dropStack(world, pos, new ItemStack(ModItems.BAIT_ITEMS.get(BaitType.WORM_BAIT)));
            }
        });
    }
}
