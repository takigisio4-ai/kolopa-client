package pl.kolopa.client;

public enum Module {
    FPS("fps", "Licznik FPS", true),
    COORDS("coords", "Koordynaty", true),
    CPS("cps", "Licznik CPS", true),
    KEYSTROKES("keystrokes", "Klawisze (WASD + myszka)", true),
    CLOCK("clock", "Zegar", false),
    ARMOR("armor", "Pancerz (wytrzymalosc)", true),
    FULLBRIGHT("fullbright", "Pelna jasnosc", false),
    AUTOSPRINT("autosprint", "Auto-sprint", false),
    CUSTOM_CURSOR("cursor", "Wlasny kursor", true);

    public final String id;
    public final String label;
    public final boolean defaultOn;

    Module(String id, String label, boolean defaultOn) {
        this.id = id;
        this.label = label;
        this.defaultOn = defaultOn;
    }

    public boolean enabled() {
        return Config.INSTANCE.modules.getOrDefault(id, defaultOn);
    }

    public void toggle() {
        Config.INSTANCE.modules.put(id, !enabled());
        Config.save();
    }
}
