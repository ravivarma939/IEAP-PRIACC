
package com.priacc.finance.service;

import com.priacc.finance.model.Invoice;
import com.priacc.finance.model.Expense;
import com.priacc.finance.repository.InvoiceRepository;
import com.priacc.finance.repository.ExpenseRepository;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FinanceService {
    private final InvoiceRepository invoiceRepo;
    private final ExpenseRepository expenseRepo;
    private final KafkaTemplate<String, String> kafkaTemplate;

    public FinanceService(InvoiceRepository invoiceRepo, ExpenseRepository expenseRepo, KafkaTemplate<String, String> kafkaTemplate){
        this.invoiceRepo = invoiceRepo; this.expenseRepo = expenseRepo; this.kafkaTemplate = kafkaTemplate;
    }

    public Invoice saveInvoice(Invoice i){
        Invoice saved = invoiceRepo.save(i);
        kafkaTemplate.send("finance-events", "invoice-created:" + saved.getId());
        return saved;
    }

    public Expense saveExpense(Expense e){
        Expense saved = expenseRepo.save(e);
        kafkaTemplate.send("finance-events", "expense-created:" + saved.getId());
        return saved;
    }

    public List<Invoice> allInvoices(){ return invoiceRepo.findAll(); }
    public List<Expense> allExpenses(){ return expenseRepo.findAll(); }
}
