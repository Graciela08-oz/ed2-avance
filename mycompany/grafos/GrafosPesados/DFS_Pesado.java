/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.grafos.GrafosPesados;

import java.util.ArrayList;
import java.util.Stack;

/**
 *
 * @author ERIKA GRACIELA
 * @param <T>
 */
public class DFS_Pesado <T extends Comparable<T>> extends RecorridoGrafoPesado<T>{
    
     public DFS_Pesado(GrafoPesado<T> unGrafo,T verticeInicial)
   {
       super(unGrafo,verticeInicial);
   }

     @Override
    public void ejecutarRecorrido(T verticeDePartida){
        Stack<T> pila=new Stack<>();
        int posVertice= elGrafo.getPosicionDeVertice(verticeDePartida);
        marcados.marcarVertices(posVertice);
        pila.push(verticeDePartida);
        while(!pila.isEmpty())
        {
            T verticeActual=pila.pop();
            recorridos.add(verticeActual);
            for (T adyacente:elGrafo.getAdyacentesDeVertice(verticeActual)) {
                int posAdy=elGrafo.getPosicionDeVertice(adyacente);
                if(!marcados.estaVerticeMarcado(posAdy))
                {
                  marcados.marcarVertices(posAdy);
                  pila.push(adyacente);
                }
            }
        }
    }
    
}
