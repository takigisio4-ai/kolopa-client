package pl.kolopa.client;

import net.minecraft.client.Minecraft;

public final class CursorManager {
    private CursorManager() {}
    public static void apply(Minecraft mc) { CursorCore.apply(mc.getWindow().getWindow()); }
}
