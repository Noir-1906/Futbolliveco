package com.mycompany.futbolliveco.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Carga config.properties una sola vez (Singleton).
 * DBConnection y todos los servlets leen desde aquí,
 * eliminando la doble carga que había antes.
 */
public class ConfigManager {

    private static final Properties props = new Properties();

    static {
        try (InputStream in = ConfigManager.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (in == null) throw new RuntimeException("No se encontró config.properties");
            props.load(in);
        } catch (IOException e) {
            throw new RuntimeException("Error leyendo config.properties", e);
        }
    }

    public static String get(String key) {
        return props.getProperty(key);
    }

    public static String get(String key, String defaultValue) {
        return props.getProperty(key, defaultValue);
    }

    private ConfigManager() {}
}
