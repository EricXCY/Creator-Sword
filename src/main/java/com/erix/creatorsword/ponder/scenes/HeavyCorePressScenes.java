package com.erix.creatorsword.ponder.scenes;

import com.erix.creatorsword.block.heavy_core_press.HeavyCorePressBlocks;

import net.createmod.ponder.api.registration.PonderSceneRegistrationHelper;
import net.minecraft.resources.ResourceLocation;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.content.kinetics.press.MechanicalPressBlockEntity;
import com.simibubi.create.content.kinetics.press.PressingBehaviour.Mode;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder;
import net.createmod.catnip.math.Pointing;
import net.createmod.ponder.api.element.ElementLink;
import net.createmod.ponder.api.element.WorldSectionElement;
import net.createmod.ponder.api.scene.SceneBuilder;
import net.createmod.ponder.api.scene.SceneBuildingUtil;
import net.createmod.ponder.api.scene.Selection;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

public final class HeavyCorePressScenes {
    private HeavyCorePressScenes() {}

    public static void register(PonderSceneRegistrationHelper<ResourceLocation> helper) {
        var id = HeavyCorePressBlocks.HEAVY_CORE_PRESS.getId();
        helper.addStoryBoard(id, ResourceLocation.fromNamespaceAndPath("create", "mechanical_press/pressing"), HeavyCorePressScenes::pressing);
    }
    private static void prepare(CreateSceneBuilder scene, SceneBuildingUtil util) {
        scene.world().modifyBlocks(util.select().everywhere(), state -> {
            if (state.is(AllBlocks.MECHANICAL_PRESS.get()))
                return HeavyCorePressBlocks.HEAVY_CORE_PRESS.getDefaultState()
                    .setValue(com.simibubi.create.content.kinetics.press.MechanicalPressBlock.HORIZONTAL_FACING,
                        state.getValue(com.simibubi.create.content.kinetics.press.MechanicalPressBlock.HORIZONTAL_FACING));
            if (state.is(Blocks.ANDESITE) || state.is(Blocks.POLISHED_ANDESITE))
                return Blocks.OAK_PLANKS.defaultBlockState();
            if (state.is(Blocks.GRAY_CONCRETE) || state.is(Blocks.LIGHT_GRAY_CONCRETE))
                return Blocks.SPRUCE_PLANKS.defaultBlockState();
            return state;
        }, false);
        for (int x = 0; x < 5; x++) for (int z = 0; z < 5; z++)
            scene.world().setBlock(util.grid().at(x, 0, z),
                ((x + z) % 2 == 0 ? Blocks.OAK_PLANKS : Blocks.SPRUCE_PLANKS).defaultBlockState(), false);
    }
   public static void pressing(SceneBuilder builder, SceneBuildingUtil util) {
      CreateSceneBuilder scene = new CreateSceneBuilder(builder);
      scene.title("heavy_core_press", "Bulk Processing with the Heavy Core Press");
      scene.configureBasePlate(0, 0, 5);
      prepare(scene, util);
      scene.world().showSection(util.select().layer(0), Direction.UP);
      scene.idle(5);
      ElementLink<WorldSectionElement> depot = scene.world().showIndependentSection(util.select().position(2, 1, 1), Direction.DOWN);
      scene.world().moveSection(depot, util.vector().of(0.0, 0.0, 1.0), 0);
      scene.idle(10);
      Selection pressS = util.select().position(2, 3, 2);
      BlockPos pressPos = util.grid().at(2, 3, 2);
      BlockPos depotPos = util.grid().at(2, 1, 1);
      scene.world().setKineticSpeed(pressS, 0.0F);
      scene.world().showSection(pressS, Direction.DOWN);
      scene.idle(10);
      scene.world().showSection(util.select().fromTo(2, 1, 3, 2, 1, 5), Direction.NORTH);
      scene.idle(3);
      scene.world().showSection(util.select().position(2, 2, 3), Direction.SOUTH);
      scene.idle(3);
      scene.world().showSection(util.select().position(2, 3, 3), Direction.NORTH);
      scene.world().setKineticSpeed(pressS, -32.0F);
      scene.effects().indicateSuccess(pressPos);
      scene.idle(10);
      Vec3 pressSide = util.vector().blockSurface(pressPos, Direction.WEST);
      scene.overlay().showText(60).pointAt(pressSide).placeNearTarget().attachKeyFrame().text("The Heavy Core Press can process items beneath it in bulk.");
      scene.idle(70);
      scene.overlay()
         .showText(60)
         .pointAt(pressSide.subtract(0.0, 2.0, 0.0))
         .placeNearTarget()
         .text("Place a stack of items on a Depot beneath the press, or drop them directly below it.");
      scene.idle(50);
      ItemStack gold = new ItemStack(Items.GOLD_INGOT, 64);
      scene.world().createItemOnBeltLike(depotPos, Direction.NORTH, gold);
      Vec3 depotCenter = util.vector().centerOf(depotPos.south());
      scene.overlay().showControls(depotCenter, Pointing.UP, 30).withItem(gold);
      scene.idle(10);
      Class<MechanicalPressBlockEntity> type = MechanicalPressBlockEntity.class;
      scene.world().modifyBlockEntity(pressPos, type, pte -> pte.getPressingBehaviour().start(Mode.BELT));
      scene.idle(30);
      scene.world().modifyBlockEntity(pressPos, type, pte -> pte.getPressingBehaviour().makePressingParticleEffect(depotCenter.add(0.0, 0.5, 0.0), gold));
      scene.world().removeItemsFromBelt(depotPos);
      ItemStack sheet = AllItems.GOLDEN_SHEET.asStack(64);
      scene.world().createItemOnBeltLike(depotPos, Direction.UP, sheet);
      scene.idle(10);
      scene.overlay().showControls(depotCenter, Pointing.UP, 50).withItem(sheet);
      scene.idle(60);
   }
}
