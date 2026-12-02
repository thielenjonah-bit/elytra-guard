package de.elytraguard;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class GuardConfig {
    private static final Path FILE = FabricLoader.getInstance()
            .getConfigDir().resolve("elytraguard.properties");

    public static boolean enabled = true;
    public static boolean blockDropping = true;
    public static boolean blockArmorStand = true;

    private GuardConfig() {}

    public static void load() {
        if (!Files.exists(FILE)) {
            save();
            return;
        }

        Properties properties = new Properties();
        try (InputStream input = Files.newInputStream(FILE)) {
            properties.load(input);
            enabled = Boolean.parseBoolean(properties.getProperty("enabled", "true"));
            blockDropping = Boolean.parseBoolean(properties.getProperty("blockDropping", "true"));
            blockArmorStand = Boolean.parseBoolean(properties.getProperty("blockArmorStand", "true"));
        } catch (IOException exception) {
            System.err.println("[ElytraGuard] Could not load config: " + exception.getMessage());
        }
    }

    public static void save() {
        Properties properties = new Properties();
        properties.setProperty("enabled", Boolean.toString(enabled));
        properties.setProperty("blockDropping", Boolean.toString(blockDropping));
        properties.setProperty("blockArmorStand", Boolean.toString(blockArmorStand));

        try {
            Files.createDirectories(FILE.getParent());
            try (OutputStream output = Files.newOutputStream(FILE)) {
                properties.store(output, "ElytraGuard settings");
            }
        } catch (IOException exception) {
            System.err.println("[ElytraGuard] Could not save config: " + exception.getMessage());
        }
    }
}
