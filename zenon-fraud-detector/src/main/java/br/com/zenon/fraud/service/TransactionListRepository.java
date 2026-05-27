package br.com.zenon.fraud.service;

import br.com.zenon.fraud.domain.Transaction;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class TransactionListRepository implements TransactionRepository{

    private final List<Transaction> transactions;

    public void save(Transaction transaction){
        transactions.add(transaction);
    }

    public TransactionListRepository(List<Transaction> transactions){
        Objects.requireNonNull(transactions, "transactions must not be null");
        this.transactions = transactions;
    }
    @Override
    public Optional<Transaction> findByOrigemName(String nome){
        return transactions.stream()
                .filter(transaction -> transaction.origem().name().equals(nome))
                .findFirst();
    }
}
