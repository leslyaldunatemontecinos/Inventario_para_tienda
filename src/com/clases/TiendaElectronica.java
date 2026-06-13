
package com.clases;

import java.util.ArrayList;

public class TiendaElectronica {

    private ArrayList<ProductoElectrodomestico> listaDeProductos;

    public TiendaElectronica() {
        listaDeProductos = new ArrayList<>();
    }

    public void agregarProducto(ProductoElectrodomestico producto) {
        listaDeProductos.add(producto);
    }

    public void mostrarProductos() {
        for (ProductoElectrodomestico producto : listaDeProductos) {
            producto.mostrarInformacion();
        }
    }

    public ProductoElectrodomestico buscarProducto(String nombre) {
        for (ProductoElectrodomestico producto : listaDeProductos) {
            if (producto.getNombre().equalsIgnoreCase(nombre)) {
                return producto;
            }
        }
        return null;
    }

    public void realizarVenta(String nombreProducto) {
        ProductoElectrodomestico producto = buscarProducto(nombreProducto);

        if (producto == null) {
            System.out.println("Producto no encontrado");
            return;
        }
        if (producto.getCantidadDisponible() > 0) {
            producto.setCantidadDisponible(
                    producto.getCantidadDisponible() - 1);

            System.out.println("Venta realizada de: " + producto.getNombre());

        } else {

            System.out.println("Producto agotado");
        }
    }
}
