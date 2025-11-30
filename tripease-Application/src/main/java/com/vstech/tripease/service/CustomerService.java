package com.vstech.tripease.service;

import com.vstech.tripease.exception.CustomerNotFoundException;
import com.vstech.tripease.model.Customer;
import com.vstech.tripease.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomerService {

    @Autowired
    CustomerRepository customerRepository;

    public Customer addCustomer(Customer customer) {
       Customer savedCustomer = customerRepository.save(customer);
       return savedCustomer;
    }

    public Customer getCustomer(int customerId) { // findById():- is hamare database primary key ke based pe record search kerke dega and it's return type is Optional<entity>.
        //Optional<entity>:- optional is class which says that i have 2 result 1's you have pass entity in this<> and 2nd I'm empty, if I'm empty I have throw a exception or if that entity object present for that i return using .get().
          Optional<Customer> optionalCustomer = customerRepository.findById(customerId);
          if(optionalCustomer.isEmpty()){
              throw  new CustomerNotFoundException("invalid customer id");
          }
          return optionalCustomer.get();
    }
}
