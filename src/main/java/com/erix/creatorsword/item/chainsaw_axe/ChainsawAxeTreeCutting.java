package com.erix.creatorsword.item.chainsaw_axe;

import com.erix.creatorsword.CreatorSword;
import com.simibubi.create.content.kinetics.saw.TreeCutter;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockDropsEvent;

import java.util.HashSet;
import java.util.Set;

@EventBusSubscriber(modid = CreatorSword.MODID)
public final class ChainsawAxeTreeCutting {
    private static final Set<ServerPlayer> CUTTING = new HashSet<>();

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onBlockDrops(BlockDropsEvent event) {
        if (!(event.getBreaker() instanceof ServerPlayer player) || player.isCreative()
                || !(event.getTool().getItem() instanceof ChainsawAxeItem)
                || !(player.getMainHandItem().getItem() instanceof ChainsawAxeItem)
                || CUTTING.contains(player)) {
            return;
        }

        var state = event.getState();
        if (!TreeCutter.isLog(state) && !TreeCutter.isRoot(state)
                && !TreeCutter.canDynamicTreeCutFrom(state.getBlock())) {
            return;
        }

        var level = event.getLevel();
        var pos = event.getPos();
        CUTTING.add(player);
        try {
            var tree = TreeCutter.findDynamicTree(state.getBlock(), pos)
                    .orElseGet(() -> TreeCutter.findTree(level, pos, state));
            tree.destroyBlocks(level, player, (cutPos, drop) -> Block.popResource(level, cutPos, drop));
        } finally {
            CUTTING.remove(player);
        }
    }
}