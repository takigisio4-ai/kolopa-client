package pl.kolopa.client;

/** Minimalna warstwa rysowania, zeby wspolny kod nie zalezal od wersji Minecrafta. */
public interface Gfx {
    void fill(int x1, int y1, int x2, int y2, int color);
    void text(String s, int x, int y, int color);
    int width(String s);

    default void centered(String s, int cx, int y, int color) {
        text(s, cx - width(s) / 2, y, color);
    }
}
