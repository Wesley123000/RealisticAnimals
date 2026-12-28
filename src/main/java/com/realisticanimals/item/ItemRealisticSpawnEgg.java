package com.realisticanimals.item;

import com.realisticanimals.RealisticAnimalsMod;
import com.realisticanimals.entity.EntityRealisticCow;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Facing;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

import java.util.List;

public class ItemRealisticSpawnEgg extends Item {

    public ItemRealisticSpawnEgg() {
        this.setUnlocalizedName("realistic_cow_spawn_egg");
        this.setCreativeTab(CreativeTabs.tabMisc);
        this.setTextureName(RealisticAnimalsMod.MODID + ":realistic_cow_spawn_egg");
    }

    @Override
    public boolean onItemUse(
            ItemStack stack,
            EntityPlayer player,
            World world,
            int x, int y, int z,
            int side,
            float hitX, float hitY, float hitZ
    ) {
        if (world.isRemote) {
            return true;
        } else {
            x += Facing.offsetsXForSide[side];
            y += Facing.offsetsYForSide[side];
            z += Facing.offsetsZForSide[side];
            double spawnY = y + 0.5D;

            Entity entity = spawnCreature(world, x + 0.5D, spawnY, z + 0.5D);

            if (entity != null) {
                if (entity instanceof EntityLiving && stack.hasDisplayName()) {
                    ((EntityLiving) entity).setCustomNameTag(stack.getDisplayName());
                }
                if (!player.capabilities.isCreativeMode) {
                    --stack.stackSize;
                }
            }
            return true;
        }
    }

    public static Entity spawnCreature(World world, double x, double y, double z) {
        EntityRealisticCow cow = new EntityRealisticCow(world);
        cow.setLocationAndAngles(
                x, y, z,
                MathHelper.wrapAngleTo180_float(world.rand.nextFloat() * 360.0F),
                0.0F
        );
        cow.rotationYawHead = cow.rotationYaw;
        cow.renderYawOffset = cow.rotationYaw;
        cow.onSpawnWithEgg(null);
        world.spawnEntityInWorld(cow);
        cow.playLivingSound();
        return cow;
    }

    @Override
    @SideOnly(Side.CLIENT)
    @SuppressWarnings({"unchecked", "rawtypes"})
    public void getSubItems(Item item, CreativeTabs tab, List list) {
        list.add(new ItemStack(item, 1, 0));
    }

    @Override
    public String getItemStackDisplayName(ItemStack stack) {
        return "Spawn Realistic Cow";
    }
}
