package example;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class JsonStore {
    private final ObjectMapper mapper = new ObjectMapper()
        .enable(DeserializationFeature.FAIL_ON_MISSING_CREATOR_PROPERTIES)
        .enable(DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES)
        .enable(DeserializationFeature.FAIL_ON_TRAILING_TOKENS);

    public void save(Path path, List<Student> students) throws IOException {
        mapper.writerWithDefaultPrettyPrinter().writeValue(path.toFile(), students);
    }

    public List<Student> load(Path path) throws IOException {
        List<Student> students = mapper.readValue(path.toFile(),
            new TypeReference<List<Student>>() {});
        if (students == null || students.stream().anyMatch(x -> x == null)) {
            throw new IOException("Expected a list of non-null students");
        }
        return List.of();
    }
}
