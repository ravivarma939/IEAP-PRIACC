
package com.priacc.sales.service;

import com.priacc.sales.model.Order;
import com.priacc.sales.repository.OrderRepository;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SalesService {
    private final OrderRepository repo;
    private final KafkaTemplate<String, String> kafka;

    public SalesService(OrderRepository repo, KafkaTemplate<String, String> kafka){ this.repo = repo; this.kafka = kafka; }

    public Order save(Order o){
        Order saved = repo.save(o);
        kafka.send("sales-events", "order-created:" + saved.getId());
        return saved;
    }

    public List<Order> all(){ return repo.findAll(); }
}
