package com.github.uucomma.neohammers.neoforge.data;

import com.github.uucomma.neohammers.NeoHammers;
import com.github.uucomma.neohammers.common.enchantment.ModEnchantments;
import com.github.uucomma.neohammers.common.util.ModVillagerTrades;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@EventBusSubscriber(modid = NeoHammers.MOD_ID)
public final class ModDataGenerators {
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
