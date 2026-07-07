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
public class ArbolAVL<T extends Comparable<T>>
        extends ArbolBinarioBusqueda<T> {
    private static final byte LIMITE_MAXIMO=1;
    //__________INSERTAR______
    
    @Override
   public void insertar(T dato)
   {
       if(dato==null)
       {
           throw new IllegalArgumentException("No se puede insertar datos nulos");
       }
       super.raiz=this.insertar(super.raiz,dato);
   }
    
   private NodoBinario<T> insertar(NodoBinario<T> nodo ,T dato){
       if(super.esNodoVacio(nodo)) {
           return crearNodo(dato);
       }
       T datoDelNodoActual=nodo.dato;
       if(dato.compareTo(datoDelNodoActual)<0){
           nodo.hijoIzquierdo=insertar(nodo.hijoIzquierdo,dato);
           return balancear(nodo);
       }else if(dato.compareTo(datoDelNodoActual)>0){
           nodo.hijoDerecho=insertar(nodo.hijoDerecho,dato);
           return balancear(nodo);
       }
       else{
        throw new IllegalArgumentException("El arbol no permite datos repetidos");
       }
   }
   //_____________________BALANCEAR_____________________________________________
   private NodoBinario<T> balancear(NodoBinario<T>nodo)
   {
       int alturaIzq=altura(nodo.hijoIzquierdo);
       int alturaDer=altura(nodo.hijoDerecho);
       
       int diferencia= alturaIzq-alturaDer;
       if(diferencia>LIMITE_MAXIMO)  {//desvalance por la izquierda
           
                NodoBinario<T> hijoIzq=nodo.hijoIzquierdo;
                int alturaHI=altura(hijoIzq.hijoIzquierdo);
                int alturaHD=altura(hijoIzq.hijoDerecho);
                //ROTACION DOBLE
                if(alturaHD>alturaHI) {
                    return rotacionDobleDerecha(nodo);//metodo ins
                }
                return rotacionSimpleDerecha(nodo);  
       } 
       else if(diferencia < -LIMITE_MAXIMO)  {//desblance por la derecha
                NodoBinario<T>hijoDer=nodo.hijoDerecho;
                int alturaHI=altura(hijoDer.hijoIzquierdo);
                 int alturaHD=altura(hijoDer.hijoDerecho);
                 //ROTACION DOBLE
                 if(alturaHI>alturaHD){
                  return rotacionDobleIzquierda(nodo);
                 }
                 return rotacionSimpleIzquierda(nodo);
            
       }  
       return nodo;
   }
   //_____________ROTACIONES 
   private NodoBinario<T> rotacionSimpleDerecha(NodoBinario<T> nodo)
{
    NodoBinario<T> aux = nodo.hijoIzquierdo;
    nodo.hijoIzquierdo = aux.hijoDerecho;
    aux.hijoDerecho = nodo;

    return aux;
}
   private NodoBinario<T> rotacionSimpleIzquierda(NodoBinario<T> nodo)
{
    NodoBinario<T> aux = nodo.hijoDerecho;
    nodo.hijoDerecho = aux.hijoIzquierdo;
    aux.hijoIzquierdo = nodo;

    return aux;
}
   private NodoBinario<T> rotacionDobleDerecha(NodoBinario<T> nodo)
{
    nodo.hijoIzquierdo = rotacionSimpleIzquierda(nodo.hijoIzquierdo);
    return rotacionSimpleDerecha(nodo);
}
   private NodoBinario<T> rotacionDobleIzquierda(NodoBinario<T> nodo)
{
    nodo.hijoDerecho =  rotacionSimpleDerecha(nodo.hijoDerecho);
    return rotacionSimpleIzquierda(nodo);
}
   //___PRACTICA  DE AVL_________
 // eliminar recursivo
    @Override
public  void eliminar(T dato)
{

   super.raiz=eliminar(super.raiz,dato);
}
private NodoBinario<T> eliminar(NodoBinario<T> nodo,T dato)
{
    if(esNodoVacio(nodo))
    {
        throw new IllegalArgumentException("el dato no existe");
    }
    T datoNodo=nodo.dato;
    if(dato.compareTo(datoNodo)<0)
    {
        NodoBinario<T> supNuevoHIzq= eliminar(nodo.hijoIzquierdo,dato);
        nodo.hijoIzquierdo=supNuevoHIzq;
        return balancear(nodo);
    }
    if(dato.compareTo(datoNodo)>0)
    {
        NodoBinario<T> supNuevoDer=eliminar(nodo.hijoDerecho,dato);
        nodo.hijoDerecho=supNuevoDer;
        return balancear(nodo);
    }
    //caso 1  si el nodo es hoja
    if(esHoja(nodo))
    {
      return   null;
    }
    //caso 2  el nodo tiene un solo hijo
    if(!esNodoVacio(nodo.hijoIzquierdo)&&!esNodoVacio(nodo.hijoDerecho))
    {
        return balancear(nodo.hijoDerecho);
    }
    if(!esNodoVacio(nodo.hijoDerecho)&& esNodoVacio(nodo.hijoIzquierdo))
    {
        return balancear(nodo.hijoIzquierdo);
    }
    //caso 3 tenga dos hijos 
    T datoRemplazo= obtenerDatoSucesorInOrden(nodo.hijoDerecho);
    NodoBinario<T>supNuevoHDer=eliminar(nodo.hijoDerecho,datoRemplazo);
    nodo.hijoDerecho=supNuevoHDer=supNuevoHDer;
    return balancear(nodo);
}
private T obtenerDatoSucesorInOrden(NodoBinario<T> nodo)
{
    while(!esNodoVacio(nodo.hijoIzquierdo))
    {
        nodo=nodo.hijoIzquierdo;
    }
    return nodo.dato;
}

// buscar 

//recorridos 
   
  public T buscar(T dato)
  {
     if(dato==null)
     {
         throw new IllegalArgumentException("el dato no es valido");
     }
     NodoBinario<T> nodo=this.raiz;
     while(!esNodoVacio(nodo))
     {
         if(dato.compareTo(nodo.dato)==0)
         {
            return nodo.dato; 
         }
         if(dato.compareTo(nodo.dato)<0)
         {
             nodo= nodo.hijoIzquierdo;
         }
         else
         {
             nodo=nodo.hijoDerecho;
         }
         
     }
     return null;
  }
  //---recoridos  InOrden-----
    @Override
  public List<T> recorridoEnInOrden()
  {
      List<T> recorrido=new ArrayList<>();
      recorridoEnInOrden(this.raiz,recorrido);
      return recorrido;
  }
  private void recorridoEnInOrden(NodoBinario<T>nodo,List<T> lista)
  {
      if(esNodoVacio(nodo))
      {
         return;
      }
      recorridoEnInOrden(nodo.hijoIzquierdo,lista);
      lista.add(nodo.dato);
      recorridoEnInOrden(nodo.hijoDerecho, lista);
      
  }
  //-------recorido en PreOrden--
    @Override
  public List<T> recorridoEnPreOrden()
  {
     List<T> recorrido=new ArrayList<>();
     recorridoEnPreOrden(this.raiz,recorrido);
     return recorrido;
     
  }
  private void recorridoEnPreOrden(NodoBinario<T>nodo,List<T> lista)
  {
      if(esNodoVacio(nodo))
      {
          return ;
      }
      lista.add(nodo.dato);
      recorridoEnPreOrden( nodo.hijoIzquierdo, lista);
      recorridoEnPreOrden(nodo.hijoDerecho, lista);
         
  }
  /*public List<T> recorridoEnPostOrden(NodoBinario<T>nodo,List<T> lista)
  {
     List<T> recorrido=new ArrayList<>();
     recorridoEnPostOrden(this.raiz,recorrido);
     return recorrido;  
  }
  private void recorridoEnPostOrden(NodoBinario<T> nodo,List<T> lista)
  {
       if(esNodoVacio(nodo))
      {
          return ;
      }
     recorridoEnPostOrden( nodo.hijoIzquierdo, lista);
      recorridoEnPostOrden(nodo.hijoDerecho, lista);
      lista.add(nodo.dato);
      
  }*/
 }
  
       
   

