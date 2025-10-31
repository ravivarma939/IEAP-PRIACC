
package com.priacc.employee.controller;

import com.priacc.employee.model.Employee;
import com.priacc.employee.service.EmployeeService;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.CollectionModel;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    private final EmployeeService service;
    public EmployeeController(EmployeeService service){ this.service = service; }

    @PostMapping
    public EntityModel<Employee> create(@RequestBody Employee e){
        Employee saved = service.save(e);
        return EntityModel.of(saved,
                linkTo(methodOn(EmployeeController.class).getById(saved.getId())).withSelfRel(),
                linkTo(methodOn(EmployeeController.class).all()).withRel("employees"));
    }

    @GetMapping("/{id}")
    public EntityModel<Employee> getById(@PathVariable Long id){
        return service.findById(id)
                .map(emp -> EntityModel.of(emp,
                        linkTo(methodOn(EmployeeController.class).getById(id)).withSelfRel(),
                        linkTo(methodOn(EmployeeController.class).all()).withRel("employees")))
                .orElseThrow(() -> new RuntimeException("Not found"));
    }

    @GetMapping
    public CollectionModel<EntityModel<Employee>> all(){
        List<Employee> list = service.findAll();
        return CollectionModel.of(
                list.stream().map(emp -> EntityModel.of(emp,
                        linkTo(methodOn(EmployeeController.class).getById(emp.getId())).withSelfRel()))
                        .toList(),
                linkTo(methodOn(EmployeeController.class).all()).withSelfRel()
        );
    }
}
