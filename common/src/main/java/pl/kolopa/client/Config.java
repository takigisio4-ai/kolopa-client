package pl.kolopa.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

public class Config {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("kolopa-client.json");

    public Map<String, Boolean> modules = new LinkedHashMap<>();
    public int zoomFov = 30;

    public static Config INSTANCE = new Config();

    public static void load() {
        try {
            if (Files.exists(FILE)) {
                try (Reader r = Files.newBufferedReader(FILE)) {
                    Config c = GSON.fromJson(r, Config.class);
                    if (c != null) INSTANCE = c;
                }
            }
        } catch (Exception e) {
            Kolopa.LOG.warn("Nie udalo sie wczytac configu", e);
        }
        if (INSTANCE.modules == null) INSTANCE.modules = new LinkedHashMap<>();
        for (Module m : Module.values()) INSTANCE.modules.putIfAbsent(m.id, m.defaultOn);
    }

    public static void save() {
        try (Writer w = Files.newBufferedWriter(FILE)) {
            GSON.toJson(INSTANCE, w);
        } catch (Exception e) {
            Kolopa.LOG.warn("Nie udalo sie zapisac configu", e);
        }
    }
}
