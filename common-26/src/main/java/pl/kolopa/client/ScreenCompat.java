package pl.kolopa.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;

import java.lang.reflect.Method;

/**
 * API ekranow zmienialo sie miedzy 26.1, 26.2 i 26.3 (setScreen / setScreenAndShow / gui.setScreen).
 * Refleksja jest bezpieczna, bo 26.x jest nieobfuskowane (nazwy zostaja takie same w grze).
 */
public final class ScreenCompat {
    private ScreenCompat() {}

    public static void open(Minecraft mc, Screen screen) {
        try {
            Method m = find(Minecraft.class, "setScreenAndShow");
            if (m != null) { m.invoke(mc, screen); return; }
            Object gui = Minecraft.class.getField("gui").get(mc);
            Method gm = find(gui.getClass(), "setScreen");
            if (gm != null) { gm.invoke(gui, screen); return; }
            Method old = find(Minecraft.class, "setScreen");
            if (old != null) old.invoke(mc, screen);
        } catch (Throwable t) {
            Kolopa.LOG.error("Nie mozna otworzyc menu", t);
        }
    }

    public static Screen current(Minecraft mc) {
        try {
            Object gui = Minecraft.class.getField("gui").get(mc);
            Method m = gui.getClass().getMethod("screen");
            return (Screen) m.invoke(gui);
        } catch (Throwable ignored) {
        }
        try {
            return (Screen) Minecraft.class.getField("screen").get(mc);
        } catch (Throwable t) {
            return null;
        }
    }

    private static Method find(Class<?> c, String name) {
        for (Method m : c.getMethods()) {
            if (m.getName().equals(name) && m.getParameterCount() == 1
                    && Screen.class.isAssignableFrom(m.getParameterTypes()[0])) {
                return m;
            }
        }
        return null;
    }
}
