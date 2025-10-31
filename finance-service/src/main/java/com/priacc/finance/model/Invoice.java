
package com.priacc.finance.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
public class Invoice {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private String invoiceNumber;
    private BigDecimal amount;
    // getters/setters
    public Long getId(){ return id; }
    public void setId(Long id){ this.id = id; }
    public String getInvoiceNumber(){ return invoiceNumber; }
    public void setInvoiceNumber(String invoiceNumber){ this.invoiceNumber = invoiceNumber; }
    public BigDecimal getAmount(){ return amount; }
    public void setAmount(BigDecimal amount){ this.amount = amount; }
}
