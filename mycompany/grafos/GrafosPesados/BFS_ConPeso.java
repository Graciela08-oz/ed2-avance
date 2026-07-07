/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.grafos.GrafosPesados;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

/**
 *
 * @author ERIKA GRACIELA
 * @param <T>
 */
public class BFS_ConPeso<T extends Comparable<T>> extends RecorridoGrafoPesado<T> {
    public BFS_ConPeso(GrafoPesado<T> unGrafo,T verticeInicial){
        super(unGrafo,verticeInicial);
    }
    
    @Override
    public void ejecutarRecorrido(T verticeInicial){
        super.elGrafo.validarVertice(verticeInicial);
        int posVertice=elGrafo.getPosicionDeVertice(verticeInicial);
        
        Queue<Integer> colaDeVertice= new LinkedList<>();
        colaDeVertice.offer((Integer)verticeInicial);
        marcados.marcarVertices(posVertice);
        
        do{
            int posVerticeEnProceso=colaDeVertice.poll();
            T verticeAProcesar=elGrafo.getVericePorPosicion(posVerticeEnProceso);
            recorridos.add(verticeAProcesar);
            Iterable<T> adyacentesDelVericeAProcesar=elGrafo.getAdyacentesDeVertice(verticeAProcesar);
            
            for (T vertice:adyacentesDelVericeAProcesar) {
               int posVerticef=elGrafo.getPosicionDeVertice(vertice);
                if(!marcados.estaVerticeMarcado(posVerticef))
                {
                    colaDeVertice.offer(posVerticef);
                    marcados.marcarVertices(posVerticef);
                }
                
                
            }
            
        }while(!colaDeVertice.isEmpty());
            
        
        
    }
}
