package net.ueccheeemob.item;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.entity.AngledModelEntity;
import net.minecraft.item.Item;
import net.minecraft.item.SpawnEggItem;
import net.ueccheeemob.entity.ModEntities;

import static software.bernie.example.registry.ItemRegistry.registerItem;

public class ModItems {
    public static final Item TIGER_SPAWN_EGG = registerItem("tiger_spawn_egg",
            new SpawnEggItem(ModEntities.TIGER, 0xD57E36, 0x1D0D00,
                    new FabricItemSettings()));
}
