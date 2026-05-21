package br.com.zenon.fraud.service;

import br.com.zenon.fraud.domain.*;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import java.util.stream.Stream;

public class TransactionReport {

    public Statistics generateReport(String fileName){
        Path path = Path.of(fileName);
        try(Stream<String> lines = Files.lines(path)) {
            return lines
                    .skip(1)
                    .map(this::parseTransaction)
                    .filter(Optional::isPresent)
                    .map(Optional::get)
                    .reduce(Statistics.ZERO, Statistics::addReportTransaction, Statistics::add);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao ler o arquivo: " + fileName, e);
        }
    }

    private Optional<ReportTransaction> parseTransaction(String line) {
        try {

            String[] chunks = line.split(",");

            if (chunks[2] == null || chunks[2].isBlank())  {
                throw new IllegalArgumentException("amount must be number: " + chunks[2]);
            }
            BigDecimal amount = new BigDecimal(chunks[2]);

            if (!("1".equals(chunks[9])) && !("0".equals(chunks[9])))  {
                throw new IllegalArgumentException("isFraud must be zero or one: " + chunks[9]);
            }
            boolean isFraud = "1".equals(chunks[9]);

            return Optional.of(new ReportTransaction(amount, isFraud));
        } catch (Exception e) {
            System.err.println("Erro ao ler linha: " + line + " | " + e);
            return Optional.empty();
        }
    }


}
