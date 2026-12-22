package com.example;


/**
Servicio que proporciona operaciones matemáticas y validaciones numéricas.
 *
@author Emanuel Fernandez
@since 1.0.0
 */
public class TestService {


    /**
Retorna el doble del valor recibido.
     *
@param a valor de entrada
@return el doble del valor ingresado
     */
    public int doubleValue(int a) {
        return a * 2;
    }


    /**
Calcula la suma de dos números enteros.
     *
@param a primer número
@param b segundo número
@return suma de los números recibidos
@example sum(5, 3) retorna 8.
@since 1.0.0
     */
    public int sum(int a, int b) {
        return a + b;
    }


    /**
Calcula la suma de tres números enteros.
     *
@param a primer número
@param b segundo número
@param c tercer número
@return suma de los tres números recibidos
@example sum(2, 3, 4) retorna 9.
@since 1.0.0
     */
    public int sum(int a, int b, int c) {
        return a + b + c;
    }


    /**
Divide dos números y retorna el resultado decimal.
     *
@param dividend dividendo de la operación
@param divisor divisor de la operación
@return resultado decimal de la división
@throws IllegalArgumentException si el divisor es cero
@purpose Realizar una división evitando divisiones por cero.
@inputs Dividendo y divisor.
@outputs Resultado de tipo double.
@precondition El divisor debe ser distinto de cero.
@businessRule No se permiten divisiones por cero.
@requirements REQ-001: validar el divisor antes de realizar la operación.
@example divide(10, 4) retorna 2.5.
@ticket TEST-001
@since 1.0.0
     */
    public double divide(int dividend, int divisor) {
        if (divisor == 0) {
            throw new IllegalArgumentException("El divisor no puede ser cero");
        }


        return (double) dividend / divisor;
    }


    /**
Determina si un número entero es positivo.
     *
@param value número que se desea evaluar
@return true si el número es mayor que cero, false en caso contrario
@example isPositive(5) retorna true.
@notes El cero no se considera positivo.
     */
    public boolean isPositive(int value) {
        return value > 0;
    }


    /**
Calcula un resultado fijo mediante operaciones de suma y duplicación.
     *
@return resultado de sumar 10 y 5, y duplicar posteriormente el valor
@uses sum(int, int)
@uses doubleValue(int)
@postcondition El resultado es igual a 30.
@example calculateTotal() retorna 30.
@ticket TEST-002
     */
    public int calculateTotal() {
        return doubleValue(sum(10, 5));
    }


    /**
Ejecuta una validación interna y retorna un mensaje de confirmación.
     *
@return mensaje que indica que la validación fue exitosa
@uses validate()
@example process() retorna "OK".
     */
    public String process() {
        validate();
        return "OK";
    }


/**
     * Verifica que el número 10 sea positivo mediante el método isPositive.
     *
     * @throws IllegalStateException si isPositive(10) retorna false
     */
    private void validate() {
        if (!isPositive(10)) {
            throw new IllegalStateException("Valor inválido");
        }
    }


    /**
Imprime el mensaje recibido en la salida estándar.
     *
@param message mensaje que se desea imprimir
@sideEffects Escribe el mensaje en la salida estándar del sistema.
@example printMessage("Hola");
     */
    public void printMessage(String message) {
        System.out.println(message);
    }


    /**
Retorna el triple del valor recibido.
     *
@param value valor de entrada
@return el triple del valor ingresado
@deprecated Utilizar multiply(int, int) con un factor igual a 3.
@since 1.0.0
     */
    @Deprecated
    public int tripleValue(int value) {
        return value * 3;
    }


    /**
Multiplica dos números enteros.
     *
@param value valor que se desea multiplicar
@param factor factor de multiplicación
@return producto de los números recibidos
@example multiply(5, 3) retorna 15.
@since 1.1.0
     */
    public int multiply(int value, int factor) {
        return value * factor;
    }
}








