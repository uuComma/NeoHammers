package com.github.uucomma.neohammers.neoforge.data;

import com.github.uucomma.neohammers.NeoHammers;
import com.github.uucomma.neohammers.common.enchantment.ModEnchantments;
import com.github.uucomma.neohammers.common.util.ModVillagerTrades;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.MultiRegistryBootstrap;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.resources.ResourceKey;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

import java.util.Set;

@EventBusSubscriber(modid = NeoHammers.MOD_ID)
public final class ModDataGenerators {
    /*
    private static final RegistrySetBuilder WORLD_REGISTRY_PROVIDERS = new RegistrySetBuilder()
            .add(Registries.ENCHANTMENT, ModEnchantments::bootstrap)
            .add(Registries.VILLAGER_TRADE, ModVillagerTrades::bootstrap);

    private static final RegistrySetBuilder RELOADABLE_REGISTRY_PROVIDERS = new RegistrySetBuilder()
            .add(Registries.ADVANCEMENT, new ModAdvancementProvider())
            .add(RecipeProvider.asBootstrap(ModRecipeProvider::new));

     */

    @SubscribeEvent
    public static void onGatherClientData(GatherDataEvent.Client event) {
        // Assets
        event.addProvider(ModModelProvider::new);

        // Data
        event.addProvider(ModEnchantmentTagsProvider::new);
        event.addProvider(ModVillagerTradeTagsProvider::new);
        event.addProvider(ModBlockTagsProvider::new);
        event.addProvider(ModItemTagsProvider::new);

        // NeoForge only
        event.addProvider(ModGlobalLootModifierProvider::new);
    }

    @SubscribeEvent
    public static void onGatherDataRegistry(GatherDataRegistryEntriesEvent event) {
        event.advancement(ModAdvancementProvider::new);
        event.recipe(ModRecipeProvider::new);
        event.add(Registries.ENCHANTMENT, ModEnchantments::bootstrap)
                .add(Registries.VILLAGER_TRADE, ModVillagerTrades::bootstrap);
    }
}
