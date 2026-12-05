package pl.kolopa.client;

import org.lwjgl.BufferUtils;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWImage;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.nio.ByteBuffer;

/** Wlasny kursor z assets/kolopa/cursor.png (GLFW: wersje 1.21.x i 26.2). */
public final class CursorCore {
    private static long cursor = 0L;

    private CursorCore() {}

    public static void apply(long window) {
        try {
            if (window == 0L) return;
            if (!Module.CUSTOM_CURSOR.enabled()) {
                GLFW.glfwSetCursor(window, 0L);
                return;
            }
            if (cursor == 0L) {
                try (InputStream in = CursorCore.class.getResourceAsStream("/assets/kolopa/cursor.png")) {
                    if (in == null) return;
                    BufferedImage img = ImageIO.read(in);
                    int w = img.getWidth(), h = img.getHeight();
                    ByteBuffer buf = BufferUtils.createByteBuffer(w * h * 4);
                    for (int y = 0; y < h; y++) {
                        for (int x = 0; x < w; x++) {
                            int p = img.getRGB(x, y);
                            buf.put((byte) ((p >> 16) & 0xFF));
                            buf.put((byte) ((p >> 8) & 0xFF));
                            buf.put((byte) (p & 0xFF));
                            buf.put((byte) ((p >> 24) & 0xFF));
                        }
                    }
                    buf.flip();
                    GLFWImage image = GLFWImage.malloc();
                    image.set(w, h, buf);
                    cursor = GLFW.glfwCreateCursor(image, 1, 1);
                    image.free();
                }
            }
            if (cursor != 0L) GLFW.glfwSetCursor(window, cursor);
        } catch (Throwable t) {
            Kolopa.LOG.warn("Kursor nie zadzialal", t);
        }
    }
}
