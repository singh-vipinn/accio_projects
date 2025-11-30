package com.vstech.tripease.model;

import com.vstech.tripease.Enum.Gender;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


import java.util.ArrayList;
import java.util.List;


@NoArgsConstructor // create default constructor
@AllArgsConstructor // create parametrized constructor
@Getter // It generate getter code of all attribute
@Setter // It generates setter code of all attribute
@Entity // It tells jpa that this class is my entity class.
public class Customer {

   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private  int customerId;
   private  String name;
   private  int age;
   private  String emailId;

   @Enumerated(value = EnumType.STRING)
   private Gender gender;

   @OneToMany(cascade = CascadeType.ALL) // To mapped customer to the booking class using oneToMany annotation. In oneToMany relationship one(customer class) and many(Booking class). it also know as unidirectional relation.
   @JoinColumn(name = "customer_id") // It is used to make foreign key booking class.
   List<Booking> bookings = new ArrayList<>();


}
