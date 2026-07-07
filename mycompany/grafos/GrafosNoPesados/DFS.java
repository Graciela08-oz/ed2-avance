/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.grafos.GrafosNoPesados;

import java.util.Stack;

/**
 *
 * @author ERIKA GRACIELA
 * @param <T>
 */
public class DFS <T extends Comparable<T>> extends RecorridoGrafo<T>{
   public DFS(Grafo<T> unGrafo,T verticeInicial)
   {
       super(unGrafo,verticeInicial);
   }

    @Override
    public void ejecutarRecorrido(T verticeInicial) {
       elGrafo.validarVertice(verticeInicial); 
       Stack<T> pila= new Stack<>();
       pila.push(verticeInicial);
     
       while(!pila.isEmpty())
       {
         T verticeEnTurno=pila.pop();
         int posEnTurno=elGrafo.getPosicionDelVertice(verticeEnTurno);
         if(!marcados.estaVerticeMarcado(posEnTurno))
         {
             marcados.marcarVertices(posEnTurno);
             recorrido.add(verticeEnTurno);
             for (T adyacente:elGrafo.getAdyacentesDeVertice(verticeEnTurno) ) {
                  int posAy=elGrafo.getPosicionDelVertice(adyacente);
                  if(!marcados.estaVerticeMarcado(posAy)){
                      pila.push(adyacente);
                  }
             }
         }
       }
    }
    
}
