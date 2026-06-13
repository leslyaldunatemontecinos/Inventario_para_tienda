package com.clases;

public class Televisor extends ProductoElectrodomestico {

    private int tamanoPantalla;
    private String resolucion;

    public Televisor(String nombre,
            double precio,
            int cantidadDisponible,
            int tamanoPantalla,
            String resolucion) {

        super(nombre, precio, cantidadDisponible);
        this.tamanoPantalla = tamanoPantalla;
        this.resolucion = resolucion;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Tamano pantalla: " + tamanoPantalla + " pulg");
        System.out.println("Resolucion: " + this.resolucion + "\n");
        System.out.println("---------------------");
    }
}
