package com.CellPhoneSalon.controller;

import com.CellPhoneSalon.service.FinanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/finance")
@CrossOrigin(origins = "*")
public class FinanceController {

    @Autowired
    private FinanceService financeService;

    @GetMapping("/expenses/{userId}")
    public Map<String, Object> getMonthlyExpenses(
            @PathVariable int userId,
            @RequestParam String month) throws Exception {
        return financeService.getMonthlyStats(userId, month);
    }
}