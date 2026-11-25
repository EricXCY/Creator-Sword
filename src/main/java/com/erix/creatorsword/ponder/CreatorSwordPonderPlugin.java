package com.erix.creatorsword.ponder;

import com.erix.creatorsword.CreatorSword;
import com.erix.creatorsword.ponder.scenes.HeavyCorePressScenes;
import com.erix.creatorsword.ponder.scenes.SwordPedestalScenes;
import net.createmod.ponder.api.registration.PonderPlugin;
import net.createmod.ponder.api.registration.PonderSceneRegistrationHelper;
import net.createmod.ponder.foundation.PonderIndex;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import org.jetbrains.annotations.NotNull;

/** Client-only entry point for all Creator Sword tutorials. */
@EventBusSubscriber(modid = CreatorSword.MODID, value = Dist.CLIENT)
public final class CreatorSwordPonderPlugin implements PonderPlugin {
    @SubscribeEvent
    public static void setup(FMLClientSetupEvent event) {
        PonderIndex.addPlugin(new CreatorSwordPonderPlugin());
    }

    @Override
    public @NotNull String getModId() {
        return CreatorSword.MODID;
    }

    @Override
    public void registerScenes(@NotNull PonderSceneRegistrationHelper<ResourceLocation> helper) {
        SwordPedestalScenes.register(helper);
        HeavyCorePressScenes.register(helper);
    }
}
