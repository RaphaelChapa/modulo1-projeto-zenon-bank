package br.com.zenon.fraud.domain;

import java.math.BigDecimal;

public record Origem(String nameOrig, BigDecimal oldBalanceOrig, BigDecimal newBalanceOrig) {
}
