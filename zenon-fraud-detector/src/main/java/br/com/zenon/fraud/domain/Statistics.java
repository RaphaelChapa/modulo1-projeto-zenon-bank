package br.com.zenon.fraud.domain;

import java.io.Serializable;
import java.math.BigDecimal;

public record Statistics(long totalTransaction, long totalFrauds, BigDecimal totalAmount) implements Serializable {

    public final static Statistics ZERO = new Statistics(0, 0, BigDecimal.ZERO);

    public static Statistics addReportTransaction(Statistics acc, ReportTransaction rt){
        return new Statistics(
                acc.totalTransaction + 1,
                acc.totalFrauds + (rt.isFraud() ? 1 : 0),
                acc.totalAmount.add(rt.amount()));
    }

    public Statistics add(Statistics other){
        return new Statistics(
                totalTransaction + other.totalTransaction,
                totalFrauds + other.totalFrauds,
                totalAmount.add(other.totalAmount));
    }
}