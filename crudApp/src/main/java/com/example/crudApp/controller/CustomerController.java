package com.example.crudApp.controller;

import com.example.crudApp.entity.Customer;
import com.example.crudApp.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
@CrossOrigin("*")

public class CustomerController {

    private final CustomerService service;

    @PostMapping("/customer")
    public Customer PostCustomer(@RequestBody Customer customer){

        return service.PostCustomer(customer);
    }

    @GetMapping("/customers")
    private List<Customer> getAllCustomer(){
    return service.getAllCustomer();
    }

    @GetMapping("/customers/{id}")
    private ResponseEntity<Customer> getCustomerById(@PathVariable Long id){
          Customer  customer =  service.getCustomerById(id);
          if (customer == null){
              return ResponseEntity.notFound().build();
          }

          return ResponseEntity.ok(customer);

    }
    @DeleteMapping("customers/{id}")
    public ResponseEntity<?> DeleteCustomerById(@PathVariable Long id){
       Customer existingCustomer = service.getCustomerById(id);

       if (existingCustomer == null){
                 return  ResponseEntity.notFound().build();
       }

       service.DeleteCustomerById(id);
       return ResponseEntity.ok().build();


    }

    @PutMapping("/customers/{id}")
    public ResponseEntity<Customer> UpdatetCustomer(@PathVariable Long id,@RequestBody Customer customer){
              Customer existingCustomer =service.getCustomerById(id);

              if (existingCustomer == null){
                  return ResponseEntity.notFound().build();
              }

              existingCustomer.setName(customer.getName());
              existingCustomer.setEmail(customer.getEmail());
              existingCustomer.setPhone(customer.getPhone());
              existingCustomer.setAddress(customer.getAddress());
             Customer updatedCustomer = service.UpdateCustomer(existingCustomer);
             return ResponseEntity.ok(updatedCustomer);
    }
}
