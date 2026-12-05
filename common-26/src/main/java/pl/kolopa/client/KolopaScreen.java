package pl.kolopa.client;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public class KolopaScreen extends Screen {
    public KolopaScreen() { super(Component.literal("KOLOPA Client")); }

    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mx, int my, float delta) {
        super.extractRenderState(g, mx, my, delta);
        MenuCore.draw(new GfxImpl(g), this.width, this.height, mx, my);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (MenuCore.click(this.width, this.height, event.x(), event.y(), event.button())) {
            CursorManager.apply(this.minecraft);
            return true;
        }
        return super.mouseClicked(event, doubleClick);
    }
}
