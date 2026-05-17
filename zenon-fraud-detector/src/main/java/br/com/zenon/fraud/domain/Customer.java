package br.com.zenon.fraud.domain;

import java.math.BigDecimal;
import java.util.Objects;

public record Customer(String name, BigDecimal oldBalance, BigDecimal newBalance) {

    public Customer {
        Objects.requireNonNull(name, "nameDest must not be null");

        if (name.isBlank())  {
            throw new IllegalArgumentException("name must be positive or zero: " + oldBalance);
        }

        if (oldBalance.signum() < 0)  {
            throw new IllegalArgumentException("oldBalance must be positive or zero: " + oldBalance);
        }

        if (newBalance.signum() < 0)  {
            throw new IllegalArgumentException("newBalance must be positive or zero: " + newBalance);
        }
    }
}
