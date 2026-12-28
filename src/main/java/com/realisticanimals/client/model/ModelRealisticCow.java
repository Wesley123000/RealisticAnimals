package com.realisticanimals.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelRealisticCow extends ModelBase {

    public ModelRenderer body;
    public ModelRenderer neck;
    public ModelRenderer head;
    public ModelRenderer muzzle;
    public ModelRenderer earLeft;
    public ModelRenderer earRight;
    public ModelRenderer hornLeft;
    public ModelRenderer hornRight;
    public ModelRenderer udder;
    public ModelRenderer teat;
    public ModelRenderer tailUpper;
    public ModelRenderer tailLower;
    public ModelRenderer tailTuft;
    public ModelRenderer legFrontLeftUpper;
    public ModelRenderer legFrontRightUpper;
    public ModelRenderer legBackLeftUpper;
    public ModelRenderer legBackRightUpper;
    public ModelRenderer legFrontLeftLower;
    public ModelRenderer legFrontRightLower;
    public ModelRenderer legBackLeftLower;
    public ModelRenderer legBackRightLower;
    public ModelRenderer hoofFrontLeft;
    public ModelRenderer hoofFrontRight;
    public ModelRenderer hoofBackLeft;
    public ModelRenderer hoofBackRight;

    public ModelRealisticCow() {
        this.textureWidth = 256;
        this.textureHeight = 256;

        body = new ModelRenderer(this, 0, 0);
        body.addBox(-5.5F, -5.0F, -10.5F, 11, 10, 21);
        body.setRotationPoint(0.0F, 12.0F, 2.0F);

        neck = new ModelRenderer(this, 72, 0);
        neck.addBox(-3.5F, -4.0F, -3.0F, 7, 7, 6);
        neck.setRotationPoint(0.0F, -2.0F, -11.0F);
        neck.rotateAngleX = 0.35F;
        body.addChild(neck);

        head = new ModelRenderer(this, 106, 0);
        head.addBox(-3.0F, -3.0F, -5.0F, 6, 6, 5);
        head.setRotationPoint(0.0F, -2.0F, -4.0F);
        head.rotateAngleX = -0.20F;
        neck.addChild(head);

        muzzle = new ModelRenderer(this, 136, 0);
        muzzle.addBox(-2.5F, 0.5F, -3.0F, 5, 3, 3);
        muzzle.setRotationPoint(0.0F, 0.0F, -5.0F);
        head.addChild(muzzle);

        earLeft = new ModelRenderer(this, 160, 0);
        earLeft.addBox(0.0F, -1.0F, -0.5F, 3, 2, 1);
        earLeft.setRotationPoint(3.0F, -1.5F, -1.0F);
        earLeft.rotateAngleZ = 0.45F;
        head.addChild(earLeft);

        earRight = new ModelRenderer(this, 174, 0);
        earRight.addBox(-3.0F, -1.0F, -0.5F, 3, 2, 1);
        earRight.setRotationPoint(-3.0F, -1.5F, -1.0F);
        earRight.rotateAngleZ = -0.45F;
        head.addChild(earRight);

        hornLeft = new ModelRenderer(this, 190, 0);
        hornLeft.addBox(-0.5F, -1.0F, -0.5F, 1, 1, 1);
        hornLeft.setRotationPoint(2.0F, -3.0F, -1.0F);
        head.addChild(hornLeft);

        hornRight = new ModelRenderer(this, 200, 0);
        hornRight.addBox(-0.5F, -1.0F, -0.5F, 1, 1, 1);
        hornRight.setRotationPoint(-2.0F, -3.0F, -1.0F);
        head.addChild(hornRight);

        udder = new ModelRenderer(this, 72, 20);
        udder.addBox(-2.0F, 0.0F, -2.0F, 4, 3, 4);
        udder.setRotationPoint(0.0F, 5.0F, 7.0F);
        body.addChild(udder);

        teat = new ModelRenderer(this, 94, 20);
        teat.addBox(-0.5F, 0.0F, -0.5F, 1, 1, 1);
        teat.setRotationPoint(0.0F, 3.0F, 0.0F);
        udder.addChild(teat);

        tailUpper = new ModelRenderer(this, 106, 20);
        tailUpper.addBox(-0.5F, 0.0F, -0.5F, 1, 7, 1);
        tailUpper.setRotationPoint(0.0F, -4.0F, 10.5F);
        tailUpper.rotateAngleX = -0.15F;
        body.addChild(tailUpper);

        tailLower = new ModelRenderer(this, 116, 20);
        tailLower.addBox(-0.5F, 0.0F, -0.5F, 1, 6, 1);
        tailLower.setRotationPoint(0.0F, 7.0F, 0.0F);
        tailUpper.addChild(tailLower);

        tailTuft = new ModelRenderer(this, 126, 20);
        tailTuft.addBox(-1.0F, 0.0F, -1.0F, 2, 3, 2);
        tailTuft.setRotationPoint(0.0F, 6.0F, 0.0F);
        tailLower.addChild(tailTuft);

        legFrontLeftUpper = new ModelRenderer(this, 0, 40);
        legFrontLeftUpper.addBox(-1.5F, 0.0F, -1.5F, 3, 5, 3);
        legFrontLeftUpper.setRotationPoint(3.5F, 4.0F, -7.0F);
        body.addChild(legFrontLeftUpper);

        legFrontRightUpper = new ModelRenderer(this, 18, 40);
        legFrontRightUpper.addBox(-1.5F, 0.0F, -1.5F, 3, 5, 3);
        legFrontRightUpper.setRotationPoint(-3.5F, 4.0F, -7.0F);
        body.addChild(legFrontRightUpper);

        legBackLeftUpper = new ModelRenderer(this, 36, 40);
        legBackLeftUpper.addBox(-1.5F, 0.0F, -2.0F, 3, 5, 4);
        legBackLeftUpper.setRotationPoint(3.5F, 4.0F, 7.5F);
        body.addChild(legBackLeftUpper);

        legBackRightUpper = new ModelRenderer(this, 56, 40);
        legBackRightUpper.addBox(-1.5F, 0.0F, -2.0F, 3, 5, 4);
        legBackRightUpper.setRotationPoint(-3.5F, 4.0F, 7.5F);
        body.addChild(legBackRightUpper);

        legFrontLeftLower = new ModelRenderer(this, 0, 56);
        legFrontLeftLower.addBox(-1.0F, 0.0F, -1.0F, 2, 5, 2);
        legFrontLeftLower.setRotationPoint(0.0F, 5.0F, 0.0F);
        legFrontLeftUpper.addChild(legFrontLeftLower);

        legFrontRightLower = new ModelRenderer(this, 14, 56);
        legFrontRightLower.addBox(-1.0F, 0.0F, -1.0F, 2, 5, 2);
        legFrontRightLower.setRotationPoint(0.0F, 5.0F, 0.0F);
        legFrontRightUpper.addChild(legFrontRightLower);

        legBackLeftLower = new ModelRenderer(this, 28, 56);
        legBackLeftLower.addBox(-1.0F, 0.0F, -1.0F, 2, 5, 2);
        legBackLeftLower.setRotationPoint(0.0F, 5.0F, 0.0F);
        legBackLeftUpper.addChild(legBackLeftLower);

        legBackRightLower = new ModelRenderer(this, 42, 56);
        legBackRightLower.addBox(-1.0F, 0.0F, -1.0F, 2, 5, 2);
        legBackRightLower.setRotationPoint(0.0F, 5.0F, 0.0F);
        legBackRightUpper.addChild(legBackRightLower);

        hoofFrontLeft = new ModelRenderer(this, 0, 70);
        hoofFrontLeft.addBox(-1.0F, 0.0F, -1.5F, 2, 2, 3);
        hoofFrontLeft.setRotationPoint(0.0F, 5.0F, 0.0F);
        legFrontLeftLower.addChild(hoofFrontLeft);

        hoofFrontRight = new ModelRenderer(this, 16, 70);
        hoofFrontRight.addBox(-1.0F, 0.0F, -1.5F, 2, 2, 3);
        hoofFrontRight.setRotationPoint(0.0F, 5.0F, 0.0F);
        legFrontRightLower.addChild(hoofFrontRight);

        hoofBackLeft = new ModelRenderer(this, 32, 70);
        hoofBackLeft.addBox(-1.0F, 0.0F, -1.5F, 2, 2, 3);
        hoofBackLeft.setRotationPoint(0.0F, 5.0F, 0.0F);
        legBackLeftLower.addChild(hoofBackLeft);

        hoofBackRight = new ModelRenderer(this, 48, 70);
        hoofBackRight.addBox(-1.0F, 0.0F, -1.5F, 2, 2, 3);
        hoofBackRight.setRotationPoint(0.0F, 5.0F, 0.0F);
        legBackRightLower.addChild(hoofBackRight);
    }

    @Override
    public void render(Entity entity, float limbSwing, float limbSwingAmount,
                       float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        this.setRotationAngles(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entity);
        body.render(scale);
    }

    @Override
    public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks,
                                  float netHeadYaw, float headPitch, float scale, Entity entity) {
        float swing = MathHelper.cos(limbSwing * 0.6662F) * 1.2F * limbSwingAmount;
        float swingOpposite = MathHelper.cos(limbSwing * 0.6662F + (float) Math.PI) * 1.2F * limbSwingAmount;

        legFrontLeftUpper.rotateAngleX = swing;
        legBackRightUpper.rotateAngleX = swing;
        legFrontRightUpper.rotateAngleX = swingOpposite;
        legBackLeftUpper.rotateAngleX = swingOpposite;

        legFrontLeftLower.rotateAngleX = Math.max(0.0F, -swing) * 0.7F;
        legBackRightLower.rotateAngleX = Math.max(0.0F, -swing) * 0.7F;
        legFrontRightLower.rotateAngleX = Math.max(0.0F, -swingOpposite) * 0.7F;
        legBackLeftLower.rotateAngleX = Math.max(0.0F, -swingOpposite) * 0.7F;

        head.rotateAngleY = netHeadYaw * (float) Math.PI / 180.0F;
        head.rotateAngleX = -0.20F + headPitch * (float) Math.PI / 180.0F;

        earLeft.rotateAngleZ = 0.45F + MathHelper.sin(ageInTicks * 0.08F) * 0.05F;
        earRight.rotateAngleZ = -0.45F - MathHelper.sin(ageInTicks * 0.08F + 1.0F) * 0.05F;

        tailUpper.rotateAngleZ = MathHelper.sin(ageInTicks * 0.15F) * 0.35F;
        tailLower.rotateAngleZ = MathHelper.sin(ageInTicks * 0.15F - 0.6F) * 0.30F;
        tailTuft.rotateAngleZ = MathHelper.sin(ageInTicks * 0.15F - 1.1F) * 0.25F;
    }
}
