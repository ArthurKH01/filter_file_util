package org.example.config;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class AppConfig {
    public static final String INTEGERS_FILE = "integers.txt";
    public static final String FLOATS_FILE = "floats.txt";
    public static final String STRINGS_FILE = "strings.txt";
    public static final Charset DEFAULT_CHARSET = StandardCharsets.UTF_8;

    private String outputPath = ".";
    private String prefix = "";
    private boolean appendMode = false;
    private boolean fullStats = false;
    private Charset charset = DEFAULT_CHARSET;
    private final List<String> inputFiles = new ArrayList<>();



    public String getIntegersFile() {
        return outputPath + "/" + prefix + INTEGERS_FILE;
    }

    public String getFloatsFile() {
        return outputPath + "/" + prefix + FLOATS_FILE;
    }

    public String getStringsFile() {
        return outputPath + "/" + prefix + STRINGS_FILE;
    }

    public String getOutputPath() {
        return outputPath;
    }

    public String getPrefix() {
        return prefix;
    }

    public boolean isAppendMode() {
        return appendMode;
    }

    public boolean isFullStats() {
        return fullStats;
    }

    public Charset getCharset() {
        return charset;
    }

    public List<String> getInputFiles() {
        return inputFiles;
    }

    public void setOutputPath(String outputPath) {
        this.outputPath = outputPath;
    }

    public void setPrefix(String prefix) {
        this.prefix = prefix;
    }

    public void setAppendMode(boolean appendMode) {
        this.appendMode = appendMode;
    }

    public void setFullStats(boolean fullStats) {
        this.fullStats = fullStats;
    }

    public void setCharset(Charset charset) {
        this.charset = charset;
    }

}
