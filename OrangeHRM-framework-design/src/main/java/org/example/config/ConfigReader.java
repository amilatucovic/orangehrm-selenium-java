package org.example.config;
import io.github.cdimascio.dotenv.Dotenv;

public class ConfigReader {
    private static final Dotenv dotenv = Dotenv.configure()
            .directory("./")
            .ignoreIfMissing()
            .load();

    public static String getProperty(String key) {
        String value = dotenv.get(key);
        if (value == null) {
            throw new RuntimeException("Property '" + key + "' not found in .env file");
        }
        return value;
    }

    public static String getBaseUrl() {
        return getProperty("BASE_URL");
    }

    public static String getUsername() {
        return getProperty("APP_USERNAME");
    }

    public static String getPassword() {
        return getProperty("APP_PASSWORD");
    }
}
