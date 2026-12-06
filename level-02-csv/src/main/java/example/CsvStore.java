package example;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CsvStore {
    private static final String HEADER = "id,name,score";

    public void save(Path path, List<Student> students) throws IOException {
        List<String> lines = new ArrayList<>();
        lines.add(HEADER);
        for (Student student : students) {
            lines.add(field(student.id()) + "," + field(student.name()) + "," + student.score());
        }
        Files.write(path, lines, StandardCharsets.UTF_8);
    }

    public List<Student> load(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        if (lines.isEmpty() || !HEADER.equals(lines.getFirst())) {
            throw new IOException("Invalid CSV header");
        }
        List<Student> students = new ArrayList<>();
        for (int i = 1; i < lines.size(); i++) {
            String[] values = lines.get(i).split(",", -1);
            try {
                if (values.length != 3) {
                    throw new IllegalArgumentException("Expected 3 fields");
                }
                students.add(new Student(field(values[0]), field(values[1]),
                    Integer.parseInt(values[2])));
            } catch (IllegalArgumentException e) {
                throw new IOException("Invalid CSV line " + (i + 1), e);
            }
        }
        return students;
    }

    private String field(String value) {
        if (value.contains(",") || value.contains("\"")
                || value.contains("\n") || value.contains("\r")) {
            throw new IllegalArgumentException("Unsupported CSV field");
        }
        return value;
    }
}
