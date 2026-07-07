/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.grafos.GrafosNoPesados;

import java.util.ArrayList;
import java.util.List;


/**
 *
 * 
 * @author ERIKA GRACIELA
 * @param <T>
 */
public abstract class RecorridoGrafo<T extends Comparable<T>> {
    protected Grafo<T> elGrafo;
    protected ControlMarcados marcados;
    protected List<T> recorrido;
    
    public RecorridoGrafo(Grafo<T> unGrafo, T verticeDePartida){
        unGrafo.validarVertice(verticeDePartida);
        this.elGrafo = unGrafo;
        this.marcados = new ControlMarcados(elGrafo.cantidadDeVertices());
        this.recorrido = new ArrayList<>();
        ejecutarRecorrido(verticeDePartida);
    }
    
    public abstract void ejecutarRecorrido(T verticeEnTurno);
    
    public Iterable<T> getRecorrido(){
        return recorrido;
    }
    
    public boolean seVisitoElVertice(T vertice){
        elGrafo.validarVertice(vertice);
        int posDeVertice = elGrafo.getPosicionDelVertice(vertice);
        return marcados.estaVerticeMarcado(posDeVertice);
    }
    
    public boolean seVisitoTodosLosVertices(){
        return marcados.estanTodosLosVerticesMarcados();
    }
}
