package pl.kolopa.client;

import net.minecraft.client.Minecraft;

/** Funkcje dzialajace przez opcje gry: auto-sprint, pelna jasnosc, zoom. */
public final class Features {
    private static boolean zooming = false;
    private static int savedFov = 70;
    private static double savedGamma = 1.0;
    private static boolean gammaApplied = false;

    private Features() {}

    public static void tick(Minecraft mc, boolean screenOpen, boolean zoomDown) {
        if (mc.player == null) return;

        if (Module.AUTOSPRINT.enabled() && !screenOpen && mc.options.keyUp.isDown()) {
            mc.options.keySprint.setDown(true);
        }

        if (Module.FULLBRIGHT.enabled()) {
            if (!gammaApplied) {
                savedGamma = mc.options.gamma().get();
                gammaApplied = true;
            }
            mc.options.gamma().set(16.0);
        } else if (gammaApplied) {
            mc.options.gamma().set(savedGamma);
            gammaApplied = false;
        }

        boolean down = zoomDown && !screenOpen;
        if (down && !zooming) {
            savedFov = mc.options.fov().get();
            mc.options.fov().set(Math.max(10, Math.min(110, Config.INSTANCE.zoomFov)));
            zooming = true;
        } else if (!down && zooming) {
            mc.options.fov().set(savedFov);
            zooming = false;
        }
    }
}
