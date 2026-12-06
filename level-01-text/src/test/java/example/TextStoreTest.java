package example;

import java.io.IOException;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

class TextStoreTest {
    @Test
    void roundTrip(@TempDir Path dir) throws IOException {
        Path file = dir.resolve("note.txt");
        TextStore store = new TextStore();
        store.save(file, "안녕하세요, Java!");
        assertEquals("안녕하세요, Java!", store.load(file));
    }

    @Test
    void missingFile(@TempDir Path dir) {
        assertThrows(NoSuchFileException.class,
            () -> new TextStore().load(dir.resolve("missing.txt")));
    }
}
