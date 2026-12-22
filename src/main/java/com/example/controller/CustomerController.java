package com.example.controller;
import java.util.List;
import com.example.dto.CustomerDTO;
import com.example.model.Customer;
import com.example.service.CustomerService;
import org.springframework.web.bind.annotation.*;
/** API REST de clientes. */
@RestController
@RequestMapping("/customers")
public class CustomerController {
    private final CustomerService service;
    /** Inicializa el controlador.
     * @param service servicio de clientes
     */
    public CustomerController(CustomerService service) { this.service = service; }
    /** Delega el registro de un cliente al servicio.
     * @param input datos recibidos
     * @return cliente devuelto por el servicio
     */
    @PostMapping
    public Customer create(@RequestBody CustomerDTO input) { return service.create(input); }
    /** Delega la búsqueda de un cliente al servicio.
     * @param id identificador buscado
     * @return cliente devuelto por el servicio
     */
    @GetMapping("/{id}")
    public Customer find(@PathVariable Long id) { return service.find(id); }
    /** Solicita la lista de clientes al servicio.
     * @return lista devuelta por el servicio
     */
    @GetMapping
    public List<Customer> list() { return service.list(); }
    /** Solicita la desactivación de un cliente.
     * @param id identificador del cliente
     * @return cliente devuelto por el servicio
     */
    @PatchMapping("/{id}/deactivate")
    public Customer deactivate(@PathVariable Long id) { return service.deactivate(id); }
}
