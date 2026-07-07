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
public class EjerAVL <T extends Comparable<T> > extends ArbolBinarioBusqueda<T>{
    private final int LIMITE_MAXIMO=1; 
    public NodoBinario<T> balancear(NodoBinario<T> nodo){
        int alturaIzq=altura(nodo.hijoIzquierdo);
        int alturaDer=altura(nodo.hijoDerecho);
        int diferencia= alturaIzq-alturaDer;
        if(diferencia> LIMITE_MAXIMO){//desvalase izq
            NodoBinario<T> nodohijo=nodo.hijoIzquierdo;
            alturaIzq=altura(nodohijo.hijoIzquierdo);
            alturaDer=altura(nodohijo.hijoDerecho);
            if(alturaDer>alturaIzq)
            {//rdd
                rotacionDobleDerecha(nodo);
            }
            rotacionSimpleDerecha(nodo);
            
        }else if(diferencia<-LIMITE_MAXIMO){ //Des der
            NodoBinario<T> nodoDer=nodo.hijoDerecho;
            alturaIzq=altura(nodoDer.hijoIzquierdo);
            alturaDer=altura(nodoDer.hijoDerecho);
            if(alturaIzq>alturaDer)
            {//rdd
                rotacionDobleIzquierda(nodo);
            }
            rotacionSimpleIzquierda(nodo);
        }
        return nodo;
    }
    private NodoBinario<T>rotacionSimpleIzquierda (NodoBinario<T> nodo){
        NodoBinario<T> cambio=nodo.hijoDerecho;
        nodo.hijoDerecho= cambio.hijoIzquierdo;
         cambio.hijoIzquierdo=nodo;
        return cambio;
    }
    private NodoBinario<T>rotacionSimpleDerecha (NodoBinario<T> nodo){
        NodoBinario<T> cambio=nodo.hijoIzquierdo;
        nodo.hijoIzquierdo=cambio.hijoDerecho;
        cambio.hijoDerecho=nodo;
        return cambio;
    }
    private NodoBinario<T>rotacionDobleDerecha (NodoBinario<T> nodo){
        nodo.hijoIzquierdo= rotacionSimpleIzquierda(nodo.hijoIzquierdo);
        return rotacionSimpleDerecha(nodo);
    }
    private NodoBinario<T>rotacionDobleIzquierda (NodoBinario<T> nodo){
        nodo.hijoDerecho= rotacionSimpleDerecha(nodo.hijoDerecho);
        return rotacionSimpleIzquierda(nodo);
    }
    
    @Override
    public void insertar(T dato){
        if(dato==null){
            throw new IllegalArgumentException("no se permiten datos nulos");
        }
        insertar(this.raiz,dato);
    }
    private NodoBinario<T> insertar( NodoBinario<T> nodo,T dato){
        if(esNodoVacio(nodo)){
            return crearNodo(dato);
        }
        T datoActual= nodo.dato;
        if(dato.compareTo(datoActual)<0){
            nodo.hijoIzquierdo=insertar(nodo.hijoIzquierdo,dato);
            balancear(nodo);
            
        }else if(dato.compareTo(datoActual)> 0){
            nodo.hijoDerecho=insertar(nodo.hijoDerecho,dato);
            balancear(nodo);
        }else{
            throw new IllegalArgumentException("no se permiten datos repetidos");
        }
        return nodo;
      }
 
  }
