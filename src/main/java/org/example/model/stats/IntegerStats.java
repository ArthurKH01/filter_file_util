package org.example.model.stats;

import java.math.BigInteger;

public class IntegerStats {
    private int count = 0;
    private BigInteger maxValue = null;
    private BigInteger minValue = null;
    private BigInteger sum = BigInteger.ZERO;

    public void update(BigInteger value) {
        count++;
        sum = sum.add(value);
        if (minValue == null || value.compareTo(minValue) < 0) {
            minValue = value;
        }
        if (maxValue == null || value.compareTo(maxValue) > 0) {
            maxValue = value;
        }
    }

    public double getAvg() {
        return count <= 0 ? 0 : sum.doubleValue() / count;
    }

    public boolean hasData() {
        return count > 0;
    }

    public int getCount() {
        return count;
    }

    public BigInteger getMaxValue() {
        return maxValue;
    }

    public BigInteger getMinValue() {
        return minValue;
    }

    public BigInteger getSum() {
        return sum;
    }
}
