package net.woenelly.jinglingding.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.woenelly.jinglingding.JinglingDingMod;
import net.woenelly.jinglingding.item.custom.SnowBlowerItem;

public class ModFoodProperties {
    public static final FoodProperties SWEET_BREAD = new FoodProperties.Builder().nutrition(6).saturationModifier(0.50f).build();
    public static final FoodProperties HONEY_HAM = new FoodProperties.Builder().nutrition(6).saturationModifier(0.50f).build();
}
