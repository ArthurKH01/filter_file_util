package org.example.io.writer;

import org.example.config.AppConfig;
import org.example.model.data.DataType;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.EnumMap;
import java.util.Map;

public class FileWriter implements AutoCloseable {
    private final AppConfig config;
    private final Map<DataType, BufferedWriter> writerMap = new EnumMap<>(DataType.class);

    public FileWriter(AppConfig config) {
        this.config = config;
    }

    public void write(DataType type, String line) throws IOException {
        try {
            BufferedWriter bufferedWriter = getOrCreateWriter(type);
            bufferedWriter.write(line);
            bufferedWriter.newLine();
            bufferedWriter.flush();
        } catch (IOException e) {
            throw new RuntimeException("Ошибка записи: " + e.getMessage(), e);
        }
    }

    private BufferedWriter getOrCreateWriter(DataType type) throws IOException {
        BufferedWriter bufferedWriter = writerMap.get(type);
        if (bufferedWriter == null) {
            bufferedWriter = createWriter(type);
            writerMap.put(type, bufferedWriter);
        }
        return bufferedWriter;
    }

    private BufferedWriter createWriter(DataType type) throws IOException {
        String filePath = getFilePath(type);
        Path path = Paths.get(filePath);

        Path parent = path.getParent();
        if (parent != null && !Files.exists(parent)) {
            Files.createDirectories(parent);
        }

        StandardOpenOption[] options = config.isAppendMode()
                ? new StandardOpenOption[]{StandardOpenOption.CREATE, StandardOpenOption.APPEND}
                : new StandardOpenOption[]{StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING};
        return Files.newBufferedWriter(path, config.getCharset(), options);
    }

    private String getFilePath(DataType type) {
        switch (type) {
            case INTEGER -> {
                return config.getIntegersFile();
            }
            case FLOAT -> {
                return config.getFloatsFile();
            }
            case STRING -> {
                return config.getStringsFile();
            }
            default -> throw new IllegalArgumentException("Неизвестниый тип данных: " + type);
        }
    }

    public boolean isOpen() {
        return !writerMap.isEmpty();
    }

    @Override
    public void close() {
        for (Map.Entry<DataType, BufferedWriter> entry : writerMap.entrySet()) {
            try {
                entry.getValue().close();
            } catch (IOException e) {
                System.err.println("Ошбика закрытия файла " + getFilePath(entry.getKey()) + ": " + e.getMessage());
            }
        }
        writerMap.clear();
    }
}
