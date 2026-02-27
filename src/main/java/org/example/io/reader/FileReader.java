package org.example.io.reader;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileReader {
    public void readAllFiles(String filePath, Processor processor) throws IOException {
        Path path = Paths.get(filePath);
        if (!Files.exists(path)) {
            throw new IOException("Файл не найден: " + filePath);
        }
        if (!Files.isReadable(path)) {
            throw new IOException("Нет прав на чтение файла");
        }
        try (BufferedReader bufferedReader = Files.newBufferedReader(path, Charset.defaultCharset())) {
            String line;
            int lineNumber = 0;
            while ((line = bufferedReader.readLine()) != null) {
                lineNumber++;
                try {
                    processor.process(line);
                } catch (Exception e) {
                    System.err.printf("Ошибка обработки строки %d в файле %s: %s%n", lineNumber, filePath, e.getMessage());
                }
            }
        }
    }


    @FunctionalInterface
    public interface Processor {
        void process(String line) throws Exception;
    }
}

