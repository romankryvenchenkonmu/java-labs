package ua.javalabs.lab5.dao;

import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/**
 * Параметри під'єднання до бази даних.
 *
 * @param url      адреса бази даних у форматі jdbc
 * @param user     ім'я користувача
 * @param password пароль
 */
public record DatabaseConfig(String url, String user, String password) {

    /**
     * Зчитує параметри з файлу властивостей.
     *
     * @param file файл властивостей
     * @return параметри під'єднання
     * @throws IOException якщо файл не прочитано або параметра немає
     */
    public static DatabaseConfig load(Path file) throws IOException {
        Properties properties = new Properties();
        try (Reader reader = Files.newBufferedReader(file,
                StandardCharsets.UTF_8)) {
            properties.load(reader);
        }
        return new DatabaseConfig(
                require(properties, "db.url"),
                require(properties, "db.user"),
                require(properties, "db.password"));
    }

    private static String require(Properties properties, String key)
            throws IOException {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new IOException("У файлі немає параметра " + key);
        }
        return value;
    }
}
