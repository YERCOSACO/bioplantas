package com.yercosaco.bioplantas;


public class Tienda {


    public boolean comprar(Jugador jugador, Planta planta){


        if(jugador.gastarMonedas(planta.getPrecio())){


            jugador.puntos += 10;

            return true;


        }


        return false;


    }


}
