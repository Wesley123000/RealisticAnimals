package com.realisticanimals;

import com.realisticanimals.entity.EntityRealisticCow;
import com.realisticanimals.item.ItemRealisticSpawnEgg;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.Mod.EventHandler;
import cpw.mods.fml.common.Mod.Instance;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.registry.EntityRegistry;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.item.Item;
import net.minecraft.world.biome.BiomeGenBase;

@Mod(
        modid = RealisticAnimalsMod.MODID,
        name = RealisticAnimalsMod.NAME,
        version = RealisticAnimalsMod.VERSION
)
public class RealisticAnimalsMod {

    public static final String MODID = "realisticanimals";
    public static final String NAME = "Realistic Animals";
    public static final String VERSION = "1.0.0";

    private static final int ENTITY_REALISTIC_COW_ID = 0;

    @Instance(MODID)
    public static RealisticAnimalsMod instance;

    @SidedProxy(
            clientSide = "com.realisticanimals.ClientProxy",
            serverSide = "com.realisticanimals.CommonProxy"
    )
    public static CommonProxy proxy;

    public static Item realisticCowSpawnEgg;

    @EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        EntityRegistry.registerModEntity(
                EntityRealisticCow.class,
                "RealisticCow",
                ENTITY_REALISTIC_COW_ID,
                instance,
                80,
                3,
                true
        );

        realisticCowSpawnEgg = new ItemRealisticSpawnEgg();
        GameRegistry.registerItem(realisticCowSpawnEgg, "realistic_cow_spawn_egg");

        EntityRegistry.addSpawn(
                EntityRealisticCow.class,
                4, 1, 3,
                EnumCreatureType.creature,
                BiomeGenBase.plains
        );
        EntityRegistry.addSpawn(
                EntityRealisticCow.class,
                3, 1, 2,
                EnumCreatureType.creature,
                BiomeGenBase.forest
        );
    }

    @EventHandler
    public void init(FMLInitializationEvent event) {
        proxy.registerRenderers();
    }
}
