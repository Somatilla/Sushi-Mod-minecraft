package name.modid.foods;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

public class customFoods {
    public static final FoodProperties salmonSushi = new FoodProperties.Builder().nutrition(10).saturationModifier(0.3f).build();

    public static final Consumable salmonSushiConsumable = Consumables.defaultFood()
            .consumeSeconds(1.1f).onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 200),0.15f)).build();
}
