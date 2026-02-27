package org.example.util;

import org.example.model.data.DataType;

import java.math.BigDecimal;
import java.math.BigInteger;

public class Classifier {
    public static DataType classify(String line) {
        if (line == null) {
            return DataType.STRING;
        }
        String trimmed = line.trim();
        if (trimmed.isEmpty()) {
            return DataType.STRING;
        }
        if (!trimmed.contains(".") && !trimmed.contains("e") && !trimmed.contains("E")) {
            try {
                new BigInteger(trimmed);
                return DataType.INTEGER;
            } catch (NumberFormatException ignored) {
            }
        }
        try {
            new BigDecimal(trimmed);
            return DataType.FLOAT;
        } catch (NumberFormatException ignored) {
        }
        return DataType.STRING;
    }
}