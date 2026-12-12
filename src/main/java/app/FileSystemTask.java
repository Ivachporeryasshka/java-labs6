package app;

import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Comparator;
import java.util.stream.Stream;

public class FileSystemTask {

    public static void run() throws IOException {
        Path base = Paths.get("Найденов");

        // 1. Создаём директорию <surname>
        Files.createDirectories(base);
        System.out.println("Создана директория: " + base);

        // 2. Создаём файл <name> внутри
        Path nameFile = base.resolve("Иван");
        Files.createFile(nameFile);
        System.out.println("Создан файл: " + nameFile);

        // 3. Создаём вложенные dir1/dir2/dir3 и копируем туда файл
        Path nested = base.resolve("dir1/dir2/dir3");
        Files.createDirectories(nested);
        Path copied = nested.resolve("Иван");
        Files.copy(nameFile, copied, StandardCopyOption.REPLACE_EXISTING);
        System.out.println("Скопирован файл: " + copied);

        // 4. Внутри dir1 создаём file1
        Path file1 = base.resolve("dir1/file1");
        Files.createFile(file1);
        System.out.println("Создан файл: " + file1);

        // 5. Внутри dir2 создаём file2
        Path file2 = base.resolve("dir1/dir2/file2");
        Files.createFile(file2);
        System.out.println("Создан файл: " + file2);

        // 6. Рекурсивный обход с метками D: и F:
        System.out.println("\nРекурсивный обход директории " + base + ":");
        try (Stream<Path> paths = Files.walk(base)) {
            paths.forEach(p -> {
                String prefix = Files.isDirectory(p) ? "D: " : "F: ";
                System.out.println("  " + prefix + p.getFileName());
            });
        }

        // 7. Удаляем dir1 со всем содержимым
        System.out.println("\nУдаляем dir1 со всем содержимым...");
        try (Stream<Path> paths = Files.walk(base.resolve("dir1"))) {
            paths.sorted(Comparator.reverseOrder())
                    .forEach(p -> {
                        try {
                            Files.delete(p);
                            System.out.println("  Удалено: " + p);
                        } catch (IOException e) {
                            System.err.println("  Ошибка удаления " + p + ": " + e.getMessage());
                        }
                    });
        }

        // Проверка после удаления
        System.out.println("\nПосле удаления:");
        try (Stream<Path> paths = Files.walk(base)) {
            paths.forEach(p -> {
                String prefix = Files.isDirectory(p) ? "D: " : "F: ";
                System.out.println("  " + prefix + p.getFileName());
            });
        }
    }
}