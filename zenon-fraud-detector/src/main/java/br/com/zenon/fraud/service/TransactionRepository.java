package br.com.zenon.fraud.service;

import br.com.zenon.fraud.domain.Transaction;

import java.util.Optional;

public interface TransactionRepository {
    void save(Transaction transaction);
    public Optional<Transaction> findByOrigemName(String nome);
}
