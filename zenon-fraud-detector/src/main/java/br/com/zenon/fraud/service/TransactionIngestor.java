package br.com.zenon.fraud.service;

import br.com.zenon.fraud.domain.Customer;
import br.com.zenon.fraud.domain.Transaction;
import br.com.zenon.fraud.domain.TypeEnum;

import java.io.FileInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class TransactionIngestor {

    public List<Transaction> readNew(String fileName){

        Path path = Paths.get(fileName);

        try{
            List<String> lines = Files.readAllLines(path);

            return lines.stream()
                    .skip(1)
                    .limit(100000)
                    .map(this::parseTransaction)
                    .filter(Optional::isPresent)
                    .map(Optional::get)
                    .toList();


        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Transaction> read(String fileName){

        List<Transaction> transactions = new ArrayList<>();

        try(FileInputStream file = new FileInputStream((fileName))){

            Scanner scanner = new Scanner(file);

            int lineCount = 0;
            while (scanner.hasNextLine()){

                String line = scanner.nextLine();

                lineCount++;

                if(lineCount == 1){continue;}

                if(lineCount == 100000){break;}


                transactions.add(parseTransaction(line).get());

            }

            return transactions;

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private Optional<Transaction> parseTransaction(String line) {
        try {

            String[] chunks = line.split(",");
            int step = Integer.parseInt(chunks[0]);
            TypeEnum type = TypeEnum.valueOf(chunks[1]);

            if (chunks[2] == null || chunks[2].isBlank())  {
                throw new IllegalArgumentException("amount must be number: " + chunks[2]);
            }
            BigDecimal amount = new BigDecimal(chunks[2]);

            Customer customerOrigem = new Customer(chunks[3], new BigDecimal(chunks[4]), new BigDecimal(chunks[5]));
            Customer customerDestino = new Customer(chunks[6], new BigDecimal(chunks[7]), new BigDecimal(chunks[8]));

            if (!("1".equals(chunks[9])) && !("0".equals(chunks[9])))  {
                throw new IllegalArgumentException("isFraud must be zero or one: " + chunks[9]);
            }
            boolean isFraud = "1".equals(chunks[9]);

            if (!("1".equals(chunks[10])) && !("0".equals(chunks[10])))  {
                throw new IllegalArgumentException("isFraud must be zero or one: " + chunks[10]);
            }
            boolean isFlagFraud = "1".equals(chunks[10]);

            return Optional.of(new Transaction(step, type, amount, customerOrigem, customerDestino, isFraud, isFlagFraud));
        } catch (Exception e) {
            System.err.println("Erro ao ler linha: " + line + " | " + e);
            return Optional.empty();
        }
    }
}