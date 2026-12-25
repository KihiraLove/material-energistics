package net.kihira.materialenergistics.item;

import net.kihira.materialenergistics.MaterialEnergistics;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MaterialEnergistics.MODID);

    public static final DeferredItem<Item> RED_INFUSED_DIAMOND = ITEMS.register("red_infused_diamond", () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
