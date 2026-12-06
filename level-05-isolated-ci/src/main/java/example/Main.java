package example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws IOException {
        Path dir = Path.of("data");
        Files.createDirectories(dir);
        Path file = dir.resolve("note.txt");
        TextStore store = new TextStore();
        store.save(file, "안녕하세요, Java!");
        System.out.println(store.load(file));
    }
}
