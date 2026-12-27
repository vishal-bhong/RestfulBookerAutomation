package config;

import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {
    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream in = ConfigReader.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (in == null) throw new IllegalStateException("Missing config.properties");
            PROPERTIES.load(in);
        } catch (Exception e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private ConfigReader() {}

    public static String get(String key) {
        // System properties allow Maven -D overrides.
        String value = System.getProperty(key, PROPERTIES.getProperty(key));
        if (value == null || value.isBlank())
            throw new IllegalStateException("Missing property: " + key);
        return value;
    }
}
