package pl.kolopa.client;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayDeque;

public final class HudCore {
    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("HH:mm:ss");
    private static int frames = 0, fps = 0;
    private static long lastFps = System.currentTimeMillis();
    private static final ArrayDeque<Long> left = new ArrayDeque<>();
    private static final ArrayDeque<Long> right = new ArrayDeque<>();
    private static boolean prevL = false, prevR = false;

    private HudCore() {}

    public static void render(Gfx g, Minecraft mc) {
        if (mc.player == null) return;

        long now = System.currentTimeMillis();
        frames++;
        if (now - lastFps >= 1000) {
            fps = frames;
            frames = 0;
            lastFps = now;
        }

        boolean l = mc.options.keyAttack.isDown();
        boolean r = mc.options.keyUse.isDown();
        if (l && !prevL) left.add(now);
        if (r && !prevR) right.add(now);
        prevL = l;
        prevR = r;
        while (!left.isEmpty() && now - left.peek() > 1000) left.poll();
        while (!right.isEmpty() && now - right.peek() > 1000) right.poll();

        int x = 6, y = 6;
        if (Module.FPS.enabled()) y = line(g, x, y, "FPS: " + fps);
        if (Module.COORDS.enabled()) {
            y = line(g, x, y, String.format("XYZ: %.1f / %.1f / %.1f",
                    mc.player.getX(), mc.player.getY(), mc.player.getZ()));
        }
        if (Module.CPS.enabled()) y = line(g, x, y, "CPS: " + left.size() + " | " + right.size());
        if (Module.CLOCK.enabled()) y = line(g, x, y, LocalTime.now().format(TIME));
        if (Module.ARMOR.enabled()) {
            EquipmentSlot[] slots = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
            String[] names = {"Hel", "Kir", "Spo", "But"};
            for (int i = 0; i < slots.length; i++) {
                ItemStack st = mc.player.getItemBySlot(slots[i]);
                if (st.isEmpty()) continue;
                int max = st.getMaxDamage();
                String d = max > 0 ? (max - st.getDamageValue()) + "/" + max : "ok";
                y = line(g, x, y, names[i] + ": " + d);
            }
        }
        if (Module.KEYSTROKES.enabled()) keystrokes(g, mc, x, y + 6, l, r);
    }

    private static int line(Gfx g, int x, int y, String text) {
        int w = g.width(text);
        g.fill(x - 3, y - 2, x + w + 3, y + 10, Colors.HUD_BG);
        g.fill(x - 3, y - 2, x - 1, y + 10, Colors.ACCENT);
        g.text(text, x + 2, y, Colors.TEXT);
        return y + 14;
    }

    private static void keystrokes(Gfx g, Minecraft mc, int x, int y, boolean l, boolean r) {
        int s = 22, gap = 2;
        key(g, x + s + gap, y, s, s, "W", mc.options.keyUp.isDown());
        key(g, x, y + s + gap, s, s, "A", mc.options.keyLeft.isDown());
        key(g, x + s + gap, y + s + gap, s, s, "S", mc.options.keyDown.isDown());
        key(g, x + 2 * (s + gap), y + s + gap, s, s, "D", mc.options.keyRight.isDown());
        int w = (3 * s + gap) / 2;
        key(g, x, y + 2 * (s + gap), w, 18, "LPM", l);
        key(g, x + w + gap, y + 2 * (s + gap), w, 18, "PPM", r);
        key(g, x, y + 2 * (s + gap) + 20, 3 * s + 2 * gap, 12, "SPACJA", mc.options.keyJump.isDown());
    }

    private static void key(Gfx g, int x, int y, int w, int h, String label, boolean down) {
        g.fill(x, y, x + w, y + h, down ? Colors.ACCENT : Colors.HUD_BG);
        g.text(label, x + (w - g.width(label)) / 2, y + (h - 8) / 2, Colors.TEXT);
    }
}
