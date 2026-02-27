package org.example.model.stats;

import org.example.model.data.DataType;

import java.math.BigDecimal;
import java.math.BigInteger;

public class Stats {
    private final IntegerStats integerStats = new IntegerStats();
    private final FloatStats floatStats = new FloatStats();
    private final StringStats stringStats = new StringStats();

    public void update(DataType type, String value) {
        switch (type) {
            case INTEGER -> {
                try {
                    BigInteger bigInteger = new BigInteger(value.trim());
                    integerStats.update(bigInteger);
                } catch (NumberFormatException e) {
                    System.err.println("Ошибка ввода целого числа: " + value + e.getMessage());
                }
            }
            case FLOAT -> {
                try {
                    BigDecimal bigDecimal = new BigDecimal(value.trim());
                    floatStats.update(bigDecimal);
                } catch (NumberFormatException e) {
                    System.err.println("Ошибка ввода вещественного числа: " + value + e.getMessage());
                }
            }
            case STRING -> stringStats.update(value);
        }
    }

    public void printStats(boolean full) {
        System.out.println("Статистика");
        if (integerStats.hasData()) {
            System.out.printf("Целые числа: %d", integerStats.getCount());
            if (full) {
                System.out.printf(", min: %s, max: %s, сумма: %s, среднее: %.2f",
                        integerStats.getMinValue(),
                        integerStats.getMaxValue(),
                        integerStats.getSum(),
                        integerStats.getAvg());
            }
            System.out.println();

        }
        if (floatStats.hasData()) {
            System.out.printf("Вещественные числа: %d", floatStats.getCount());
            if (full) {
                System.out.printf(", min: %s, max: %s, сумма: %s, среднее: %.2f",
                        floatStats.getMinValue(),
                        floatStats.getMaxValue(),
                        floatStats.getSum(),
                        floatStats.getAvg());
            }
            System.out.println();
        }
        if (stringStats.hasData()) {
            System.out.printf("Строки: %d", stringStats.getCount());
            if (full) {
                System.out.printf(", min: %d, max: %d",
                        stringStats.getMinLength(),
                        stringStats.getMaxLength());
            }
            System.out.println();
        }
        if (!integerStats.hasData() && !floatStats.hasData() && !stringStats.hasData()) {
            System.out.println("Данных для статистики недостаточно");
        }
    }
}
