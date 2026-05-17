package br.com.zenon.fraud.domain;

import java.math.BigDecimal;

public record Customer(String nameDest, BigDecimal oldBalanceDest, BigDecimal newBalanceDest) {
}
