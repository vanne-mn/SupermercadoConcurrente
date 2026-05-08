/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Vannesa
 */
public class Producto {

    // Variables
    private String nombre;
    private double precio;
    private int cantidad;
    private int tiempoProcesamiento;

    // Constructor
    public Producto(String nombre, double precio,
            int cantidad, int tiempoProcesamiento) {

        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
        this.tiempoProcesamiento = tiempoProcesamiento;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public int getTiempoProcesamiento() {
        return tiempoProcesamiento;
    }

    // Calcular subtotal
    public double getSubtotal() {

        return precio * cantidad;
    }
}