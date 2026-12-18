package name.modid.items;

import name.modid.SushiMod;
import name.modid.foods.customFoods;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.BuiltinRegistryBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

import java.util.function.Function;

public class customItems {
    //ITEMS GO HERE:

    public static final Item salmonSushi = registerItem("salmon-sushi", properties -> new Item(properties
            .food(customFoods.salmonSushi, customFoods.salmonSushiConsumable)));

    private static Item registerItem(String name, Function<Item.Properties, Item> function) {

        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(SushiMod.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(SushiMod.MOD_ID, name)))));
    }

    public static void registerCustomItems(){
        SushiMod.LOGGER.info("registering custom items for" + SushiMod.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS).register(output -> {
            output.accept(salmonSushi);
        });
    }
}
