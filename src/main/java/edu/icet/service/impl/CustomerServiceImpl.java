package edu.icet.service.impl;

import edu.icet.model.Customer;
import edu.icet.repository.CustomerRepository;
import edu.icet.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    @Override
    public boolean addCustomer(Customer customer) {
        // Optional: prevent duplicates
        if (customerRepository.existsById(customer.getId())) {
            return false;
        }
        return customerRepository.addCustomer(customer);
    }

    @Override
    public List<Customer> getAll() {
        return customerRepository.getAll();
    }

    @Override
    public boolean updateCustomer(Customer customer) {
        if (!customerRepository.existsById(customer.getId())) {
            return false;
        }
        return customerRepository.updateCustomer(customer);
    }

    @Override
    public boolean deleteCustomer(String id) {
        if (!customerRepository.existsById(id)) {
            return false;
        }
        return customerRepository.deleteCustomer(id);
    }
}