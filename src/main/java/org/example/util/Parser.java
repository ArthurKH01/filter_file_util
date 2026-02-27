package org.example.util;

import org.example.config.AppConfig;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Parser {
    public static AppConfig parse(String[] args) {
        AppConfig config = new AppConfig();
        List<String> inputFiles = new ArrayList<>();
        boolean shortStats = false;
        boolean fullStats = false;
        for (int i = 0; i < args.length; i++) {
            String arg = args[i];
            switch (arg) {
                case "-o":
                    if (i + 1 >= args.length) {
                        throw new IllegalArgumentException("Отсутствует путь после -o");
                    }
                    config.setOutputPath(args[++i]);
                    break;
                case "-p":
                    if (i + 1 >= args.length) {
                        throw new IllegalArgumentException("Отсутствует префикс после -p");
                    }
                    config.setPrefix(args[++i]);
                    break;
                case "-a":
                    config.setAppendMode(true);
                    break;
                case "-s":
                    shortStats = true;
                    break;
                case "-f":
                    fullStats = true;
                    break;
                default:
                    inputFiles.add(arg);
                    inputFiles.addAll(Arrays.asList(args).subList(i + 1, args.length));
                    i = args.length;
                    break;
            }
        }
        if (fullStats) {
            config.setFullStats(true);
        } else if (shortStats) {
            config.setFullStats(false);
        } else {
            config.setFullStats(false);
        }
        for (String inputFile : inputFiles) {
            config.getInputFiles().add(inputFile);
        }
        return config;
    }
}
