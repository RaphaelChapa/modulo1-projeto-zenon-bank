package br.com.zenon.fraud;

import br.com.zenon.fraud.service.ConnectionFactory;
import br.com.zenon.fraud.service.TransactionIngestor;
import br.com.zenon.fraud.service.TransactionSQLRepository;

import java.sql.Connection;
import java.time.Instant;

public class DBMain {
    void main() {
        Connection connection = ConnectionFactory.getConnection();
        IO.println("Conexão com o BD criada! ");

        var repository = new TransactionSQLRepository();
        var transactionIngestor = new TransactionIngestor();
        Instant instantInicio = Instant.now();
        var transactions = transactionIngestor.readNew("data/PS_20174392719_1491204439457_log.csv");
        transactions.forEach(repository::save);

        Instant instantFinal = Instant.now();
        IO.println("time em seconds = " + (instantFinal.getEpochSecond() - instantInicio.getEpochSecond()));

        repository.findByOrigemName("C1231006815").ifPresentOrElse(IO::println, () -> IO.println("Transacao nao encontrada para: " + "C1231006815"));

    }
}
