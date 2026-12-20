package com.github.uucomma.neohammers.fabric.client;

import com.github.uucomma.neohammers.NeoHammers;
import com.github.uucomma.neohammers.client.ModClientEvents;
import fuzs.forgeconfigapiport.fabric.api.v6.client.ConfigScreenFactoryRegistry;
import fuzs.forgeconfigapiport.fabric.neoforge.client.gui.ConfigurationScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.level.*;
import net.minecraft.client.renderer.state.level.BlockOutlineRenderState;

@Environment(EnvType.CLIENT)
public final class NeoHammersFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        LevelExtractionEvents.END_EXTRACTION.register(this::extractExtraRenderStates);
        LevelRenderEvents.BEFORE_BLOCK_OUTLINE.register(this::renderExtraRenderStates);
        ConfigScreenFactoryRegistry.INSTANCE.register(NeoHammers.MOD_ID, ConfigurationScreen::new);
    }

    private void extractExtraRenderStates(LevelExtractionContext context) {
        ModClientEvents.extractExtraRenderState(context.levelState(), context.level());
    }

    private boolean renderExtraRenderStates(LevelSubmitContext context, BlockOutlineRenderState renderState) {
        ModClientEvents.renderExtraOutlines(context.levelRenderer(), context.levelState(), context.poseStack());
        return true;
    }
}
