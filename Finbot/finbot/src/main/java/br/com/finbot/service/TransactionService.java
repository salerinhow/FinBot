
package br.com.finbot.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.finbot.model.Transaction;
import br.com.finbot.repository.TransactionRepository;

@Service
public class TransactionService {

    private final TransactionRepository repository;

    public TransactionService(TransactionRepository repository) {
        this.repository = repository;
    }

    public void createTransaction(Transaction transaction) {
        repository.save(transaction);
    }

    public List<Transaction> getAllTransactions() {
        return repository.findAll();
    }
}
