package org.example.model.stats;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class FloatStats {
    private int count = 0;
    private BigDecimal minValue = null;
    private BigDecimal maxValue = null;
    private BigDecimal sum = BigDecimal.ZERO;

    public void update(BigDecimal value) {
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
        return count <= 0 ? 0 : sum.divide(new BigDecimal(count), 10, RoundingMode.HALF_UP).doubleValue();
    }

    public boolean hasData() {
        return count > 0;
    }

    public int getCount() {
        return count;
    }

    public BigDecimal getMinValue() {
        return minValue;
    }

    public BigDecimal getMaxValue() {
        return maxValue;
    }

    public BigDecimal getSum() {
        return sum;
    }
}
