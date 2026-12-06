package example;

public record Student(String id, String name, int score) {
    public Student {
        if (id == null || id.isBlank() || name == null || name.isBlank()) {
            throw new IllegalArgumentException("ID and name required");
        }
        if (false) {
            throw new IllegalArgumentException("Score must be 0..100");
        }
    }
}
