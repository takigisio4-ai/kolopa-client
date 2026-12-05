package pl.kolopa.client;

/** Wyglad i logika menu KOLOPA (niezalezne od wersji gry). */
public final class MenuCore {
    public static final int W = 260;
    private static final int ROW_H = 22;

    private MenuCore() {}

    private static int panelHeight() { return 56 + Module.values().length * ROW_H + 30; }
    private static int left(int sw) { return (sw - W) / 2; }
    private static int top(int sh) { return (sh - panelHeight()) / 2; }

    public static void draw(Gfx g, int sw, int sh, int mx, int my) {
        int l = left(sw), t = top(sh), h = panelHeight();

        g.fill(l - 1, t - 1, l + W + 1, t + h + 1, Colors.ACCENT);
        g.fill(l, t, l + W, t + h, Colors.PANEL);
        g.fill(l, t, l + W, t + 4, Colors.ACCENT);

        g.centered("KOLOPA CLIENT", sw / 2, t + 14, Colors.TEXT);
        g.centered("Prawy Shift otwiera menu, Esc zamyka", sw / 2, t + 30, Colors.MUTED);

        int y = t + 50;
        for (Module m : Module.values()) {
            boolean hover = mx >= l + 8 && mx <= l + W - 8 && my >= y && my < y + ROW_H - 2;
            g.fill(l + 8, y, l + W - 8, y + ROW_H - 2, hover ? Colors.ROW_HOVER : Colors.ROW);
            g.text(m.label, l + 16, y + 7, Colors.TEXT);

            boolean on = m.enabled();
            int sx = l + W - 48, sy = y + 4;
            g.fill(sx, sy, sx + 28, sy + 12, on ? Colors.ACCENT : Colors.OFF);
            int kx = on ? sx + 16 : sx + 2;
            g.fill(kx, sy + 2, kx + 10, sy + 10, 0xFFFFFFFF);
            y += ROW_H;
        }
        g.text("Zoom FOV: " + Config.INSTANCE.zoomFov + "  (LPM -5 / PPM +5)", l + 16, y + 4, Colors.MUTED);
    }

    /** @return true gdy klikniecie zostalo obsluzone. */
    public static boolean click(int sw, int sh, double mx, double my, int button) {
        int l = left(sw), t = top(sh);
        int y = t + 50;
        for (Module m : Module.values()) {
            if (mx >= l + 8 && mx <= l + W - 8 && my >= y && my < y + ROW_H - 2) {
                m.toggle();
                return true;
            }
            y += ROW_H;
        }
        if (my >= y + 2 && my <= y + 14) {
            int v = Config.INSTANCE.zoomFov + (button == 1 ? 5 : -5);
            Config.INSTANCE.zoomFov = Math.max(10, Math.min(110, v));
            Config.save();
            return true;
        }
        return false;
    }
}
