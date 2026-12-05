package pl.kolopa.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class GfxImpl implements Gfx {
    private final GuiGraphicsExtractor g;
    public GfxImpl(GuiGraphicsExtractor g) { this.g = g; }
    @Override public void fill(int x1, int y1, int x2, int y2, int c) { g.fill(x1, y1, x2, y2, c); }
    @Override public void text(String s, int x, int y, int c) { g.text(Minecraft.getInstance().font, s, x, y, c); }
    @Override public int width(String s) { return Minecraft.getInstance().font.width(s); }
}
