package br.com.zenon.fraud;

import br.com.zenon.fraud.domain.Destino;
import br.com.zenon.fraud.domain.Origem;
import br.com.zenon.fraud.domain.Transaction;
import br.com.zenon.fraud.domain.TypeEnum;

import java.math.BigDecimal;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Origem origem1 = new Origem("C1231006815", new BigDecimal("170136.0"), new BigDecimal("160296.36"));
        Destino destino1 = new Destino("M1979787155", BigDecimal.ZERO, BigDecimal.ZERO);

        Transaction transacao1 = new Transaction(1, TypeEnum.PAYMENT, new BigDecimal("9839.64"), origem1, destino1, false, false);
        IO.println("transacao1 = " + transacao1);
        Origem origem2 = new Origem("C1280323807", new BigDecimal("850002.52"), new BigDecimal("0.0"));
        Destino destino2 = new Destino("C873221189", new BigDecimal("6510099.11"), new BigDecimal("7360101.63"));

        Transaction transacao2 = new Transaction(743, TypeEnum.CASH_OUT, new BigDecimal("850002.52"), origem2, destino2, true, false);
        IO.println("transacao2 = " + transacao2);
    }
}
