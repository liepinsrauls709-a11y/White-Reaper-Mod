package com.whitereaper.client;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;

public final class WhiteReaperArmorModel extends HumanoidModel<HumanoidRenderState> {
    public WhiteReaperArmorModel(net.minecraft.client.model.geom.ModelPart root) {
        super(root);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = HumanoidModel.createMesh(new CubeDeformation(0.45F), 0.0F);
        PartDefinition root = mesh.getRoot();

        PartDefinition head = root.getChild("head");
        PartDefinition body = root.getChild("body");
        PartDefinition leftArm = root.getChild("left_arm");
        PartDefinition rightArm = root.getChild("right_arm");
        PartDefinition leftLeg = root.getChild("left_leg");
        PartDefinition rightLeg = root.getChild("right_leg");

        // OPEN-FACE CROWN / HELMET
        head.addOrReplaceChild("crown_center",
                CubeListBuilder.create().texOffs(0, 0)
                        .addBox(-1.0F, -11.5F, -1.5F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.15F)),
                PartPose.ZERO);

        head.addOrReplaceChild("crown_left",
                CubeListBuilder.create().texOffs(10, 0)
                        .addBox(-0.6F, -4.5F, -0.8F, 1.2F, 5.0F, 1.6F, new CubeDeformation(0.1F)),
                PartPose.offsetAndRotation(-3.8F, -7.0F, 0.0F, 0.0F, 0.0F, -0.55F));

        head.addOrReplaceChild("crown_right",
                CubeListBuilder.create().texOffs(10, 0)
                        .addBox(-0.6F, -4.5F, -0.8F, 1.2F, 5.0F, 1.6F, new CubeDeformation(0.1F)),
                PartPose.offsetAndRotation(3.8F, -7.0F, 0.0F, 0.0F, 0.0F, 0.55F));

        head.addOrReplaceChild("left_cheek",
                CubeListBuilder.create().texOffs(18, 0)
                        .addBox(-5.0F, -6.8F, -4.8F, 1.2F, 5.5F, 2.2F, new CubeDeformation(0.12F)),
                PartPose.ZERO);
        head.addOrReplaceChild("right_cheek",
                CubeListBuilder.create().texOffs(18, 0)
                        .addBox(3.8F, -6.8F, -4.8F, 1.2F, 5.5F, 2.2F, new CubeDeformation(0.12F)),
                PartPose.ZERO);

        // LAYERED GOTHIC CHEST
        body.addOrReplaceChild("upper_plate",
                CubeListBuilder.create().texOffs(0, 12)
                        .addBox(-5.0F, -0.7F, -3.0F, 10.0F, 4.0F, 1.5F, new CubeDeformation(0.12F)),
                PartPose.ZERO);

        body.addOrReplaceChild("lower_plate",
                CubeListBuilder.create().texOffs(24, 12)
                        .addBox(-4.2F, 3.0F, -2.9F, 8.4F, 5.2F, 1.3F, new CubeDeformation(0.1F)),
                PartPose.ZERO);

        body.addOrReplaceChild("waist_plate",
                CubeListBuilder.create().texOffs(0, 20)
                        .addBox(-3.7F, 7.6F, -2.8F, 7.4F, 3.6F, 1.15F, new CubeDeformation(0.1F)),
                PartPose.ZERO);

        // Rear hanging armored skirt panels
        body.addOrReplaceChild("skirt_left",
                CubeListBuilder.create().texOffs(20, 20)
                        .addBox(-1.7F, 0.0F, -0.7F, 3.4F, 8.0F, 1.4F, new CubeDeformation(0.05F)),
                PartPose.offsetAndRotation(-2.15F, 9.0F, 2.4F, 0.18F, 0.0F, 0.10F));
        body.addOrReplaceChild("skirt_right",
                CubeListBuilder.create().texOffs(20, 20)
                        .addBox(-1.7F, 0.0F, -0.7F, 3.4F, 8.0F, 1.4F, new CubeDeformation(0.05F)),
                PartPose.offsetAndRotation(2.15F, 9.0F, 2.4F, 0.18F, 0.0F, -0.10F));

        // LARGE LAYERED PAULDRONS
        addShoulder(leftArm, true);
        addShoulder(rightArm, false);

        // GREAVES + KNEE SPIKES
        addGreave(leftLeg);
        addGreave(rightLeg);

        return LayerDefinition.create(mesh, 64, 64);
    }

    private static void addShoulder(PartDefinition arm, boolean left) {
        float s = left ? 1.0F : -1.0F;

        arm.addOrReplaceChild("pauldron",
                CubeListBuilder.create().texOffs(34, 0)
                        .addBox(-3.35F, -3.4F, -3.25F, 6.7F, 3.3F, 6.5F, new CubeDeformation(0.18F)),
                PartPose.ZERO);

        arm.addOrReplaceChild("pauldron_edge",
                CubeListBuilder.create().texOffs(34, 10)
                        .addBox(-3.9F, -1.0F, -2.7F, 7.8F, 1.4F, 5.4F, new CubeDeformation(0.08F)),
                PartPose.ZERO);

        arm.addOrReplaceChild("outer_spike",
                CubeListBuilder.create().texOffs(56, 0)
                        .addBox(-0.55F, -0.5F, -0.55F, 1.1F, 5.4F, 1.1F, new CubeDeformation(0.06F)),
                PartPose.offsetAndRotation(3.5F * s, -2.0F, 0.0F, 0.0F, 0.0F, 0.82F * s));

        arm.addOrReplaceChild("front_spike",
                CubeListBuilder.create().texOffs(56, 8)
                        .addBox(-0.45F, -0.45F, -0.45F, 0.9F, 4.5F, 0.9F, new CubeDeformation(0.05F)),
                PartPose.offsetAndRotation(2.8F * s, -1.7F, -2.3F, 0.42F, 0.0F, 0.72F * s));

        arm.addOrReplaceChild("back_spike",
                CubeListBuilder.create().texOffs(56, 8)
                        .addBox(-0.45F, -0.45F, -0.45F, 0.9F, 4.5F, 0.9F, new CubeDeformation(0.05F)),
                PartPose.offsetAndRotation(2.8F * s, -1.7F, 2.3F, -0.42F, 0.0F, 0.72F * s));
    }

    private static void addGreave(PartDefinition leg) {
        leg.addOrReplaceChild("greave",
                CubeListBuilder.create().texOffs(0, 28)
                        .addBox(-2.55F, 5.0F, -2.6F, 5.1F, 6.2F, 5.2F, new CubeDeformation(0.12F)),
                PartPose.ZERO);

        leg.addOrReplaceChild("knee",
                CubeListBuilder.create().texOffs(22, 28)
                        .addBox(-2.75F, 3.2F, -3.5F, 5.5F, 2.3F, 1.3F, new CubeDeformation(0.06F)),
                PartPose.ZERO);

        leg.addOrReplaceChild("knee_spike",
                CubeListBuilder.create().texOffs(38, 28)
                        .addBox(-0.5F, -0.5F, -0.5F, 1.0F, 3.5F, 1.0F, new CubeDeformation(0.05F)),
                PartPose.offsetAndRotation(0.0F, 4.4F, -3.6F, 0.86F, 0.0F, 0.0F));
    }
}
