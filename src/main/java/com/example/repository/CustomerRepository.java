package com.example.repository;
import com.example.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
/** Repositorio de persistencia de clientes. */
@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {}
