package ru.qadesk.config;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

public final class TestConfig {

    private static final Properties PROPERTIES = load();

    private TestConfig() {
    }

    private static Properties load() {
        Properties properties = new Properties();
        try (InputStream stream = TestConfig.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (stream == null) {
                throw new IllegalStateException("Не найден файл config.properties");
            }
            properties.load(new InputStreamReader(stream, StandardCharsets.UTF_8));
        } catch (IOException e) {
            throw new IllegalStateException("Не удалось прочитать config.properties", e);
        }
        return properties;
    }

    private static String get(String key) {
        return System.getProperty(key, PROPERTIES.getProperty(key));
    }

    public static String baseUrl() {
        return get("base.url");
    }

    public static String apiUrl() {
        return get("api.url");
    }

    public static String browser() {
        return get("browser");
    }

    public static String browserSize() {
        return get("browser.size");
    }

    public static boolean headless() {
        return Boolean.parseBoolean(get("headless"));
    }

    public static long timeout() {
        return Long.parseLong(get("timeout"));
    }

    public static long pageLoadTimeout() {
        return Long.parseLong(get("page.load.timeout"));
    }
}
