package org.example.model.stats;

public class StringStats {
    private int count = 0;
    private Integer minLength = null;
    private Integer maxLength = null;

    public void update(String value) {
        count++;
        int length = value.length();
        if (minLength == null || length < minLength) {
            minLength = length;
        }
        if (maxLength == null || length > maxLength) {
            maxLength = length;
        }
    }

    public boolean hasData() {
        return count > 0;
    }

    public int getCount() {
        return count;
    }

    public Integer getMinLength() {
        return minLength;
    }

    public Integer getMaxLength() {
        return maxLength;
    }
}
