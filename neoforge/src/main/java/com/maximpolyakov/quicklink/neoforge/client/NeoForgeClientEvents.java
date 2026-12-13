package com.maximpolyakov.quicklink.neoforge.client;

import com.maximpolyakov.quicklink.QuickLink;
import com.maximpolyakov.quicklink.neoforge.QuickLinkNeoForge;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.RegisterHudLayersEvent;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;

@Mod(value = QuickLink.MOD_ID, dist = Dist.CLIENT)
public final class NeoForgeClientEvents {

    private static final DependentDeferredRegister.BlockEntityRenderers BLOCK_ENTITY_RENDERERS =
            DependentDeferredRegister.createBlockEntityRenderers(QuickLink.MOD_ID);

    static {
        BLOCK_ENTITY_RENDERERS.registerRenderer(QuickLinkNeoForge.ITEM_PLUG_BE, ItemPlugBlockEntityRenderer::new);
        BLOCK_ENTITY_RENDERERS.registerRenderer(QuickLinkNeoForge.FLUID_PLUG_BE, FluidPlugBlockEntityRenderer::new);
        BLOCK_ENTITY_RENDERERS.registerRenderer(QuickLinkNeoForge.ENERGY_PLUG_BE, EnergyPlugBlockEntityRenderer::new);
    }

    public NeoForgeClientEvents(IEventBus modBus) {
        BLOCK_ENTITY_RENDERERS.register(modBus);
        modBus.addListener(NeoForgeClientEvents::registerHudLayers);
    }

    private static void registerHudLayers(RegisterHudLayersEvent event) {
        event.registerAboveAll(
                Identifier.fromNamespaceAndPath(QuickLink.MOD_ID, "upgrade_hud"),
                QuickLinkHudOverlay.LAYER
        );
    }
}
