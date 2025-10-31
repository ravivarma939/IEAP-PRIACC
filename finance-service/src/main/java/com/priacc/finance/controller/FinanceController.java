
package com.priacc.finance.controller;

import com.priacc.finance.model.Expense;
import com.priacc.finance.model.Invoice;
import com.priacc.finance.service.FinanceService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/finance")
public class FinanceController {
    private final FinanceService service;
    public FinanceController(FinanceService service){ this.service = service; }

    @PostMapping("/invoice")
    public Invoice createInvoice(@RequestBody Invoice invoice){ return service.saveInvoice(invoice); }

    @PostMapping("/expense")
    public Expense createExpense(@RequestBody Expense expense){ return service.saveExpense(expense); }

    @GetMapping("/invoices")
    public List<Invoice> invoices(){ return service.allInvoices(); }

    @GetMapping("/expenses")
    public List<Expense> expenses(){ return service.allExpenses(); }
}
