
package com;

import com.clases.ComputadoraPortatil;
import com.clases.Televisor;
import com.clases.TiendaElectronica;

public class Aplicacion {
    public static void main(String[] args) {

        TiendaElectronica tienda = new TiendaElectronica();

        Televisor tv1 = new Televisor(
                "Samsung QLED",
                850000,
                3,
                55,
                "4k");

        ComputadoraPortatil pc1 = new ComputadoraPortatil(
                "Laptop Gamer",
                1500000,
                2,
                "Asus",
                16,
                "AS1267");

        tienda.agregarProducto(tv1);
        tienda.agregarProducto(pc1);

        System.out.println("--- Inventario Inicial ---");
        tienda.mostrarProductos();

        System.out.println("\n--- Realizando Venta de televisor ---");
        tienda.realizarVenta("Samsung QLED");
        tienda.realizarVenta("Sony KD");

        System.out.println("\n--- Inventario Actualizado ---");
        tienda.mostrarProductos();
    }

}
