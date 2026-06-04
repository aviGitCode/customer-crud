package com.example.crudApp.service;

import com.example.crudApp.entity.Customer;
import com.example.crudApp.repository.CustomerRepository;
import lombok.Lombok;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;


    public Customer PostCustomer(Customer customer){

        return customerRepository.save(customer);
    }

    public List<Customer> getAllCustomer(){
        return customerRepository.findAll();
    }

    public Customer getCustomerById(Long id){
        return customerRepository.findById(id).orElse(null);
    }

    public void DeleteCustomerById(Long id){
        customerRepository.deleteById(id);
    }


    public Customer UpdateCustomer( Customer customer){
        return customerRepository.save(customer);
    }



}
