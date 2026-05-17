package br.com.zenon.fraud.domain;

import java.io.Serializable;
import java.math.BigDecimal;

public record Transaction(int step, TypeEnum type, BigDecimal amount, Customer origem, Customer destino, boolean isFraud, boolean isFlaggedFraud) implements Serializable {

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
