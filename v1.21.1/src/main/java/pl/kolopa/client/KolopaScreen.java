package pl.kolopa.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class KolopaScreen extends Screen {
    public KolopaScreen() { super(Component.literal("KOLOPA Client")); }

    @Override
    public void renderBackground(GuiGraphics g, int mx, int my, float pt) {
        g.fill(0, 0, this.width, this.height, Colors.DIM);
    }

    @Override
    public void render(GuiGraphics g, int mx, int my, float pt) {
        super.render(g, mx, my, pt);
        MenuCore.draw(new GfxImpl(g), this.width, this.height, mx, my);
    }

    @Override
    public boolean mouseClicked(double mx, double my, int button) {
        if (MenuCore.click(this.width, this.height, mx, my, button)) {
            CursorManager.apply(this.minecraft);
            return true;
        }
        return super.mouseClicked(mx, my, button);
    }

    @Override
    public boolean keyPressed(int key, int scan, int mods) {
        if (key == InputConstants.KEY_RSHIFT) { this.onClose(); return true; }
        return super.keyPressed(key, scan, mods);
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
