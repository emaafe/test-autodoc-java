package com.example.service;
import java.util.List;
import com.example.model.Customer;
import com.example.dto.CustomerDTO;
/** Contrato de operaciones de clientes. */
public interface CustomerService {
    Customer create(CustomerDTO input);
    Customer find(Long id);
    List<Customer> list();
    Customer deactivate(Long id);
}
