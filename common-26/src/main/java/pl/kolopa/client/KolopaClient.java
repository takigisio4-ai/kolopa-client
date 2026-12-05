package pl.kolopa.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

public class KolopaClient implements ClientModInitializer {
    private static KeyMapping menuKey;
    private static KeyMapping zoomKey;

    /** 26.2 uzywa KEYSYM, 26.3 nazywa to KEYBOARD. */
    private static InputConstants.Type keyType() {
        try {
            return InputConstants.Type.valueOf("KEYBOARD");
        } catch (IllegalArgumentException e) {
            return InputConstants.Type.valueOf("KEYSYM");
        }
    }

    @Override
    public void onInitializeClient() {
        Config.load();
        KeyMapping.Category category = KeyMapping.Category.register(Identifier.fromNamespaceAndPath(Kolopa.ID, "main"));
        InputConstants.Type type = keyType();
        menuKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.kolopa.menu", type, InputConstants.KEY_RSHIFT, category));
        zoomKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.kolopa.zoom", type, InputConstants.KEY_C, category));

        ClientLifecycleEvents.CLIENT_STARTED.register(CursorManager::apply);
        ClientTickEvents.END_CLIENT_TICK.register(KolopaClient::tick);
        HudElementRegistry.addLast(Identifier.fromNamespaceAndPath(Kolopa.ID, "hud"),
                (g, delta) -> HudCore.render(new GfxImpl(g), Minecraft.getInstance()));
    }

    private static void tick(Minecraft mc) {
        while (menuKey.consumeClick()) {
            if (ScreenCompat.current(mc) == null) ScreenCompat.open(mc, new KolopaScreen());
        }
        Features.tick(mc, ScreenCompat.current(mc) != null, zoomKey.isDown());
    }
}
