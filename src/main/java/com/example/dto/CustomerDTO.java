package com.example.dto;
/** Datos de entrada para registrar un cliente. */
public class CustomerDTO {
    private String name;
    private String email;
    /** Constructor para deserialización. */
    public CustomerDTO() {}
    /** Crea los datos de entrada.
     * @param name nombre del cliente
     * @param email correo del cliente
     */
    public CustomerDTO(String name, String email) { this.name = name; this.email = email; }
    /** Obtiene el nombre.
     * @return nombre recibido
     */
    public String getName() { return name; }
    /** Obtiene el correo.
     * @return correo recibido
     */
    public String getEmail() { return email; }
    /** Asigna el nombre.
     * @param name nuevo nombre
     */
    public void setName(String name) { this.name = name; }
    /** Asigna el correo.
     * @param email nuevo correo
     */
    public void setEmail(String email) { this.email = email; }
}
