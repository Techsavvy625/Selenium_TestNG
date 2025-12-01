package com.example.framework.config;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;
import java.util.Properties;

/**
 * Centralized configuration loader.
 * <p>
 * Loads {@code framework.properties} from the config directory and allows environment
 * overrides through system properties or environment variables.
 */
public final class ConfigManager {

    private static final Properties PROPERTIES = new Properties();

    static {
        loadProperties();
    }

    private ConfigManager() {
    }

    public static String get(String key) {
        String sysProp = System.getProperty(key);
        if (Objects.nonNull(sysProp) && !sysProp.isBlank()) {
            return sysProp;
        }

        String envProp = System.getenv(key.replace('.', '_').toUpperCase());
        if (Objects.nonNull(envProp) && !envProp.isBlank()) {
            return envProp;
        }

        return PROPERTIES.getProperty(key);
    }

    public static int getInt(String key, int defaultValue) {
        String value = get(key);
        return value == null ? defaultValue : Integer.parseInt(value);
    }

    public static boolean getBoolean(String key, boolean defaultValue) {
        String value = get(key);
        return value == null ? defaultValue : Boolean.parseBoolean(value);
    }

    private static void loadProperties() {
        try (InputStream stream = ConfigManager.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (stream == null) {
                // Fallback to file system path
                Path path = Path.of("config/framework.properties");
                if (Files.exists(path)) {
                    try (InputStream fileStream = Files.newInputStream(path)) {
                        PROPERTIES.load(fileStream);
                    }
                } else {
                    throw new IllegalStateException("Configuration file not found. Please ensure config.properties exists in resources or config/framework.properties exists in project root.");
                }
            } else {
                PROPERTIES.load(stream);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Unable to load configuration", e);
        }
    }
}

