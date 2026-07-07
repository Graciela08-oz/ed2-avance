/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.arboles;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

/**
 *
 * @author ERIKA GRACIELA
 */
public class EjerArbolB<T extends Comparable<T>>extends ArbolB<T> {
     @Override
     public T buscar(T dato){
        if(esArbolVacio()) throw new IllegalArgumentException("no existe ");
        NodoMvias<T> nodo=this.raiz;
        do{
            boolean cambio=false;
            for (int i = 0; i <nodo.nroDeDatosNoVacios() && !cambio; i++) {
                T datoNodo=nodo.getDato(i);
                if(dato.compareTo(datoNodo)==0){
                    return datoNodo;
                }
                if(dato.compareTo(datoNodo)<0){
                   nodo=nodo.getHijo(i);
                   cambio=true;
                }
                
            }
            if(!cambio){
                nodo=nodo.getHijo(nodo.nroDeDatosNoVacios());
            }
            
        }while(!NodoMvias.esNodoVacio(nodo)) ;  
            
            
     return null;
     }
     //devolver predesesor 
     @Override
     public T obtenerPredecesorInOrden(NodoMvias<T>nodo,int pos)
    {
        NodoMvias<T> nodoAux=nodo.getHijo(pos);
        while(!esNodoVacio(nodoAux.getHijo(nodoAux.nroDeDatosNoVacios())))
        {
            nodoAux=nodoAux.getHijo(nodoAux.nroDeDatosNoVacios());
        }
        return nodoAux.getDato(nodoAux.nroDeDatosNoVacios()-1);
    }
    //devolver el susesorInOrden
     @Override
    public T obtenerelSucesorInOrden(NodoMvias<T>nodo,int pos)
    {
        NodoMvias<T> nodoAux=nodo.getHijo(pos+1);
        while(!esNodoVacio(nodoAux.getHijo(0)))
        {
            nodoAux=nodoAux.getHijo(0);
        }
        return nodoAux.getDato(0);
                
    } 
    private NodoMvias<T> obterNodoDelPredecesor(NodoMvias<T> nodo,Stack<NodoMvias<T>> pila) {
       while(!nodo.esHoja()){
           pila.push(nodo);
           int posDerecha=nodo.nroDeDatosNoVacios();
           nodo=nodo.getHijo(posDerecha);
       }
       return nodo;
    }
    
    //contarr nodos Apatir de un nivel
    public int contarNodosNivel(int nivel){
        return contarNodosNivel(this.raiz,0,nivel);
        
    }
    private int  contarNodosNivel(NodoMvias<T> nodo,int nivelActual,int nivel){
            if(NodoMvias.esNodoVacio(nodo)){
                return 0;
            }
            int contar=0;
            if(nodo.estanDatosLLenos() && nivelActual>= nivel){
                contar++;
            }
            for (int i = 0; i <=nodo.nroDeDatosNoVacios(); i++){
                contar+=contarNodosNivel(nodo.getHijo(i), nivelActual+1,nivel);
            }
            
        
            return contar;
    }

}
