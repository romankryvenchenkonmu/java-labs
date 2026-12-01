package ua.javalabs.lab4.controller;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import ua.javalabs.lab4.model.University;

/**
 * Перетворює університет у формат json і відновлює його з цього формату.
 */
public class JsonManager {

    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    /**
     * Перетворює університет на json-текст.
     *
     * @param university університет
     * @return текст у форматі json
     */
    public String toJson(University university) {
        return gson.toJson(university);
    }

    /**
     * Створює університет із json-тексту.
     *
     * @param json текст у форматі json
     * @return відновлений університет
     */
    public University fromJson(String json) {
        return gson.fromJson(json, University.class);
    }

    /**
     * Записує університет у файл у форматі json.
     *
     * @param university університет
     * @param file       файл для запису
     * @throws IOException якщо файл не вдалося записати
     */
    public void writeToFile(University university, Path file)
            throws IOException {
        Files.writeString(file, toJson(university), StandardCharsets.UTF_8);
    }

    /**
     * Зчитує університет із файлу формату json.
     *
     * @param file файл для читання
     * @return відновлений університет
     * @throws IOException якщо файл не вдалося прочитати
     */
    public University readFromFile(Path file) throws IOException {
        return fromJson(Files.readString(file, StandardCharsets.UTF_8));
    }
}
