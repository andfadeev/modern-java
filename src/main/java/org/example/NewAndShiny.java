import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

void main() throws IOException {
  try (var lines = Files.lines(Paths.get("/Users/andrey.fadeev/git/personal/modern-java/people.txt"))) {
    lines
        .map(line -> line.split(","))
        .map(parts -> new Person(parts[0].strip(), Integer.parseInt(parts[1].strip())))
        .filter(p -> p.age() >= 18)
        .toList()
        .forEach(adult -> IO.println(String.format("%s is adult", adult.name)));
  }
}

record Person(String name, int age) {}
