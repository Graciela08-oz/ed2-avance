/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.grafos.GrafosNoPesados;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ERIKA GRACIELA
 */
public class ControlMarcados {
    private List<Boolean>marcados;
    public ControlMarcados( int nroVertices) {
        if(nroVertices<=0)
        {
            throw new IllegalArgumentException("cantidad de los verticees debe ser mayor a cero");
        }
        marcados=new ArrayList<>();
        for (int i = 0; i < nroVertices ; i++) {
            marcados.add(false); //llenamos
        }
    }
    public void marcarVertices(int posVertices)  {
        marcados.set(posVertices,true);
        
    }
    public void desmarcadosVertices(int posVertices) {
        marcados.set(posVertices,false);
        
    }
    public void desmarcarTodosLoVertices() {
        for (int i = 0; i < marcados.size(); i++) {
            marcados.set(i,false);
        }
        
    }
    public boolean estaVerticeMarcado(int posVerice)   {
        return marcados.get(posVerice);
    }
     public boolean estanTodosLosVerticesMarcados()       
    {
        return !marcados.contains(false);
    }
    
    
}
