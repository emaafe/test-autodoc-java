package com.example.service;
import java.util.List;
import com.example.model.Customer;
import com.example.dto.CustomerDTO;
import com.example.repository.CustomerRepository;
import com.example.exception.CustomerNotFoundException;
import com.example.util.CustomerValidator;
import org.springframework.stereotype.Service;
/** Implementación de las operaciones de clientes. */
@Service
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository repository;
    /** Inicializa el servicio.
     * @param repository repositorio de clientes
     */
    public CustomerServiceImpl(CustomerRepository repository) { this.repository = repository; }
    /** Valida los datos y delega el guardado de un nuevo cliente al repositorio.
     * @param input datos del cliente
     * @return cliente devuelto por el repositorio al guardarlo
     * @purpose Registrar clientes.
     * @inputs Nombre y correo.
     * @outputs Cliente guardado.
     * @requirements Datos no vacíos.
     * @businessRule Los clientes nuevos se crean activos.
     * @ticket DEMO-1
     * @since 1.0.0
     * @author AutoDoc Demo
     */
    @Override
    public Customer create(CustomerDTO input) {
        CustomerValidator.requireText(input.getName());
        CustomerValidator.requireText(input.getEmail());
        return repository.save(new Customer(input.getName(), input.getEmail()));
    }
    /** Busca un cliente por identificador.
     * @param id identificador buscado
     * @return cliente encontrado
     * @throws CustomerNotFoundException si el repositorio no encuentra el cliente
     */
    @Override
    public Customer find(Long id) {
        return repository.findById(id).orElseThrow(() -> new CustomerNotFoundException(id));
    }
    /** Solicita todos los clientes al repositorio.
     * @return lista devuelta por el repositorio
     */
    @Override
    public List<Customer> list() {
        return repository.findAll();
    }
    /** Busca un cliente, lo desactiva y guarda el resultado.
     * @param id identificador del cliente
     * @return cliente devuelto por el repositorio al guardarlo
     */
    @Override
    public Customer deactivate(Long id) {
        Customer customer = find(id);
        customer.deactivate();
        return repository.save(customer);
    }
}








