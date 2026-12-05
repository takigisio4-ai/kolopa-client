package pl.kolopa.client;

import net.minecraft.client.Minecraft;

import java.lang.reflect.Method;

public final class CursorManager {
    private CursorManager() {}

    public static void apply(Minecraft mc) {
        try {
            Object window = mc.getWindow();
            Method m;
            try { m = window.getClass().getMethod("handle"); }
            catch (NoSuchMethodException e) { m = window.getClass().getMethod("getWindow"); }
            CursorCore.apply((Long) m.invoke(window));
        } catch (Throwable t) {
            Kolopa.LOG.warn("Kursor: brak uchwytu okna", t);
        }
    }
}
