/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Vannesa
 */
public class Main {

    public static void main(String[] args) {

        // Productos cliente 1
        Producto[] productosCliente1 = {

            new Producto("Arroz", 5000, 2, 2),
            new Producto("Leche", 3500, 1, 1),
            new Producto("Pan", 2000, 3, 2)
        };

        // Productos cliente 2
        Producto[] productosCliente2 = {

            new Producto("Huevos", 12000, 1, 3),
            new Producto("Queso", 8000, 2, 2)
        };

        // Productos cliente 3
        Producto[] productosCliente3 = {

            new Producto("Gaseosa", 4000, 2, 1),
            new Producto("Papas", 3000, 4, 2)
        };

        // Productos cliente 4
        Producto[] productosCliente4 = {

            new Producto("Chocolate", 2500, 5, 1),
            new Producto("Cafe", 15000, 1, 3)
        };

        // Crear clientes
        Cliente cliente1 = new Cliente("Carlos", productosCliente1);
        Cliente cliente2 = new Cliente("Ana", productosCliente2);
        Cliente cliente3 = new Cliente("Pedro", productosCliente3);
        Cliente cliente4 = new Cliente("Camila", productosCliente4);

        // Tiempo inicial
        long tiempoInicial = System.currentTimeMillis();

        // Crear cajeras
        Cajera cajera1 = new Cajera("Laura", cliente1, tiempoInicial);
        Cajera cajera2 = new Cajera("Sofia", cliente2, tiempoInicial);
        Cajera cajera3 = new Cajera("Maria", cliente3, tiempoInicial);
        Cajera cajera4 = new Cajera("Luisa", cliente4, tiempoInicial);

        // Iniciar hilos
        cajera1.start();
        cajera2.start();
        cajera3.start();
        cajera4.start();
    }
}
