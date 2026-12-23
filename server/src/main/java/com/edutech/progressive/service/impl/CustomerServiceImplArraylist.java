package com.edutech.progressive.service.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.edutech.progressive.entity.Customers;

public class CustomerServiceImplArraylist {
    private static List<Customers> customersList = new ArrayList<>();
    public List<Customers> getAllCustomers(){
        return customersList;
    }
    public int addCustomer(Customers customers){
        customersList.add(customers);
        return customersList.size();
    }
    public List<Customers> getAllCustomersSortedByName(){
        Collections.sort(customersList);
        return customersList;
    }
    public void emptyArrayList(){
        customersList=new ArrayList<>();
    }
}