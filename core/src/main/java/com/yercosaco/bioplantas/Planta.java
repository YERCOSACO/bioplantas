package com.yercosaco.bioplantas;

public class Planta {

    String nombre;
    String categoria;
    int precio;
    int produccion;


    public Planta(String nombre, String categoria, int precio, int produccion){

        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.produccion = produccion;

    }


    public String getNombre(){

        return nombre;

    }


    public int getPrecio(){

        return precio;

    }


    public int getProduccion(){

        return produccion;

    }

}
