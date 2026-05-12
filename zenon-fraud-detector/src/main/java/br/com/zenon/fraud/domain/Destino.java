package br.com.zenon.fraud.domain;

import java.math.BigDecimal;

public record Destino(String nameDest, BigDecimal oldBalanceDest, BigDecimal newBalanceDest) {
}
