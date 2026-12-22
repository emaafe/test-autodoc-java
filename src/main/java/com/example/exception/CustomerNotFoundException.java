package com.example.exception;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
/** Excepción para clientes inexistentes. */
@ResponseStatus(HttpStatus.NOT_FOUND)
public class CustomerNotFoundException extends RuntimeException {
    /** Construye la excepción con el identificador buscado.
     * @param id identificador buscado
     */
    public CustomerNotFoundException(Long id) { super("Customer not found: " + id); }
}
