package com.realisticanimals.entity;

import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAttackOnCollide;
import net.minecraft.entity.ai.EntityAIFollowParent;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMate;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAITempt;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class EntityRealisticCow extends EntityAnimal {

    public EntityRealisticCow(World world) {
        super(world);
        this.setSize(1.25F, 1.55F);
        this.getNavigator().setAvoidsWater(true);
        this.tasks.addTask(0, new EntityAISwimming(this));
        this.tasks.addTask(1, new EntityAIPanic(this, 1.6D));
        this.tasks.addTask(2, new EntityAIMate(this, 1.0D));
        this.tasks.addTask(3, new EntityAITempt(this, 1.1D, Items.wheat, false));
        this.tasks.addTask(4, new EntityAIFollowParent(this, 1.1D));
        this.tasks.addTask(5, new EntityAIWander(this, 1.0D));
        this.tasks.addTask(6, new EntityAIWatchClosest(this, EntityPlayer.class, 6.0F));
        this.tasks.addTask(7, new EntityAILookIdle(this));
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
    }

    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(20.0D);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.25D);
    }

    @Override
    protected String getLivingSound() {
        return "mob.cow.say";
    }

    @Override
    protected String getHurtSound() {
        return "mob.cow.hurt";
    }

    @Override
    protected String getDeathSound() {
        return "mob.cow.hurt";
    }

    @Override
    protected void playStepSound(int x, int y, int z, net.minecraft.block.Block block) {
        this.playSound("mob.cow.step", 0.15F, 1.0F);
    }

    @Override
    protected Item getDropItem() {
        return Items.leather;
    }

    @Override
    protected void dropFewItems(boolean recentlyHit, int looting) {
        int leather = this.rand.nextInt(3) + this.rand.nextInt(1 + looting);
        for (int i = 0; i < leather; ++i) {
            this.dropItem(Items.leather, 1);
        }
        int beef = 1 + this.rand.nextInt(3) + this.rand.nextInt(1 + looting);
        for (int i = 0; i < beef; ++i) {
            if (this.isBurning()) {
                this.dropItem(Items.cooked_beef, 1);
            } else {
                this.dropItem(Items.beef, 1);
            }
        }
    }

    @Override
    public EntityAgeable createChild(EntityAgeable parent) {
        return new EntityRealisticCow(this.worldObj);
    }

    @Override
    public boolean interact(EntityPlayer player) {
        ItemStack held = player.inventory.getCurrentItem();
        if (held != null && held.getItem() == Items.bucket && !player.capabilities.isCreativeMode) {
            if (--held.stackSize <= 0) {
                player.inventory.setInventorySlotContents(
                        player.inventory.currentItem,
                        new ItemStack(Items.milk_bucket)
                );
            } else if (!player.inventory.addItemStackToInventory(new ItemStack(Items.milk_bucket))) {
                player.dropPlayerItemWithRandomChoice(new ItemStack(Items.milk_bucket), false);
            }
            return true;
        }
        return super.interact(player);
    }

    @Override
    public boolean isBreedingItem(ItemStack stack) {
        return stack != null && stack.getItem() == Items.wheat;
    }
}
