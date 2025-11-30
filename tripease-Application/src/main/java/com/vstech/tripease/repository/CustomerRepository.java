package com.vstech.tripease.repository;

import com.vstech.tripease.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//interface extends interface, jpaRepository<entity of my table class, datatype of my primary key>
//class implements an interface
@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> {
}
