package com.example.util;
/** Validaciones básicas de datos de clientes. */
public final class CustomerValidator {
    private CustomerValidator() {}
    /** Verifica si el texto contiene caracteres distintos de espacios.
     * @param value texto a verificar
     * @return true si el texto no es nulo ni vacío después de trim
     * @example CustomerValidator.hasText("Ana")
     * @notes No valida formatos específicos.
     */
    public static boolean hasText(String value) {
        return value != null && !value.trim().isEmpty();
    }
    /** Rechaza textos nulos o vacíos.
     * @param value texto a verificar
     * @throws IllegalArgumentException si el texto es nulo o vacío después de trim
     * @uses CustomerValidator.hasText
     * @precondition Ninguna.
     * @postcondition El texto contiene caracteres distintos de espacios si retorna normalmente.
     */
    public static void requireText(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Text required");
        }
    }
}
