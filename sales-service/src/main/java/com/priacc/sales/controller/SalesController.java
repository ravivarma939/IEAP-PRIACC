
package com.priacc.sales.controller;

import com.priacc.sales.model.Order;
import com.priacc.sales.service.SalesService;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.CollectionModel;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/orders")
public class SalesController {
    private final SalesService service;
    public SalesController(SalesService service){ this.service = service; }

    @PostMapping
    public EntityModel<Order> create(@RequestBody Order o){
        Order saved = service.save(o);
        return EntityModel.of(saved,
                linkTo(methodOn(SalesController.class).getById(saved.getId())).withSelfRel(),
                linkTo(methodOn(SalesController.class).all()).withRel("orders"));
    }

    @GetMapping("/{id}")
    public EntityModel<Order> getById(@PathVariable Long id){
        return service.all().stream().filter(o -> o.getId().equals(id))
                .findFirst()
                .map(order -> EntityModel.of(order,
                        linkTo(methodOn(SalesController.class).getById(id)).withSelfRel(),
                        linkTo(methodOn(SalesController.class).all()).withRel("orders")))
                .orElseThrow(() -> new RuntimeException("Not found"));
    }

    @GetMapping
    public CollectionModel<EntityModel<Order>> all(){
        List<Order> list = service.all();
        return CollectionModel.of(
                list.stream().map(o -> EntityModel.of(o,
                        linkTo(methodOn(SalesController.class).getById(o.getId())).withSelfRel()))
                        .toList(),
                linkTo(methodOn(SalesController.class).all()).withSelfRel()
        );
    }
}
