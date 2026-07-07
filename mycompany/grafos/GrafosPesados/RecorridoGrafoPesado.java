/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.grafos.GrafosPesados;

import com.mycompany.grafos.GrafosNoPesados.ControlMarcados;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ERIKA GRACIELA
 * @param <T>
 */
public abstract class RecorridoGrafoPesado <T extends Comparable<T>> {
    protected GrafoPesado<T> elGrafo;
    protected ControlMarcados marcados;
    protected List<T> recorridos;
    
    public RecorridoGrafoPesado(GrafoPesado<T> unGrafo,T verticeInicial){
      elGrafo=unGrafo;
      marcados= new ControlMarcados(unGrafo.cantidadDeVertice());
      recorridos= new ArrayList<>();
      ejecutarRecorrido(verticeInicial);
   
    }
    public abstract  void ejecutarRecorrido(T verticeInicial);
    public List<T> getRecorrido(){return recorridos;}
    
    public boolean seVisitoElVertice(T vertice)
    {
        elGrafo.validarVertice(vertice);
        int posDelVertice=elGrafo.getPosicionDeVertice(vertice);
        return  marcados.estaVerticeMarcado(posDelVertice);
    }
    public boolean seVisitoTodosLosVertices(){ 
        return marcados.estanTodosLosVerticesMarcados();}
    
    
    
}
