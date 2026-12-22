package com.example.model;
import jakarta.persistence.*;
/** Entidad que representa un cliente registrado. */
@Entity
public class Customer {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    @Enumerated(EnumType.STRING)
    private CustomerStatus status;
    protected Customer() {}
    /** Crea un cliente activo.
     * @param name nombre del cliente
     * @param email correo del cliente
     */
    public Customer(String name, String email) {
        this.name = name;
        this.email = email;
        this.status = CustomerStatus.ACTIVE;
    }
    /** Obtiene el identificador.
     * @return identificador del cliente
     */
    public Long getId() { return id; }
    /** Obtiene el nombre.
     * @return nombre del cliente
     */
    public String getName() { return name; }
    /** Obtiene el correo.
     * @return correo del cliente
     */
    public String getEmail() { return email; }
    /** Obtiene el estado.
     * @return estado del cliente
     */
    public CustomerStatus getStatus() { return status; }
    /** Cambia el estado del cliente a inactivo.
     * @sideEffects Modifica el estado de la entidad.
     */
    public void deactivate() {
        this.status = CustomerStatus.INACTIVE;
    }
}
