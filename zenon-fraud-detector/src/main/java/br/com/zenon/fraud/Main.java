package br.com.zenon.fraud;

import br.com.zenon.fraud.domain.Customer;
import br.com.zenon.fraud.domain.Transaction;
import br.com.zenon.fraud.domain.TypeEnum;
import br.com.zenon.fraud.service.FraudAnalyzer;
import br.com.zenon.fraud.service.TransactionIngestor;
import br.com.zenon.fraud.service.TransactionListRepository;
import br.com.zenon.fraud.service.TransactionMapRepository;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
//        Customer origem1 = new Customer("C1231006815", new BigDecimal("170136.0"), new BigDecimal("160296.36"));
//        Customer destino1 = new Customer("M1979787155", BigDecimal.ZERO, BigDecimal.ZERO);
//
//        Transaction transacao1 = new Transaction(1, TypeEnum.PAYMENT, new BigDecimal("9839.64"), origem1, destino1, false, false);
//        IO.println("transacao1 = " + transacao1);
//        Customer origem2 = new Customer("C1280323807", new BigDecimal("850002.52"), new BigDecimal("0.0"));
//        Customer destino2 = new Customer("C873221189", new BigDecimal("6510099.11"), new BigDecimal("7360101.63"));
//
//        Transaction transacao2 = new Transaction(743, TypeEnum.CASH_OUT, new BigDecimal("850002.52"), origem2, destino2, true, false);
//        IO.println("transacao2 = " + transacao2);
//
        var transactionIngestor = new TransactionIngestor();
//        Instant instantInicio = Instant.now();
//        var transactions = transactionIngestor.read("data/PS_20174392719_1491204439457_log.csv");
//        Instant instantFinal = Instant.now();
//        IO.println("time1 = " + (instantFinal.getEpochSecond() - instantInicio.getEpochSecond()));
//
//        transactions.stream().limit(10).forEach(System.out::println);
//
        Instant instant2Inicio = Instant.now();
        var transactions2 = transactionIngestor.readNew("data/PS_20174392719_1491204439457_log.csv");
        Instant instant2Final = Instant.now();
        IO.println("time2 = " + (instant2Final.getEpochSecond() - instant2Inicio.getEpochSecond()));
        var fraudAnalyzer = new FraudAnalyzer(transactions2);

//        long frauds = fraudAnalyzer.countFrauds();
//        IO.println("1. Total de fraudes: " + frauds);
//
//        List<BigDecimal> highestValueFrauds = fraudAnalyzer.findHighestValueFrauds(3);
//        IO.println("2. Top 3 fraudes de maior valor: ");
//        highestValueFrauds.forEach(amount -> IO.println("%.2f".formatted(amount)));
//
//        List<String> suspiciousClients = fraudAnalyzer.findTopSuspiciousClients(5);
//        IO.println("3. Clientes suspeitos: ");
//        suspiciousClients.forEach(System.out::println);
//
//        BigDecimal totalFrauds = fraudAnalyzer.calculateTotalFraudLoss();
//        IO.println("4. Prejuizo total: " + "%.2f".formatted(totalFrauds));
//
//        Map<TypeEnum, Long> fraudsByType = fraudAnalyzer.countFraudsByType();
//        IO.println("5. Fraudes por tipos: ");
//        fraudsByType.forEach((type, count) -> IO.println(type + ": " + count));

//        var transactions3 = transactionIngestor.readNew("data/paysim_with_bad_data.csv");
//        IO.println("transactions3 = " + transactions3.size());
//        transactions3.forEach(System.out::println);

        var lista = new TransactionListRepository(transactions2);
        String notFoundName = "C12345";
        lista.findByOrigemName(notFoundName).ifPresentOrElse(IO::println, () -> IO.println("Transacao nao encontrada para: " + notFoundName));

        String existname = "C1231006815";
        lista.findByOrigemName(existname).ifPresentOrElse(IO::println, () -> IO.println("Transacao nao encontrada para: " + existname));

        String ultimoNome = "C1868032458";
        long inicio = System.nanoTime();
        lista.findByOrigemName(ultimoNome).ifPresentOrElse(IO::println, () -> IO.println("Transacao nao encontrada para: " + ultimoNome));
        long fim = System.nanoTime();
        IO.println("Tempo de consulta: " + ((fim - inicio) /1000000)+ " ms");


        var map = new TransactionMapRepository(transactions2);
        long inicio2 = System.nanoTime();
        map.findByOrigemName(ultimoNome).ifPresentOrElse(IO::println, () -> IO.println("Transacao nao encontrada para: " + ultimoNome));
        long fim2 = System.nanoTime();
        IO.println("Tempo de consulta: " + ((fim2 - inicio2) /1000000)+ " ms");

    }
}
