package com.erix.creatorsword.block.heavy_core_press;

import com.simibubi.create.content.kinetics.press.MechanicalPressBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class HeavyCorePressBlockEntity extends MechanicalPressBlockEntity {
    public HeavyCorePressBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @Override
    protected void applyBasinRecipe() {
        if (level == null || level.isClientSide || currentRecipe == null) return;
        var optionalBasin = getBasin();
        if (optionalBasin.isEmpty()) return;
        var basin = optionalBasin.get();
        if (!basin.canContinueProcessing()) return;

        int processed = 0;
        while (processed < 64 && matchBasinRecipe(currentRecipe)
                && com.simibubi.create.content.processing.basin.BasinRecipe.apply(basin, currentRecipe)) {
            processed++;
        }
        if (processed == 0) return;
        getProcessedRecipeTrigger().ifPresent(this::award);
        basin.inputTank.sendDataImmediately();
        basin.notifyChangeOfContents();
        sendData();
    }

    @Override
    public boolean canProcessInBulk() {
        return true;
    }
}
