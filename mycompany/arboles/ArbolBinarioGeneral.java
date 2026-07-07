/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.arboles;

/**
 *
 * @author ERIKA GRACIELA
 * @param <T>
 */
public abstract class ArbolBinarioGeneral <T>{
      protected  static class NodoBinario<T> {
        T dato;
       NodoBinario<T> hijoIzquierdo;
       NodoBinario<T> hijoDerecho;

        public NodoBinario(T unDato){

            dato=unDato;
        }
    }
    protected NodoBinario<T> raiz;
    protected  NodoBinario<T> NODO_VACIO=null;

    protected boolean esNodoVacio(NodoBinario<T> elNodo){
        return elNodo==NODO_VACIO;
    }
    //-----------AUXILIAR CREAR NODO---------------------------
    protected NodoBinario<T> crearNodo(T dato)
    {
        return new NodoBinario<>(dato);
    }
    protected  boolean esHoja(NodoBinario<T> nodoEnTurno){
        return( esNodoVacio(nodoEnTurno.hijoIzquierdo) 
                &&  esNodoVacio(nodoEnTurno.hijoDerecho));
    }

    //-----------------------metodo insertar ----------------------------
   public  abstract void imprimir();

}

