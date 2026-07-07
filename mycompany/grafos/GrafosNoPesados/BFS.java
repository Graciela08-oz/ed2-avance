/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.grafos.GrafosNoPesados;

import java.util.LinkedList;
import java.util.Queue;

/**
 *
 * @author ERIKA GRACIELA
 * @param <T>
 */

public class BFS<T extends Comparable<T>> extends RecorridoGrafo<T>{

    public BFS(Grafo<T> grafo, T verticeDePartida){
        super(grafo,verticeDePartida);
    }
    
    @Override
    public void ejecutarRecorrido(T verticeInicial) { //implementar
        elGrafo.validarVertice(verticeInicial);
        Queue<T> colaDeVertices = new LinkedList();
        colaDeVertices.add(verticeInicial);
        int posDeVertice = elGrafo.getPosicionDelVertice(verticeInicial);
        marcados.marcarVertices(posDeVertice);
        do{
            T verticeEnTurno = colaDeVertices.poll();
            recorrido.add(verticeEnTurno);
            Iterable<T> adysDelVerticeEnTurno = elGrafo.getAdyacentesDeVertice(verticeEnTurno);
            for (T adyacente : adysDelVerticeEnTurno) {
                int posDelAdyacente = elGrafo.getPosicionDelVertice(adyacente);
                if (marcados.estaVerticeMarcado(posDeVertice)) {
                    colaDeVertices.offer(adyacente);
                    marcados.marcarVertices(posDelAdyacente);
                }
            }
        } while(!colaDeVertices.isEmpty());
    }
    
    
    
}
