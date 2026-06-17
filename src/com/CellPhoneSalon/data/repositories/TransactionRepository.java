package com.CellPhoneSalon.data.repositories;

import com.CellPhoneSalon.data.DataStore;
import com.CellPhoneSalon.data.interfaces.ITransactionRepository;
import com.CellPhoneSalon.model.Transaction;
import java.util.*;
import java.util.stream.Collectors;

public class TransactionRepository implements ITransactionRepository {
    private DataStore dataStore = DataStore.getInstance();

    @Override
    public Transaction findById(int id) {
        return dataStore.getTransactions().get(id);
    }

    @Override
    public List<Transaction> findByUserId(int userId) {
        return dataStore.getTransactions().values().stream()
                .filter(t -> t.getUserId() == userId)
                .collect(Collectors.toList());
    }

    @Override
    public List<Transaction> findByUserIdAndMonth(int userId, int year, int month) {
        Calendar cal = Calendar.getInstance();
        return dataStore.getTransactions().values().stream()
                .filter(t -> {
                    if (t.getUserId() != userId) return false;
                    cal.setTime(t.getDate());
                    return cal.get(Calendar.YEAR) == year &&
                            cal.get(Calendar.MONTH) == month - 1;
                })
                .collect(Collectors.toList());
    }

    @Override
    public Transaction save(Transaction transaction) {
        if (transaction.getId() == 0) {
            transaction.setId(dataStore.getNextTransactionId());
        }
        dataStore.getTransactions().put(transaction.getId(), transaction);
        return transaction;
    }
}
