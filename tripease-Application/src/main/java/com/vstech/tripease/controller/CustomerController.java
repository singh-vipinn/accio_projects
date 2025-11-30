package com.vstech.tripease.controller;

import com.vstech.tripease.model.Customer;
import com.vstech.tripease.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController  // this annotation tells that this class is my controller class
@RequestMapping("/customer") // Using @RequestMapping used to give my every starting point of my api should common that is "/customer"
// API is used to take some input according to the logic give some output.
// Basically controller class is just to assigned my Api end points.
// controller class is calling to my service class where, I have implement my business logic of my apis.
public class CustomerController {

    @Autowired  // @Autowired annotation is used to create object automatically of our class so we don't have create it manually.
    CustomerService customerService;   //  It is used to insert/inject customerService in my controller class.

    @PostMapping("/add")
    public Customer addCustomer(@RequestBody Customer customer) {
        return customerService.addCustomer(customer);

    }

    @GetMapping("/get/customer-id/{id}")
    public Customer getCustomer(@PathVariable("id") int customerId){

        return customerService.getCustomer(customerId);
    }

}
