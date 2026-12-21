package com.erix.creatorsword.item.frogport_grapple;

import com.erix.creatorsword.CreatorSword;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;

import org.joml.Matrix4f;
import org.joml.Vector3f;

import javax.annotation.Nullable;

@OnlyIn(Dist.CLIENT)
@EventBusSubscriber(modid = CreatorSword.MODID, value = Dist.CLIENT)
public class FrogportGrappleTongueRenderer {

    private static final Matrix4f WORLD_TO_CLIP = new Matrix4f();

    private static final ResourceLocation TONGUE_TEXTURE =
            ResourceLocation.fromNamespaceAndPath(CreatorSword.MODID, "textures/misc/tongue.png");

    @SubscribeEvent
    public static void onRenderLevel(RenderLevelStageEvent event) {
        if (event.getStage() == RenderLevelStageEvent.Stage.AFTER_LEVEL) {
            WORLD_TO_CLIP.set(event.getProjectionMatrix()).mul(event.getModelViewMatrix());
        }
    }

    static void render(PoseStack itemPose, MultiBufferSource buffer, CompoundTag tag,
                       float partialTick, float progress, boolean firstPerson) {
        Vec3 hook = getHookEndPos(tag, partialTick);
        if (hook == null) return;

        Vector3f mouth = itemPose.last().pose().transformPosition(0, -2 / 16f, -4 / 16f, new Vector3f());
        Vec3 start = new Vec3(mouth);
        Vec3 camera = Minecraft.getInstance().gameRenderer.getMainCamera().getPosition();
        Vec3 target = hook.subtract(camera);
        if (firstPerson) {
            Matrix4f clipToHand = new Matrix4f(RenderSystem.getProjectionMatrix())
                    .mul(RenderSystem.getModelViewMatrix()).invert();
            Vector3f point = clipToHand.mul(WORLD_TO_CLIP).transformProject(target.toVector3f());
            if (!point.isFinite()) return;
            target = new Vec3(point);
        }
        drawTongue(start, start.lerp(target, progress), buffer, firstPerson ? 0.13 : 0.05);
    }

    @Nullable
    private static Vec3 getHookEndPos(CompoundTag tag, float partialTicks) {
        Minecraft mc = Minecraft.getInstance();

        int entityId = tag.getInt(FrogportGrappleItem.KEY_ENTITY_ID);
        if (entityId != 0 && mc.level != null) {
            Entity e = mc.level.getEntity(entityId);
            if (e != null) {
                double x = Mth.lerp(partialTicks, e.xOld, e.getX());
                double y = Mth.lerp(partialTicks, e.yOld, e.getY()) + e.getBbHeight() * 0.5;
                double z = Mth.lerp(partialTicks, e.zOld, e.getZ());
                return new Vec3(x, y, z);
            }
        }

        if (tag.contains(FrogportGrappleItem.KEY_HOOK_X) && mc.level != null) {
            return FrogportHookTargetResolver.resolveCurrentWorldPos(mc.level, tag);
        }

        return null;
    }

    private static void drawTongue(Vec3 start, Vec3 end, MultiBufferSource buffer, double halfWidth) {
        Vec3 dir = end.subtract(start);
        if (dir.lengthSqr() < 1e-4) return;

        Vec3 side = dir.cross(new Vec3(0, 1, 0));
        if (side.lengthSqr() < 1e-4) {
            side = dir.cross(new Vec3(1, 0, 0));
        }

        side = side.normalize().scale(halfWidth);

        Vec3 s1 = start.add(side);
        Vec3 s2 = start.subtract(side);
        Vec3 e1 = end.add(side);
        Vec3 e2 = end.subtract(side);

        VertexConsumer vc = buffer.getBuffer(RenderType.entityCutoutNoCull(TONGUE_TEXTURE));
        PoseStack.Pose pose = new PoseStack().last();

        Vec3 normal = dir.cross(side).normalize();
        float nx = (float) normal.x;
        float ny = (float) normal.y;
        float nz = (float) normal.z;

        int light = 0xF000F0;
        int r = 255;
        int g = 255;
        int b = 255;
        int a = 255;

        float U0 = 0f, U1 = 1f, V0 = 0f, V1 = 1f;

        // 正面
        put(vc, pose, s1, r, g, b, a, light, nx, ny, nz, U0, V0);
        put(vc, pose, s2, r, g, b, a, light, nx, ny, nz, U1, V0);
        put(vc, pose, e2, r, g, b, a, light, nx, ny, nz, U1, V1);
        put(vc, pose, e1, r, g, b, a, light, nx, ny, nz, U0, V1);

        // 背面
        put(vc, pose, s1, r, g, b, a, light, -nx, -ny, -nz, U0, V0);
        put(vc, pose, e1, r, g, b, a, light, -nx, -ny, -nz, U0, V1);
        put(vc, pose, e2, r, g, b, a, light, -nx, -ny, -nz, U1, V1);
        put(vc, pose, s2, r, g, b, a, light, -nx, -ny, -nz, U1, V0);
    }

    private static void put(VertexConsumer vc, PoseStack.Pose pose,
                            Vec3 v, int r, int g, int b, int a,
                            int light, float nx, float ny, float nz,
                            float u, float vTex) {

        int overlay = OverlayTexture.NO_OVERLAY;
        int overlayU = overlay & 0xFFFF;
        int overlayV = (overlay >> 16) & 0xFFFF;

        int lightU = light & 0xFFFF;
        int lightV = (light >> 16) & 0xFFFF;

        vc.addVertex(pose, (float) v.x, (float) v.y, (float) v.z)
                .setColor(r, g, b, a)
                .setUv(u, vTex)
                .setUv1(overlayU, overlayV)
                .setUv2(lightU, lightV)
                .setNormal(pose, nx, ny, nz);
    }
}
