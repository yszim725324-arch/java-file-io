package example;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

class FixtureTest {
    @Test
    void loadFixture(@TempDir Path dir) throws IOException {
        Path file = dir.resolve("students.json");
        try (InputStream in = getClass().getResourceAsStream("/students.json")) {
            assertNotNull(in);
            Files.copy(in, file);
        }
        assertEquals(List.of(new Student("001", "김학생", 90)), new JsonStore().load(file));
    }
}
