package com.yercosaco.bioplantas;


public class Jugador {

    String nombre;

    int monedas;

    int puntos;


    public Jugador(String nombre){

        this.nombre = nombre;

        monedas = 20;

        puntos = 0;

    }


    public void ganarMonedas(int cantidad){

        monedas += cantidad;

    }


    public boolean gastarMonedas(int cantidad){

        if(monedas >= cantidad){

            monedas -= cantidad;

            return true;

        }

        return false;

    }


    public void ganarPuntos(int cantidad){

        puntos += cantidad;

    }


    public void mostrar(){

        System.out.println(
        "Jugador: " + nombre +
        " Monedas: " + monedas +
        " Puntos: " + puntos
        );

    }

}