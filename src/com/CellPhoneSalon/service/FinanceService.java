package com.CellPhoneSalon.service;

import com.CellPhoneSalon.model.Transaction;
import com.CellPhoneSalon.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class FinanceService {

    @Autowired
    private TransactionRepository transactionRepository;

    public Map<String, Object> getMonthlyStats(int userId, String monthStr) throws Exception {
        String[] parts = monthStr.split("-");
        if (parts.length != 2) {
            throw new Exception("Неверный формат месяца. Используйте ГГГГ-ММ");
        }

        try {
            int year = Integer.parseInt(parts[0]);
            int month = Integer.parseInt(parts[1]);

            List<Transaction> transactions = transactionRepository.findByUserIdAndMonth(userId, year, month);

            double total = 0;
            double tariffSum = 0;
            double serviceSum = 0;
            double productSum = 0;
            double otherSum = 0;

            for (Transaction t : transactions) {
                if (!"expense".equals(t.getType())) continue;
                total += t.getAmount();
                String category = t.getCategory();
                if ("tariff".equals(category)) tariffSum += t.getAmount();
                else if ("service".equals(category)) serviceSum += t.getAmount();
                else if ("product".equals(category)) productSum += t.getAmount();
                else otherSum += t.getAmount();
            }

            Map<String, Object> result = new LinkedHashMap<>();
            result.put("total", total);
            result.put("tariff", tariffSum);
            result.put("service", serviceSum);
            result.put("product", productSum);
            result.put("other", otherSum);
            result.put("details", transactions);
            return result;

        } catch (NumberFormatException e) {
            throw new Exception("Неверный формат месяца. Используйте ГГГГ-ММ");
        }
    }

    public List<Transaction> getUserTransactions(int userId) {
        return transactionRepository.findByUserId(userId);
    }
}