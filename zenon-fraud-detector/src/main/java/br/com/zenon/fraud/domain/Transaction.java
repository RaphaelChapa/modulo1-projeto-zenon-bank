package br.com.zenon.fraud.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

public record Transaction(int step, TypeEnum type, BigDecimal amount, Customer origem, Customer destino, boolean isFraud, boolean isFlaggedFraud) implements Serializable {

    public Transaction {
        if (step <= 0 ) {
            throw new IllegalArgumentException("step must be greater than zero: " + step);
        }
        if (amount.signum() < 0)  {
            throw new IllegalArgumentException("amount must be positive or zero: " + amount);
        }
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "step=" + step +
                ", type=" + type +
                ", amount=" + amount +
                ", origem=" + origem +
                ", destino=" + destino +
                ", isFraud=" + isFraud +
                ", isFlaggedFraud=" + isFlaggedFraud +
                '}';
    }
}
