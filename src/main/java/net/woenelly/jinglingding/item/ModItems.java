package net.woenelly.jinglingding.item;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.woenelly.jinglingding.JinglingDingMod;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(JinglingDingMod.MODID);

    public static final DeferredItem<Item> WOODEN_SATANIC_EFFIGY = ITEMS.register("wooden_satanic_effigy",
            () -> new Item(new Item.Properties()));
    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
