package br.com.zenon.fraud.domain;

import java.io.Serializable;
import java.math.BigDecimal;

public record ReportTransaction(BigDecimal amount, boolean isFraud) implements Serializable {

    public ReportTransaction {
        if (amount.signum() < 0)  {
            throw new IllegalArgumentException("amount must be positive or zero: " + amount);
        }
    }

    @Override
    public String toString() {
        return "ReportTransaction{" +
                ", amount=" + amount +
                ", isFraud=" + isFraud +
                '}';
    }
}
