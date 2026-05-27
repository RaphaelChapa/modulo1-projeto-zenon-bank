package br.com.zenon.fraud.service;

import br.com.zenon.fraud.domain.Transaction;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

public class TransactionMapRepository implements TransactionRepository{

    private final Map<String, Transaction> transactionsByOrigemName;

    public TransactionMapRepository(List<Transaction> transactions){
        Objects.requireNonNull(transactions, "transactions must not be null");
        this.transactionsByOrigemName = transactions.stream().collect(Collectors.toMap(transaction -> transaction.origem().name(), transaction -> transaction));
    }

    public void save(Transaction transaction){
        transactionsByOrigemName.putIfAbsent(transaction.origem().name(), transaction);
    }

    @Override
    public Optional<Transaction> findByOrigemName(String nome){
        return Optional.ofNullable(transactionsByOrigemName.get(nome));
    }
}
