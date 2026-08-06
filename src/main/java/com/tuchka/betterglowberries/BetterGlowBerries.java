package com.tuchka.betterglowberries;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;

@Mod(BetterGlowBerries.MODID)
@EventBusSubscriber(modid = BetterGlowBerries.MODID)
public class BetterGlowBerries {

    public static final String MODID = "betterglowberries";

    public BetterGlowBerries() {
    }

    @SubscribeEvent
    public static void modifyDefaultComponents(ModifyDefaultComponentsEvent event) {
        FoodProperties betterGlowBerriesFood = new FoodProperties.Builder()
                .nutrition(3)
                .saturationModifier(0.3f)
                .build();

        event.modify(
                Items.GLOW_BERRIES,
                builder -> builder.set(DataComponents.FOOD, betterGlowBerriesFood)
        );
    }
}
