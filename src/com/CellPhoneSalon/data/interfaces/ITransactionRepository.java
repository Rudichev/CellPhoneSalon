package com.CellPhoneSalon.data.interfaces;

import com.CellPhoneSalon.model.Transaction;
import java.util.List;

public interface ITransactionRepository {
    Transaction findById(int id);
    List<Transaction> findByUserId(int userId);
    List<Transaction> findByUserIdAndMonth(int userId, int year, int month);
    Transaction save(Transaction transaction);
}
