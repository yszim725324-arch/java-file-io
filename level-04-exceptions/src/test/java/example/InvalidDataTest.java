package example;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

class InvalidDataTest {
    @ParameterizedTest
    @ValueSource(strings = {"001,Kim,abc", "001,Kim", "001,Kim,", "001,,90", "001,Kim,101"})
    void invalidCsv(String row, @TempDir Path dir) throws IOException {
        Path file = dir.resolve("bad.csv");
        Files.writeString(file, "id,name,score\n" + row + "\n", StandardCharsets.UTF_8);
        IOException error = assertThrows(IOException.class, () -> new CsvStore().load(file));
        assertTrue(error.getMessage().contains("line 2"));
        assertInstanceOf(IllegalArgumentException.class, error.getCause());
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "name,id,score\n", "wrong\n"})
    void invalidHeader(String content, @TempDir Path dir) throws IOException {
        Path file = dir.resolve("bad.csv");
        Files.writeString(file, content, StandardCharsets.UTF_8);
        IOException error = assertThrows(IOException.class, () -> new CsvStore().load(file));
        assertEquals("Invalid CSV header", error.getMessage());
    }

    @ParameterizedTest
    @ValueSource(strings = {"[{\"id\":\"001\"}]", "null", "[null]", "[] []",
        "[{\"id\":\"001\",\"name\":\"Kim\",\"score\":null}]", "{broken"})
    void invalidJson(String json, @TempDir Path dir) throws IOException {
        Path file = dir.resolve("bad.json");
        Files.writeString(file, json, StandardCharsets.UTF_8);
        assertThrows(IOException.class, () -> new JsonStore().load(file));
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 101})
    void invalidScore(int score) {
        assertThrows(IllegalArgumentException.class, () -> new Student("001", "Kim", score));
    }

    @Test
    void scoreBoundariesAndRequiredFields() {
        assertEquals(0, new Student("001", "Kim", 0).score());
        assertEquals(100, new Student("001", "Kim", 100).score());
        assertThrows(IllegalArgumentException.class, () -> new Student(null, "Kim", 50));
        assertThrows(IllegalArgumentException.class, () -> new Student(" ", "Kim", 50));
        assertThrows(IllegalArgumentException.class, () -> new Student("001", null, 50));
        assertThrows(IllegalArgumentException.class, () -> new Student("001", " ", 50));
    }

    @ParameterizedTest
    @ValueSource(strings = {"Kim,Lee", "Kim\"Lee", "Kim\nLee", "Kim\rLee"})
    void unsupportedCsvField(String name, @TempDir Path dir) {
        assertThrows(IllegalArgumentException.class, () -> new CsvStore().save(
            dir.resolve("bad.csv"), List.of(new Student("001", name, 90))));
    }
}
