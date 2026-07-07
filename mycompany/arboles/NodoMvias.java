/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.arboles;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ERIKA GRACIELA
 * @param <T>
 */
public class NodoMvias <T>{
    public List<T> listaDeDatos;
    public List<NodoMvias<T>> listaDeHijos;
    
    public NodoMvias(int  orden)
    {
       this.listaDeDatos=new ArrayList<>();
       this.listaDeHijos=new ArrayList<>();
        for (int i = 0; i < orden; i++) {
            this.listaDeDatos.add((T)NodoMvias.nodoVacio());
            this.listaDeHijos.add(NodoMvias.nodoVacio());  
        }
        this.listaDeHijos.add(NodoMvias.nodoVacio());
         
    }
    
    public NodoMvias(int orden ,T primerDato)
    {
        this(orden);
        this.listaDeDatos.set(0,primerDato);
    }
     public static Object datoVacio(){
        return null;
    }
     public static NodoMvias nodoVacio(){
        return null;
    }
      public static boolean esNodoVacio(NodoMvias nodo){
        return nodo == NodoMvias.nodoVacio();
      }
    
    public void setDato(int posicion, T dato){
        this.listaDeDatos.set(posicion, dato);
    }

    public T getDato(int posicion){
        return this.listaDeDatos.get(posicion);
    }
    
    public boolean esDatoVacio(int posicion){
        return this.listaDeDatos.get(posicion) == NodoMvias.datoVacio();
    }
    
    public void setHijo(int posicion, NodoMvias<T> hijo){
        this.listaDeHijos.set(posicion, hijo);
    }
    
    public NodoMvias<T> getHijo(int posicion){
        return this.listaDeHijos.get(posicion);
    }
    
    public boolean esHijoVacio(int posicion){
        return this.listaDeHijos.get(posicion) == NodoMvias.nodoVacio();
    }
            
    public int nroDeDatosNoVacios(){
        int cantidad = 0;
        for (int i = 0; i < this.listaDeDatos.size();i++) {
            if(!this.esDatoVacio(i)){
                cantidad++;
            }
        }
        return cantidad;
    }
    
    public boolean esHoja(){
        for (int i = 0; i < listaDeHijos.size(); i++) {
            if(!this.esHijoVacio(i)){
                return false;
            }          
        }
        return true;
    }

    public boolean estanDatosLLenos() {
        return nroDeDatosNoVacios() == this.listaDeDatos.size();
    }

    
    
    
        
    
}
