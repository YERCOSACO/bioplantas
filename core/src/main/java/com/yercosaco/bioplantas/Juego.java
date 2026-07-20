package com.yercosaco.bioplantas;


public class Juego {


    Jugador jugador;
    Tienda tienda;


    public Juego(){


        jugador = new Jugador("Jugador");
        tienda = new Tienda();


    }



    public void generarMonedas(){


        jugador.ganarMonedas(1);


    }



    public void comprarPlanta(Planta planta){


        boolean comprado = tienda.comprar(jugador, planta);


        if(comprado){

            System.out.println(
            "Planta comprada: " + planta.getNombre()
            );

        }else{

            System.out.println(
            "No tienes suficientes monedas"
            );

        }


    }


}

