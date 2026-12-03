package com.dohtitans.mod.client;

import com.dohtitans.mod.ArmouredTitanEntity;
import com.dohtitans.mod.DohTitansMod;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** Armoured Titan model, converted from the 1.16.5 mod (DOH: Titans). */
public class ArmouredTitanModel extends EntityModel<ArmouredTitanEntity> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(new ResourceLocation(DohTitansMod.MODID, "armoured_titan"), "main");
    private final ModelPart root;
    private final ModelPart RightArm;
    private final ModelPart Head;
    private final ModelPart LeftArm;
    private final ModelPart RightLeg;
    private final ModelPart LeftLeg;
    private final ModelPart left_arm_r1;
    private final ModelPart left_arm_r2;
    private final ModelPart left_arm_r3;
    private final ModelPart right_arm_r1;
    private final ModelPart right_arm_r2;
    private final ModelPart right_arm_r3;

    public ArmouredTitanModel(ModelPart root) {
        this.root = root;
        this.RightArm = root.getChild("RightArm");
        this.Head = root.getChild("Head");
        this.LeftArm = root.getChild("LeftArm");
        this.RightLeg = root.getChild("RightLeg");
        this.LeftLeg = root.getChild("LeftLeg");
        this.left_arm_r1 = root.getChild("LeftArm").getChild("left_arm_r1");
        this.left_arm_r2 = root.getChild("LeftArm").getChild("left_arm_r2");
        this.left_arm_r3 = root.getChild("LeftArm").getChild("left_arm_r3");
        this.right_arm_r1 = root.getChild("RightArm").getChild("right_arm_r1");
        this.right_arm_r2 = root.getChild("RightArm").getChild("right_arm_r2");
        this.right_arm_r3 = root.getChild("RightArm").getChild("right_arm_r3");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition pd_RightArm = root.addOrReplaceChild("RightArm", CubeListBuilder.create()
                .texOffs(66, 36).addBox(-3.75F, 13.5F, -1.75F, 2F, 3F, 3F)
                .texOffs(96, 70).addBox(-3.75F, 16.5F, -1.75F, 1F, 1F, 3F)
                .texOffs(34, 47).addBox(-4.5F, -3.5F, -2.25F, 4F, 9F, 4F)
                .texOffs(32, 60).addBox(-4.25F, -3F, -1.75F, 4F, 8F, 3F)
                .texOffs(76, 47).addBox(-4F, -3F, -2.5F, 3F, 8F, 3F)
                .texOffs(76, 36).addBox(-4F, -3F, -1F, 3F, 8F, 3F)
                .texOffs(18, 60).addBox(-4.75F, -3F, -1.75F, 4F, 8F, 3F)
                .texOffs(64, 65).addBox(-4F, 5.5F, -1.75F, 3F, 8F, 3F)
                .texOffs(30, 91).addBox(-3.5F, 6F, -2F, 2F, 7F, 2F)
                .texOffs(62, 84).addBox(-3.75F, 6F, -1.25F, 3F, 7F, 2F)
                .texOffs(90, 54).addBox(-3.5F, 6F, -0.5F, 2F, 7F, 2F)
                .texOffs(52, 84).addBox(-4.25F, 6F, -1.25F, 3F, 7F, 2F),
                PartPose.offsetAndRotation(-7.5F, -9F, 0.5F, 0F, 0F, 0F));
        PartDefinition pd_right_arm_r1 = pd_RightArm.addOrReplaceChild("right_arm_r1", CubeListBuilder.create()
                .texOffs(24, 34).addBox(-2.75F, -3.5F, -3F, 5F, 6F, 7F),
                PartPose.offsetAndRotation(-1.75F, -5.5F, -0.75F, 0F, 0F, 0.1745F));
        PartDefinition pd_right_arm_r2 = pd_RightArm.addOrReplaceChild("right_arm_r2", CubeListBuilder.create()
                .texOffs(96, 45).addBox(0.15F, -2F, -1.5F, 1F, 2F, 3F),
                PartPose.offsetAndRotation(-3F, 19.25F, -0.25F, 0F, 0F, -0.48F));
        PartDefinition pd_right_arm_r3 = pd_RightArm.addOrReplaceChild("right_arm_r3", CubeListBuilder.create()
                .texOffs(14, 65).addBox(0F, -2F, -1.5F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(-2.75F, 17.5F, -2.25F, -0.7854F, 0F, 0F));
        PartDefinition pd_LeftArm = root.addOrReplaceChild("LeftArm", CubeListBuilder.create()
                .texOffs(18, 47).addBox(1.3333F, 1.75F, -2F, 4F, 9F, 4F)
                .texOffs(50, 57).addBox(1.5833F, 2.25F, -1.5F, 4F, 8F, 3F)
                .texOffs(60, 0).addBox(1.0833F, 2.25F, -1.5F, 4F, 8F, 3F)
                .texOffs(28, 71).addBox(1.8333F, 2.25F, -0.75F, 3F, 8F, 3F)
                .texOffs(74, 0).addBox(1.8333F, 2.25F, -2.25F, 3F, 8F, 3F)
                .texOffs(54, 27).addBox(2.5833F, 18.75F, -1.5F, 2F, 3F, 3F)
                .texOffs(96, 66).addBox(3.5833F, 21.75F, -1.5F, 1F, 1F, 3F)
                .texOffs(64, 54).addBox(1.8333F, 10.75F, -1.5F, 3F, 8F, 3F)
                .texOffs(30, 82).addBox(2.0833F, 11.25F, -1F, 3F, 7F, 2F)
                .texOffs(84, 16).addBox(1.5833F, 11.25F, -1F, 3F, 7F, 2F)
                .texOffs(80, 89).addBox(2.3333F, 11.25F, -1.75F, 2F, 7F, 2F)
                .texOffs(0, 90).addBox(2.3333F, 11.25F, -0.25F, 2F, 7F, 2F),
                PartPose.offsetAndRotation(6.6667F, -14.25F, 0.25F, 0F, 0F, 0F));
        PartDefinition pd_left_arm_r1 = pd_LeftArm.addOrReplaceChild("left_arm_r1", CubeListBuilder.create()
                .texOffs(46, 64).addBox(-0.5F, 0.1213F, -0.4393F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(3.0833F, 20.5F, -1.25F, -0.7854F, 0F, 0F));
        PartDefinition pd_left_arm_r2 = pd_LeftArm.addOrReplaceChild("left_arm_r2", CubeListBuilder.create()
                .texOffs(96, 40).addBox(-0.2265F, -0.226F, -1.5F, 1F, 2F, 3F),
                PartPose.offsetAndRotation(3.8333F, 22.5F, 0F, 0F, 0F, 0.48F));
        PartDefinition pd_left_arm_r3 = pd_LeftArm.addOrReplaceChild("left_arm_r3", CubeListBuilder.create()
                .texOffs(0, 34).addBox(-2.25F, -3F, -3F, 5F, 6F, 7F),
                PartPose.offsetAndRotation(2.5833F, -0.75F, -0.5F, 0F, 0F, -0.1745F));
        PartDefinition pd_Head = root.addOrReplaceChild("Head", CubeListBuilder.create()
                .texOffs(60, 76).addBox(-1F, -4F, -2.25F, 3F, 4F, 4F, new CubeDeformation(0.25F)),
                PartPose.offsetAndRotation(-0.5F, -18F, 0.75F, 0F, 0F, 0F));
        PartDefinition pd_faceplate = pd_Head.addOrReplaceChild("faceplate", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.5F, -2.25F, -2.5F, 0F, 0F, 0F));
        PartDefinition pd_cube_r1 = pd_faceplate.addOrReplaceChild("cube_r1", CubeListBuilder.create()
                .texOffs(60, 74).addBox(-0.6246F, -0.2193F, -0.5F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(0F, 2.5F, 0F, -1.5708F, -0.48F, 1.5708F));
        PartDefinition pd_cube_r2 = pd_faceplate.addOrReplaceChild("cube_r2", CubeListBuilder.create()
                .texOffs(48, 90).addBox(-0.5868F, -1F, -0.5076F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(-0.75F, -0.75F, 0F, 0F, 0.1745F, -1.3963F));
        PartDefinition pd_cube_r3 = pd_faceplate.addOrReplaceChild("cube_r3", CubeListBuilder.create()
                .texOffs(98, 4).addBox(-0.5F, -1F, -0.25F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(-0.75F, -1.25F, 0F, 0F, 0F, -0.9599F));
        PartDefinition pd_cube_r4 = pd_faceplate.addOrReplaceChild("cube_r4", CubeListBuilder.create()
                .texOffs(94, 97).addBox(-0.5F, -1F, -0.25F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(0.75F, -1.25F, 0F, 0F, 0F, 0.9599F));
        PartDefinition pd_cube_r5 = pd_faceplate.addOrReplaceChild("cube_r5", CubeListBuilder.create()
                .texOffs(96, 74).addBox(-0.4132F, -1F, -0.5076F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(0.75F, -0.75F, 0F, 0F, -0.1745F, 1.3963F));
        PartDefinition pd_cube_r6 = pd_faceplate.addOrReplaceChild("cube_r6", CubeListBuilder.create()
                .texOffs(98, 13).addBox(-0.6299F, -0.4563F, 0F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(0.5F, 0.75F, -0.25F, 0F, 0F, -0.6981F));
        PartDefinition pd_cube_r7 = pd_faceplate.addOrReplaceChild("cube_r7", CubeListBuilder.create()
                .texOffs(98, 10).addBox(-0.3701F, -0.4563F, 0F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(-0.5F, 0.75F, -0.25F, 0F, 0F, 0.6981F));
        PartDefinition pd_cube_r8 = pd_faceplate.addOrReplaceChild("cube_r8", CubeListBuilder.create()
                .texOffs(96, 86).addBox(-0.5F, -1F, -1F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(-0.75F, 1.25F, 0.5F, -0.1745F, 0F, -1.3526F));
        PartDefinition pd_cube_r9 = pd_faceplate.addOrReplaceChild("cube_r9", CubeListBuilder.create()
                .texOffs(96, 89).addBox(-0.5541F, -0.803F, -0.7114F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(1F, 1.25F, 0.25F, -0.1745F, 0F, 1.3526F));
        PartDefinition pd_cube_r10 = pd_faceplate.addOrReplaceChild("cube_r10", CubeListBuilder.create()
                .texOffs(42, 97).addBox(-0.4663F, -1F, -0.2071F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(-1.75F, -1F, 1F, -1.5708F, 0F, -1.5272F));
        PartDefinition pd_cube_r11 = pd_faceplate.addOrReplaceChild("cube_r11", CubeListBuilder.create()
                .texOffs(96, 82).addBox(-1F, -1.5F, -0.25F, 2F, 3F, 1F),
                PartPose.offsetAndRotation(-1.75F, 0.5F, 1.75F, -1.5708F, 0F, -1.5708F));
        PartDefinition pd_cube_r12 = pd_faceplate.addOrReplaceChild("cube_r12", CubeListBuilder.create()
                .texOffs(46, 60).addBox(-0.5F, -1.5F, -0.25F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(-1.75F, 1.75F, 2F, -1.5708F, 0F, -1.5708F));
        PartDefinition pd_cube_r13 = pd_faceplate.addOrReplaceChild("cube_r13", CubeListBuilder.create()
                .texOffs(38, 97).addBox(-0.2512F, -1F, -0.9455F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(1F, -1.25F, 1F, -1.5708F, 0F, 1.5272F));
        PartDefinition pd_cube_r14 = pd_faceplate.addOrReplaceChild("cube_r14", CubeListBuilder.create()
                .texOffs(40, 71).addBox(-1F, -1.5F, -0.25F, 2F, 3F, 1F),
                PartPose.offsetAndRotation(1.75F, 0.5F, 1.75F, -1.5708F, 0F, 1.5708F));
        PartDefinition pd_cube_r15 = pd_faceplate.addOrReplaceChild("cube_r15", CubeListBuilder.create()
                .texOffs(14, 61).addBox(-0.5F, -1.5F, -0.25F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(1.75F, 1.75F, 2F, -1.5708F, 0F, 1.5708F));
        PartDefinition pd_cube_r16 = pd_faceplate.addOrReplaceChild("cube_r16", CubeListBuilder.create()
                .texOffs(20, 80).addBox(-0.5F, -0.3843F, -0.5941F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(-1.5F, 1F, 0.5F, -1.2217F, 0F, -1.5708F));
        PartDefinition pd_cube_r17 = pd_faceplate.addOrReplaceChild("cube_r17", CubeListBuilder.create()
                .texOffs(16, 80).addBox(-0.5F, -0.3843F, -0.5941F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(1.5F, 1F, 0.5F, -1.2217F, 0F, 1.5708F));
        PartDefinition pd_cube_r18 = pd_faceplate.addOrReplaceChild("cube_r18", CubeListBuilder.create()
                .texOffs(48, 87).addBox(-0.2687F, -0.9145F, -0.9592F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(1F, 2F, 0.5F, 0F, 0.1745F, 1.2217F));
        PartDefinition pd_cube_r19 = pd_faceplate.addOrReplaceChild("cube_r19", CubeListBuilder.create()
                .texOffs(60, 71).addBox(-0.7313F, -0.9145F, -0.9592F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(-1F, 2F, 0.5F, 0F, -0.1745F, -1.2217F));
        PartDefinition pd_cube_r20 = pd_faceplate.addOrReplaceChild("cube_r20", CubeListBuilder.create()
                .texOffs(60, 68).addBox(-0.3706F, -1F, -0.517F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(-1.75F, 0F, 2.5F, 0F, -0.2618F, 0F));
        PartDefinition pd_cube_r21 = pd_faceplate.addOrReplaceChild("cube_r21", CubeListBuilder.create()
                .texOffs(14, 68).addBox(-0.6941F, -1F, -0.2756F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(1.75F, 0F, 2.25F, 0F, 0.2618F, 0F));
        PartDefinition pd_cube_r22 = pd_faceplate.addOrReplaceChild("cube_r22", CubeListBuilder.create()
                .texOffs(40, 75).addBox(-0.2691F, -0.5565F, -0.5F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(0F, 0F, 0F, -1.5708F, 0.48F, 1.5708F));
        PartDefinition pd_hair = pd_Head.addOrReplaceChild("hair", CubeListBuilder.create()
                .texOffs(82, 11).addBox(-2F, -1.25F, -1.25F, 4F, 1F, 4F),
                PartPose.offsetAndRotation(0.5F, -3.75F, -0.75F, 0F, 0F, 0F));
        PartDefinition pd_cube_r23 = pd_hair.addOrReplaceChild("cube_r23", CubeListBuilder.create()
                .texOffs(86, 4).addBox(-2F, -0.7076F, -1.0555F, 4F, 1F, 2F),
                PartPose.offsetAndRotation(0F, 2.75F, 2.5F, -1.5272F, 0F, 0F));
        PartDefinition pd_cube_r24 = pd_hair.addOrReplaceChild("cube_r24", CubeListBuilder.create()
                .texOffs(0, 86).addBox(-2F, -0.9575F, -1.4068F, 4F, 1F, 3F),
                PartPose.offsetAndRotation(0F, 0.5F, 2F, -1.3963F, 0F, 0F));
        PartDefinition pd_cube_r25 = pd_hair.addOrReplaceChild("cube_r25", CubeListBuilder.create()
                .texOffs(0, 80).addBox(-2F, -1.9426F, -1.7981F, 4F, 2F, 4F),
                PartPose.offsetAndRotation(0F, 0.25F, -0.5F, -0.1745F, 0F, 0F));
        PartDefinition pd_cube_r26 = pd_hair.addOrReplaceChild("cube_r26", CubeListBuilder.create()
                .texOffs(86, 0).addBox(-2F, -1.1396F, -1.7713F, 4F, 1F, 3F),
                PartPose.offsetAndRotation(0F, 0.75F, 1.25F, -0.9599F, 0F, 0F));
        PartDefinition pd_LeftLeg = root.addOrReplaceChild("LeftLeg", CubeListBuilder.create()
                .texOffs(42, 0).addBox(-6F, -11.25F, -1.75F, 5F, 10F, 4F)
                .texOffs(16, 82).addBox(-5F, 8.75F, -2F, 3F, 2F, 4F)
                .texOffs(86, 7).addBox(-5F, 9.75F, -4F, 3F, 1F, 2F)
                .texOffs(94, 25).addBox(-4.5F, 0.75F, -1.5F, 2F, 8F, 1F)
                .texOffs(60, 93).addBox(-4.5F, -0.75F, 1F, 2F, 9F, 1F)
                .texOffs(50, 44).addBox(-5F, -1.25F, -1.25F, 3F, 10F, 3F),
                PartPose.offsetAndRotation(0F, 13F, 0F, 0F, 0F, 0F));
        PartDefinition pd_cube_r33 = pd_LeftLeg.addOrReplaceChild("cube_r33", CubeListBuilder.create()
                .texOffs(66, 93).addBox(-2F, -1F, -1F, 2F, 9F, 1F),
                PartPose.offsetAndRotation(-2.75F, 0.25F, 1.25F, 0F, -1.5708F, 0F));
        PartDefinition pd_cube_r34 = pd_LeftLeg.addOrReplaceChild("cube_r34", CubeListBuilder.create()
                .texOffs(54, 93).addBox(-2F, -1F, -1F, 2F, 9F, 1F),
                PartPose.offsetAndRotation(-5.25F, 0.25F, 1.25F, 0F, -1.5708F, 0F));
        PartDefinition pd_cube_r35 = pd_LeftLeg.addOrReplaceChild("cube_r35", CubeListBuilder.create()
                .texOffs(66, 42).addBox(-1.5F, -0.5F, -0.5F, 3F, 1F, 1F),
                PartPose.offsetAndRotation(-3.5F, 10F, 2F, -0.7854F, 0F, 0F));
        PartDefinition pd_cube_r36 = pd_LeftLeg.addOrReplaceChild("cube_r36", CubeListBuilder.create()
                .texOffs(96, 7).addBox(-2F, -0.7872F, -1.0967F, 3F, 1F, 2F),
                PartPose.offsetAndRotation(-3F, 9.9F, -2.4F, 0.5236F, 0F, 0F));
        PartDefinition pd_cube_r37 = pd_LeftLeg.addOrReplaceChild("cube_r37", CubeListBuilder.create()
                .texOffs(90, 77).addBox(-2F, -2.5F, -1F, 4F, 4F, 1F),
                PartPose.offsetAndRotation(-3.5F, -1F, -0.75F, 0.2182F, 0F, 0F));
        PartDefinition pd_RightLeg = root.addOrReplaceChild("RightLeg", CubeListBuilder.create()
                .texOffs(0, 47).addBox(1F, -11.25F, -1.75F, 5F, 10F, 4F)
                .texOffs(72, 89).addBox(2F, -11F, -2F, 3F, 8F, 1F)
                .texOffs(88, 34).addBox(2.25F, -11F, 1.5F, 3F, 9F, 1F)
                .texOffs(74, 83).addBox(2F, 8.75F, -2F, 3F, 2F, 4F)
                .texOffs(90, 63).addBox(2F, 9.75F, -4F, 3F, 1F, 2F)
                .texOffs(56, 14).addBox(2F, -1.25F, -1.25F, 3F, 10F, 3F)
                .texOffs(48, 93).addBox(2.5F, -0.75F, 1F, 2F, 9F, 1F)
                .texOffs(94, 16).addBox(2.5F, 0.75F, -1.5F, 2F, 8F, 1F),
                PartPose.offsetAndRotation(0F, 13F, 0F, 0F, 0F, 0F));
        PartDefinition pd_cube_r38 = pd_RightLeg.addOrReplaceChild("cube_r38", CubeListBuilder.create()
                .texOffs(88, 92).addBox(-2F, -1F, -1F, 2F, 9F, 1F),
                PartPose.offsetAndRotation(4.25F, 0.25F, 1.25F, 0F, -1.5708F, 0F));
        PartDefinition pd_cube_r39 = pd_RightLeg.addOrReplaceChild("cube_r39", CubeListBuilder.create()
                .texOffs(8, 90).addBox(-2F, -1F, -1F, 2F, 9F, 1F),
                PartPose.offsetAndRotation(1.75F, 0.25F, 1.25F, 0F, -1.5708F, 0F));
        PartDefinition pd_cube_r40 = pd_RightLeg.addOrReplaceChild("cube_r40", CubeListBuilder.create()
                .texOffs(60, 11).addBox(-1.5F, -0.5F, -0.5F, 3F, 1F, 1F),
                PartPose.offsetAndRotation(3.5F, 10F, 2F, -0.7854F, 0F, 0F));
        PartDefinition pd_cube_r41 = pd_RightLeg.addOrReplaceChild("cube_r41", CubeListBuilder.create()
                .texOffs(96, 50).addBox(-2F, -0.7872F, -1.0967F, 3F, 1F, 2F),
                PartPose.offsetAndRotation(4F, 9.9F, -2.4F, 0.5236F, 0F, 0F));
        PartDefinition pd_cube_r42 = pd_RightLeg.addOrReplaceChild("cube_r42", CubeListBuilder.create()
                .texOffs(88, 44).addBox(-3F, 0F, -1F, 3F, 9F, 1F),
                PartPose.offsetAndRotation(5.25F, -11F, 2F, 0F, -1.5708F, 0F));
        PartDefinition pd_cube_r43 = pd_RightLeg.addOrReplaceChild("cube_r43", CubeListBuilder.create()
                .texOffs(88, 67).addBox(-3F, 0F, -1F, 3F, 9F, 1F),
                PartPose.offsetAndRotation(0.75F, -11F, 2F, 0F, -1.5708F, 0F));
        PartDefinition pd_cube_r44 = pd_RightLeg.addOrReplaceChild("cube_r44", CubeListBuilder.create()
                .texOffs(94, 92).addBox(-2F, -2.5F, -1F, 4F, 4F, 1F),
                PartPose.offsetAndRotation(3.5F, -1F, -0.75F, 0.2182F, 0F, 0F));
        PartDefinition pd_Body = root.addOrReplaceChild("Body", CubeListBuilder.create()
                .texOffs(0, 14).addBox(-6.5F, -19F, -2.5F, 12F, 7F, 5F)
                .texOffs(34, 14).addBox(-4F, -18.75F, -3F, 7F, 6F, 4F)
                .texOffs(76, 58).addBox(1.75F, -18.75F, -2.75F, 3F, 5F, 4F)
                .texOffs(66, 27).addBox(-6F, -18.75F, -2.75F, 3F, 5F, 4F),
                PartPose.offsetAndRotation(0.5F, 10.75F, 0.25F, 0F, 0F, 0F));
        PartDefinition pd_body_9_r1 = pd_Body.addOrReplaceChild("body_9_r1", CubeListBuilder.create()
                .texOffs(14, 71).addBox(-1.5F, -2.5F, -0.25F, 3F, 5F, 4F),
                PartPose.offsetAndRotation(5.5F, -17.5F, 0F, 0F, -1.5708F, 0.4363F));
        PartDefinition pd_body_8_r1 = pd_Body.addOrReplaceChild("body_8_r1", CubeListBuilder.create()
                .texOffs(0, 71).addBox(-1.5F, -2.5F, -0.25F, 3F, 5F, 4F),
                PartPose.offsetAndRotation(-6.5F, -17.5F, 0F, 0F, 1.5708F, -0.4363F));
        PartDefinition pd_body_7_r1 = pd_Body.addOrReplaceChild("body_7_r1", CubeListBuilder.create()
                .texOffs(46, 68).addBox(-1.5F, -2.5F, -0.25F, 3F, 5F, 4F),
                PartPose.offsetAndRotation(-6.5F, -15.75F, 0F, 0F, 1.5708F, 0F));
        PartDefinition pd_body_6_r1 = pd_Body.addOrReplaceChild("body_6_r1", CubeListBuilder.create()
                .texOffs(68, 11).addBox(-1.5F, -2.5F, -0.25F, 3F, 5F, 4F),
                PartPose.offsetAndRotation(5.5F, -15.75F, 0F, 0F, -1.5708F, 0F));
        PartDefinition pd_waist = pd_Body.addOrReplaceChild("waist", CubeListBuilder.create()
                .texOffs(80, 26).addBox(-1.5F, 1F, -3F, 2F, 3F, 5F)
                .texOffs(0, 26).addBox(-7F, -2F, -3F, 13F, 3F, 5F),
                PartPose.offsetAndRotation(0F, -10F, 0.5F, 0F, 0F, 0F));
        PartDefinition pd_upper_body = pd_Body.addOrReplaceChild("upper_body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-7.5F, -26F, -2F, 15F, 8F, 6F)
                .texOffs(36, 24).addBox(0.75F, -25F, 0.25F, 5F, 6F, 4F)
                .texOffs(48, 34).addBox(-5.75F, -25F, 0.25F, 5F, 6F, 4F),
                PartPose.offsetAndRotation(-0.5F, -0.75F, -1F, 0F, 0F, 0F));
        PartDefinition pd_body_4_r1 = pd_upper_body.addOrReplaceChild("body_4_r1", CubeListBuilder.create()
                .texOffs(74, 77).addBox(-5F, -2.5F, -0.25F, 7F, 5F, 1F),
                PartPose.offsetAndRotation(5.25F, -22.5F, -2F, 0F, 0F, -0.0873F));
        PartDefinition pd_body_3_r1 = pd_upper_body.addOrReplaceChild("body_3_r1", CubeListBuilder.create()
                .texOffs(68, 20).addBox(-2F, -2.5F, -0.25F, 7F, 5F, 1F),
                PartPose.offsetAndRotation(-5.25F, -22.5F, -2F, 0F, 0F, 0.0873F));
        PartDefinition pd_neck = pd_upper_body.addOrReplaceChild("neck", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0F, -25.25F, -1F, 0F, 0F, 0F));
        PartDefinition pd_cube_r27 = pd_neck.addOrReplaceChild("cube_r27", CubeListBuilder.create()
                .texOffs(62, 44).addBox(-1F, -3F, -4F, 2F, 5F, 5F),
                PartPose.offsetAndRotation(5.75F, -0.75F, 3.75F, 0F, 0F, -1.5272F));
        PartDefinition pd_cube_r28 = pd_neck.addOrReplaceChild("cube_r28", CubeListBuilder.create()
                .texOffs(0, 61).addBox(-1F, -3F, -4F, 2F, 5F, 5F),
                PartPose.offsetAndRotation(-5.75F, -0.75F, 3.75F, 0F, 0F, 1.5272F));
        PartDefinition pd_cube_r29 = pd_neck.addOrReplaceChild("cube_r29", CubeListBuilder.create()
                .texOffs(40, 77).addBox(-1F, -4F, -3F, 2F, 6F, 4F),
                PartPose.offsetAndRotation(-4F, -0.25F, 3.25F, 0F, 0F, 1.309F));
        PartDefinition pd_cube_r30 = pd_neck.addOrReplaceChild("cube_r30", CubeListBuilder.create()
                .texOffs(76, 67).addBox(-1F, -4F, -3F, 2F, 6F, 4F),
                PartPose.offsetAndRotation(4F, -0.25F, 3.25F, 0F, 0F, -1.309F));
        PartDefinition pd_cube_r31 = pd_neck.addOrReplaceChild("cube_r31", CubeListBuilder.create()
                .texOffs(96, 34).addBox(-1F, -4F, -1F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(0F, 0.5F, 4F, 0.2618F, 0F, 0F));
        PartDefinition pd_cube_r32 = pd_neck.addOrReplaceChild("cube_r32", CubeListBuilder.create()
                .texOffs(52, 77).addBox(-1F, -4F, -1F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(0F, 0F, 0F, -0.48F, 0F, 0F));
        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public void setupAnim(ArmouredTitanEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        // same animation as the original model (including its quirks with the arm sub-parts)
        this.RightArm.xRot = Mth.cos(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
        this.Head.yRot = netHeadYaw / 57.295776F;
        this.Head.xRot = headPitch / 57.295776F;
        this.LeftArm.xRot = Mth.cos(limbSwing * 0.6662F) * limbSwingAmount;
        this.RightLeg.xRot = Mth.cos(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
        this.left_arm_r2.xRot = Mth.cos(limbSwing * 0.6662F) * limbSwingAmount;
        this.left_arm_r1.xRot = Mth.cos(limbSwing * 0.6662F) * limbSwingAmount;
        this.left_arm_r3.xRot = Mth.cos(limbSwing * 0.6662F) * limbSwingAmount;
        this.LeftLeg.xRot = Mth.cos(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
        this.right_arm_r2.xRot = Mth.cos(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
        this.right_arm_r3.yRot = Mth.cos(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
        this.right_arm_r1.xRot = Mth.cos(limbSwing * 0.6662F + 3.1415927F) * limbSwingAmount;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.root.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
