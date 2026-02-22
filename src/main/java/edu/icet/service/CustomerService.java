package edu.icet.service;

import edu.icet.model.Customer;
import java.util.List;

public interface CustomerService {
    boolean addCustomer(Customer customer);
    List<Customer> getAll();
    boolean updateCustomer(Customer customer);
    boolean deleteCustomer(String id);
}