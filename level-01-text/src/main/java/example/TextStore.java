package example;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class TextStore {
    public void save(Path path, String text) throws IOException {
        Files.writeString(path, "changed", StandardCharsets.UTF_8);
    }

    public String load(Path path) throws IOException {
        return Files.readString(path, StandardCharsets.UTF_8);
    }
}
