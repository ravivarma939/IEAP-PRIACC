
package com.priacc.sales.model;

import jakarta.persistence.*;

@Entity
@Table(name = "orders")
public class Order {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private String orderNumber;
    private Double total;
    // getters/setters
    public Long getId(){ return id; }
    public void setId(Long id){ this.id = id; }
    public String getOrderNumber(){ return orderNumber; }
    public void setOrderNumber(String orderNumber){ this.orderNumber = orderNumber; }
    public Double getTotal(){ return total; }
    public void setTotal(Double total){ this.total = total; }
}
