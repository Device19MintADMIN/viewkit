package dev.viewkit;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.logging.LogUtils;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;

import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

/** Plain JSON config: .minecraft/config/viewkit.json */
public final class ViewKitConfig {
    private static final int VERSION = 3;
    private static final Logger LOGGER = LogUtils.getLogger();
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("viewkit.json");
    public static ViewKitConfig I = new ViewKitConfig();

    public int configVersion = VERSION;

    // Zoom
    public double zoomDivisor = 2.5;       // zoom level at the start of every hold
    public double zoomMin = 1.2;
    public double zoomMax = 100.0;
    public double scrollStep = 0.2;        // 20% per scroll notch
    public double smoothSpeed = 14.0;      // higher = snappier
    public boolean scaleSensitivity = true;
    public boolean rememberLastZoom = false; // true = keep scrolled level for next use
    public boolean zoomToggle = false;       // false = hold key
    // Freelook
    public boolean freelookToggle = false;           // false = hold key
    public boolean freelookThirdPersonFromFirst = true; // first person -> orbit camera while freelooking
    // Sneak
    public boolean keepSneakInGuis = true;
    // Freecam
    public double freecamSpeed = 10.0;          // blocks per second (1 - 50)
    public double freecamBoostMultiplier = 3.0; // while Ctrl is held (1 - 10)

    public static void load() {
        I = new ViewKitConfig();
        if (!Files.exists(FILE)) {
            save();
            return;
        }

        try {
            JsonObject json = JsonParser.parseString(Files.readString(FILE)).getAsJsonObject();
            int version = json.has("configVersion") ? json.get("configVersion").getAsInt() : 0;

            if (version > VERSION) {
                // From a newer ViewKit: use what we can, never rewrite it.
                LOGGER.warn("[ViewKit] Config is from a newer version; leaving the file untouched");
                try {
                    ViewKitConfig newer = GSON.fromJson(json, ViewKitConfig.class);
                    newer.sanitize();
                    I = newer;
                } catch (RuntimeException e) {
                    LOGGER.warn("[ViewKit] Could not read newer config; using defaults", e);
                }
                return;
            }

            if (version < 2) {
                // Very old config: back it up, then start from new defaults.
                if (backup()) save();
                return;
            }

            ViewKitConfig loaded = GSON.fromJson(json, ViewKitConfig.class);
            loaded.configVersion = VERSION;
            loaded.sanitize();
            I = loaded;
            save();
        } catch (IOException e) {
            LOGGER.warn("[ViewKit] Could not read config; using defaults", e);
        } catch (RuntimeException e) {
            LOGGER.warn("[ViewKit] Config is broken; backing it up and using defaults", e);
            if (backup()) save();
        }
    }

    private void sanitize() {
        zoomMin = clamp(zoomMin, 1.2, 100.0, 1.2);
        zoomMax = clamp(zoomMax, zoomMin, 100.0, 100.0);
        zoomDivisor = clamp(zoomDivisor, zoomMin, zoomMax, 2.5);
        scrollStep = clamp(scrollStep, 0.01, 1.0, 0.2);
        smoothSpeed = clamp(smoothSpeed, 1.0, 100.0, 14.0);
        freecamSpeed = clamp(freecamSpeed, 1.0, 50.0, 10.0);
        freecamBoostMultiplier = clamp(freecamBoostMultiplier, 1.0, 10.0, 3.0);
    }

    private static double clamp(double value, double min, double max, double fallback) {
        if (!Double.isFinite(value)) value = fallback;
        return Math.max(min, Math.min(max, value));
    }

    private static boolean backup() {
        Path copy = FILE.resolveSibling("viewkit.json.backup-" + System.currentTimeMillis());
        try {
            Files.copy(FILE, copy);
            LOGGER.info("[ViewKit] Old config saved as {}", copy.getFileName());
            return true;
        } catch (IOException e) {
            LOGGER.warn("[ViewKit] Backup failed; config file left as is", e);
            return false;
        }
    }

    public static void save() {
        Path temp = FILE.resolveSibling("viewkit.json.tmp");
        try {
            Files.createDirectories(FILE.getParent());
            Files.writeString(temp, GSON.toJson(I));
            try {
                Files.move(temp, FILE, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(temp, FILE, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException e) {
            LOGGER.warn("[ViewKit] Could not save config", e);
        }
    }
}
