package edu.icet.repository;

import edu.icet.model.Customer;

import java.util.List;

public interface CustomerRepository {
    boolean addCustomer(Customer customer);
    List<Customer> getAll();
    boolean updateCustomer(Customer customer);
    boolean deleteCustomer(String id);
    boolean existsById(String id);
}