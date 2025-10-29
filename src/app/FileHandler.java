package app;

import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.charset.StandardCharsets;

public class FileHandler {

    /**
     * Створює новий файл за вказаним шляхом.
     * @param path Рядковий шлях до файлу (наприклад, "files/myfile.txt").
     * @return Повідомлення про результат.
     */
    // ВИПРАВЛЕНО: Додано параметр String path та використання Path.of()
    public String createFile(String path) {
        Path newFile;
        try {
            // Створюємо директорії, якщо вони не існують, перед створенням самого файлу
            Files.createDirectories(Paths.get(path).getParent());

            // Files.createFile() створює порожній файл.
            newFile = Files.createFile(Path.of(path));

        } catch (FileAlreadyExistsException e) {
            return "File already exists!";
        } catch (IOException e) {
            // ВИПРАВЛЕНО: Коректне повернення повідомлення про помилку
            return "Something wrong during creation: " + e.getMessage();
        }
        // ВИПРАВЛЕНО: Коректне повернення шляху
        return "Created " + newFile;
    }

    /**
     * Записує рядок контенту у файл.
     * @param path Об'єкт Path до файлу.
     * @param content Рядок, який потрібно записати.
     * @return Повідомлення про результат.
     */
    // ВИПРАВЛЕНО: Коректні параметри: Path path та String content
    public String writeToFile(Path path, String content) {
        try {
            // Files.writeString() записує рядок і автоматично закриває потік
            Files.writeString(path, content, StandardCharsets.UTF_8);
        } catch (IOException e) {
            return e.getMessage();
        }
        // ВИПРАВЛЕНО: Коректне повернення шляху
        return "Recorded in " + path;
    }

    /**
     * Читає весь вміст файлу в один рядок.
     * @param path Рядковий шлях до файлу.
     * @return Вміст файлу або повідомлення про помилку.
     */
    public String readFromFile(String path) {
        try {
            // Files.readString() читає весь файл у пам'ять
            return Files.readString(Paths.get(path));
        } catch (IOException e) {
            // ВИПРАВЛЕНО: Коректне повернення повідомлення про помилку
            return "Something wrong during reading: " + e.getMessage();
        }
    }
}