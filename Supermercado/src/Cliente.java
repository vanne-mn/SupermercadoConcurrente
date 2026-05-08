/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Vannesa
 */
public class Cliente {
  // Variables del cliente
    private String nombre;
    private Producto[] productos;

    // Constructor
    public Cliente(String nombre, Producto[] productos) {

        this.nombre = nombre;
        this.productos = productos;
    }

    // Obtener nombre
    public String getNombre() {
        return nombre;
    }

    // Obtener productos
    public Producto[] getProductos() {
        return productos;
    }   
}
