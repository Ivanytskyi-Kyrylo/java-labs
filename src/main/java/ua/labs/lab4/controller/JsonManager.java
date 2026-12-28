package ua.labs.lab4.controller;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import ua.labs.lab4.model.University;

/** Converts a university to JSON and back. */
public class JsonManager {

    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public void write(University university, Path path) throws IOException {
        Files.writeString(path, gson.toJson(university),
                StandardCharsets.UTF_8);
    }

    public University read(Path path) throws IOException {
        String json = Files.readString(path, StandardCharsets.UTF_8);
        return gson.fromJson(json, University.class);
    }
}
