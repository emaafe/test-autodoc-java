package com.example;
import com.example.model.Customer;
import com.example.model.CustomerStatus;
import com.example.util.CustomerValidator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class CustomerServiceTest {
    @Test void customerCanBeDeactivated() {
        Customer customer = new Customer("Ana", "ana@example.com");
        assertEquals(CustomerStatus.ACTIVE, customer.getStatus());
        customer.deactivate();
        assertEquals(CustomerStatus.INACTIVE, customer.getStatus());
    }
    @Test void rejectsBlankText() {
        assertThrows(IllegalArgumentException.class, () -> CustomerValidator.requireText(" "));
    }
}
