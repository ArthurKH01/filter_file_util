package org.example;

import org.example.config.AppConfig;
import org.example.io.reader.FileReader;
import org.example.io.writer.FileWriter;
import org.example.model.data.DataType;
import org.example.model.stats.Stats;
import org.example.util.Classifier;
import org.example.util.ErrorEnteringOptions;
import org.example.util.Parser;

import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        AppConfig config;
        try {
            config = Parser.parse(args);
        } catch (IllegalArgumentException e) {
            System.err.println("Ошибка разбора аргументов: " + e.getMessage());
            ErrorEnteringOptions.exceptionMessage();
            return;
        }
        List<String> inputFiles = config.getInputFiles();
        if (inputFiles.isEmpty()) {
            System.err.println("Входные файлы не указаны");
            ErrorEnteringOptions.exceptionMessage();
            return;
        }
        Stats stats = new Stats();
        try (FileWriter fileWriter = new FileWriter(config)) {
            process(inputFiles, fileWriter, stats);
        } catch (Exception e) {
            System.err.println("Ошибка при работе с файлами: " + e.getMessage());
        }
        stats.printStats(config.isFullStats());
    }

    private static void process(List<String> inputFiles, FileWriter fileWriter, Stats stats) {
        FileReader fileReader = new FileReader();
        for (String inputFile : inputFiles) {
            try {
                fileReader.readAllFiles(inputFile, line -> {
                            try {
                                DataType type = Classifier.classify(line);
                                stats.update(type, line);
                                fileWriter.write(type, line);
                            } catch (IOException e) {
                                System.err.printf("Ошибка записи строки в файл: %s. Строка: %s%n", e.getMessage(), line);
                            }
                        }
                );
            } catch (IOException e) {
                System.err.printf("Ошибка при чтении файла %s: %s%n", inputFile, e.getMessage());
            }
        }
    }
}