package pl.kolopa.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

public class KolopaClient implements ClientModInitializer {
    private static KeyMapping menuKey;
    private static KeyMapping zoomKey;

    @Override
    public void onInitializeClient() {
        Config.load();
        KeyMapping.Category category = KeyMapping.Category.register(Identifier.fromNamespaceAndPath(Kolopa.ID, "main"));
        menuKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.kolopa.menu", InputConstants.Type.KEYSYM, InputConstants.KEY_RSHIFT, category));
        zoomKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.kolopa.zoom", InputConstants.Type.KEYSYM, InputConstants.KEY_C, category));

        ClientLifecycleEvents.CLIENT_STARTED.register(CursorManager::apply);
        ClientTickEvents.END_CLIENT_TICK.register(KolopaClient::tick);
        HudElementRegistry.addLast(Identifier.fromNamespaceAndPath(Kolopa.ID, "hud"), (g, delta) -> {
            Minecraft mc = Minecraft.getInstance();
            if (!mc.options.hideGui) HudCore.render(new GfxImpl(g), mc);
        });
    }

    private static void tick(Minecraft mc) {
        while (menuKey.consumeClick()) {
            if (mc.screen == null) mc.setScreen(new KolopaScreen());
        }
        Features.tick(mc, mc.screen != null, zoomKey.isDown());
    }
}
