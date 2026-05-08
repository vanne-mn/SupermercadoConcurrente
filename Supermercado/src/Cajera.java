/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Vannesa
 */
public class Cajera extends Thread {

    // Variables
    private String nombre;
    private Cliente cliente;
    private long tiempoInicial;

    // Contador de facturas
    private static int contadorFactura = 1000;

    // Constructor
    public Cajera(String nombre, Cliente cliente, long tiempoInicial) {

        this.nombre = nombre;
        this.cliente = cliente;
        this.tiempoInicial = tiempoInicial;
    }

    // Método principal
    @Override
    public void run() {

        double subtotalCompra = 0;

        // Generar número factura
        int numeroFactura = contadorFactura++;

        System.out.println("\n====================================");
        System.out.println("      SUPERMERCADO JAVA");
        System.out.println("====================================");

        System.out.println("FACTURA No: " + numeroFactura);
        System.out.println("CAJERA: " + nombre);
        System.out.println("CLIENTE: " + cliente.getNombre());

        System.out.println("====================================");

        // Recorrer productos
        for (int i = 0; i < cliente.getProductos().length; i++) {

            Producto producto = cliente.getProductos()[i];

            try {

                Thread.sleep(producto.getTiempoProcesamiento() * 1000);

            } catch (InterruptedException e) {

                e.printStackTrace();
            }

            // Calcular subtotal producto
            double subtotalProducto = producto.getSubtotal();

            // Acumular subtotal compra
            subtotalCompra += subtotalProducto;

            // Mostrar producto
            System.out.println("\nProducto: "
                    + producto.getNombre());

            System.out.println("Cantidad: "
                    + producto.getCantidad());

            System.out.println("Precio unidad: $"
                    + producto.getPrecio());

            System.out.println("Subtotal producto: $"
                    + subtotalProducto);

            System.out.println("Tiempo procesamiento: "
                    + producto.getTiempoProcesamiento()
                    + " segundos");
        }

        // Calcular IVA
        double iva = subtotalCompra * 0.19;

        // Total final
        double totalFinal = subtotalCompra + iva;

        // Mostrar resumen
        System.out.println("\n------------------------------------");

        System.out.println("SUBTOTAL: $" + subtotalCompra);

        System.out.println("IVA (19%): $" + iva);

        System.out.println("TOTAL FINAL: $" + totalFinal);

        System.out.println("TIEMPO TOTAL: "
                + ((System.currentTimeMillis() - tiempoInicial) / 1000)
                + " segundos");

        System.out.println("====================================");
        System.out.println(" Gracias por su compra ");
        System.out.println("====================================");
    }
}