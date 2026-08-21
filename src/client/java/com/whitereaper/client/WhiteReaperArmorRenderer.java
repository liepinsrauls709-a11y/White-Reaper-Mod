package com.whitereaper.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.fabric.api.client.rendering.v1.ArmorRenderer;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

public final class WhiteReaperArmorRenderer implements ArmorRenderer {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath("white_reaper", "textures/entity/reaper_armor.png");

    private final WhiteReaperArmorModel model;

    public WhiteReaperArmorRenderer(EntityRendererProvider.Context context) {
        this.model = new WhiteReaperArmorModel(context.bakeLayer(WhiteReaperClient.ARMOR_LAYER));
    }

    @Override
    public void render(
            PoseStack poseStack,
            SubmitNodeCollector queue,
            ItemStack stack,
            HumanoidRenderState state,
            EquipmentSlot slot,
            int light,
            HumanoidModel<HumanoidRenderState> contextModel
    ) {
        contextModel.copyPropertiesTo(model);
        model.setAllVisible(false);

        switch (slot) {
            case HEAD -> {
                model.head.visible = true;
                model.hat.visible = false;
            }
            case CHEST -> {
                model.body.visible = true;
                model.leftArm.visible = true;
                model.rightArm.visible = true;
            }
            case LEGS -> {
                model.body.visible = true;
                model.leftLeg.visible = true;
                model.rightLeg.visible = true;
            }
            case FEET -> {
                model.leftLeg.visible = true;
                model.rightLeg.visible = true;
            }
            default -> { return; }
        }

        queue.submitModel(
                model,
                state,
                poseStack,
                model.renderType(TEXTURE),
                light,
                OverlayTexture.NO_OVERLAY,
                state.outlineColor,
                null
        );
    }
}
