/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.arboles;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 *
 * @author ERIKA GRACIELA
 * @param <T>
 */
public class MVias<T extends Comparable<T>> extends ArbolBinarioBusqueda<T>{
   protected static final int ORDEN_MINIMO=3;
   protected static  final int POSICION_INVALIDA=-1;
   
   
   protected NodoMvias<T> raiz;
   protected int orden ;
  
   
   public MVias() {
       this.orden =ORDEN_MINIMO;
   }
   public MVias(int orden)
   {
       if(orden<ORDEN_MINIMO)
       {
           throw new IllegalArgumentException(" oden invalida");
       } 
       this.orden=orden;
    }
   
   @Override
   public void vaciar()
   {
      this.raiz=NodoMvias.nodoVacio(); 
   }
   @Override
   public boolean esArbolVacio(){
       return this.raiz==NodoMvias.nodoVacio();
   }
   @Override
   public  void insertar(T datoInsertar){
        if(datoInsertar == null){
            throw new IllegalArgumentException("No se puede insertar datos nulos!!");
        }
        if(this.esArbolVacio()){// el arbol es vacio  se crea un nodo
           this.raiz = new NodoMvias<>(orden,datoInsertar);
           return;
            
        }
        NodoMvias<T> nodoEnTurno= this.raiz;
        do{  // caso 1 el dato ya existe  
          int pos=this.buscarPosicionDelDatoEnNodo(nodoEnTurno,datoInsertar);  
          if(pos != POSICION_INVALIDA)// ya existe 
          {
              throw new IllegalArgumentException("ya existe ");
          }
          if(nodoEnTurno.esHoja())//caso 2 es una hoja
          {
              if(nodoEnTurno.estanDatosLLenos()) //caso 2.1 es una hoja llena 
              {
                  int posDondeBajar=this.buscarPosicionPorDondeBajar(nodoEnTurno,datoInsertar);
                  NodoMvias<T>nuevoNodo=new NodoMvias<>(this.orden,datoInsertar);
                  nodoEnTurno.setHijo(posDondeBajar, nuevoNodo); //enlasamos los hijos
              }
              else//caso 2.2 es una hoja con espacio
              {
                  this.insertarDatoOrdenadoEnNodo(nodoEnTurno,datoInsertar);
              }
              nodoEnTurno=NodoMvias.nodoVacio(); // nodo qeda vacio 
          }
          else //caso 3 no es hoja  
          {
               int posDondeBajar=this.buscarPosicionPorDondeBajar(nodoEnTurno, datoInsertar);
               if(nodoEnTurno.esHijoVacio(posDondeBajar)){ //caso 3.1 la pospor donde bajanmos tiene hios
                     NodoMvias<T> nodoNuevo = new NodoMvias<>(this.orden,datoInsertar);
                     nodoEnTurno.setHijo(posDondeBajar, nodoNuevo);//enlasamos hijos
                     nodoEnTurno =  NodoMvias.nodoVacio();
                 }else { //caso 3.2 si tiene hijos 
                     nodoEnTurno = nodoEnTurno.getHijo(posDondeBajar);//solo baja 
                 }
            }
         
            
        }while(!NodoMvias.esNodoVacio(nodoEnTurno));
        
   }  
  //-------BUSCAR LA POCION DEL NODO---------------
 protected int buscarPosicionDelDatoEnNodo(NodoMvias<T> nodoEnTurno,T dato)
 {
     for (int i = 0; i < nodoEnTurno.nroDeDatosNoVacios(); i++) {
          T datoEnTurno=nodoEnTurno.getDato(i);
          if( dato.compareTo(datoEnTurno)==0)
          {
              return i;
          } 
     }
     return POSICION_INVALIDA;
 }
 //-------Buscar POsicion Donde Bajar 
  private int buscarPosicionPorDondeBajar(NodoMvias<T> nodoEnTurno, T datoAInsertar) {
        for (int i = 0; i < nodoEnTurno.nroDeDatosNoVacios(); i++) {
           if(datoAInsertar.compareTo(nodoEnTurno.getDato(i)) < 0){
              return i;
           }else if(datoAInsertar.compareTo(nodoEnTurno.getDato(i)) == 0){
               return POSICION_INVALIDA; // -1
           }
        }   
        return orden; //el orden de la que es los valores
    }
  //----------Insertar dato Ordenado en Nodo 
  public void insertarDatoOrdenadoEnNodo(NodoMvias<T> nodoEnTurno, T datoAInsertar) {
      int n= nodoEnTurno.nroDeDatosNoVacios();
      int posDatoInsertar=buscarPosicionPorDondeBajar(nodoEnTurno, datoAInsertar);
      for (int i =n ; i > posDatoInsertar; i--) {
          T datoDelNodo =nodoEnTurno.getDato(i-1);
          nodoEnTurno.setDato(i,datoDelNodo);
      }
      nodoEnTurno.setDato(posDatoInsertar, datoAInsertar);
    }
//------Eliminar Dato Piosicion-----------
    private void eliminarDatoDePosicion(NodoMvias<T> nodoEnTurno, int posicionDeDatoAEliminar) {
        int posicionDelUltimoDato = nodoEnTurno.nroDeDatosNoVacios()-1;
        for (int i = posicionDeDatoAEliminar; i < posicionDelUltimoDato; i++) {
            nodoEnTurno.setDato(i, nodoEnTurno.getDato(i+1));
        }   
        nodoEnTurno.setDato(posicionDelUltimoDato, (T)NodoMvias.datoVacio());
    }
   @Override
    public void eliminar(T datoAEliminar) {
        if(datoAEliminar == null){
            throw new IllegalArgumentException("el dato no existe");
        }
        this.raiz = eliminar(raiz , datoAEliminar);
    }
    private NodoMvias<T> eliminar(NodoMvias<T> nodo,T dato )
    {
        if(NodoMvias.esNodoVacio(nodo))//caso base 
        {
            throw new IllegalArgumentException("ya existe");
        }
        int posEliminar=buscarPosicionDelDatoEnNodo(nodo, dato);
        if(posEliminar!=POSICION_INVALIDA){
          
            //caso 1 es Hoja 
            if(nodo.esHoja())
            {
                eliminarDatoDePosicion(nodo,posEliminar);
                if(nodo.nroDeDatosNoVacios()==0)
                {
                    return NodoMvias.nodoVacio();
                }
                return nodo;
            }
            //caso 2 no es hoja
           T sucesor=buscarSucesorInOrden(nodo, posEliminar);
           nodo=eliminar(nodo,sucesor);
           nodo.setDato(posEliminar,sucesor);
           return nodo;
                
        }
        //  caso 3  el dato no esta en el nodo
        int posBajar=buscarPosicionPorDondeBajar(nodo, dato);
        NodoMvias<T> nuevoHijo=eliminar(nodo.getHijo(posBajar),dato);
        nodo.setHijo(posBajar,nuevoHijo);
        
        return nodo;
        
    }  
    //----------buscar 
   @Override
    public T buscar(T dato)  
    {
      return buscar(this.raiz,dato);
    }
    private T buscar(NodoMvias<T> nodo,T dato)
    {
        if(NodoMvias.esNodoVacio(nodo))
        {
           return null;
        }
        int pos =buscarPosicionDelDatoEnNodo(nodo, dato);
        if(pos!=POSICION_INVALIDA)
        {
            return nodo.getDato(pos);
        }
        int posBajar=buscarPosicionPorDondeBajar(nodo, dato);
        return buscar(nodo.getHijo(posBajar),dato);
    }
   @Override
    public  int altura()
    {
       return altura(this.raiz) ;
    }
    private int altura(NodoMvias<T> nodo)
    {
        if(NodoMvias.esNodoVacio(nodo))
        {
            return 0;
        }
        int cant=0;
        for (int i = 0; i <=nodo.nroDeDatosNoVacios(); i++) {
           int alturaHijo=altura(nodo.getHijo(i)); 
           if(alturaHijo>cant)
           {
               cant=alturaHijo;
           }
        }
        return cant+1;
    }
     private void eliminarDatoManteniendoOrdenLosHijos(NodoMvias<T> nodoEnTurno, int posicionDeDatoAEliminar) {
        
        int posicionDelDatoFinal = nodoEnTurno.nroDeDatosNoVacios()-1;
        for (int i = posicionDeDatoAEliminar; i < posicionDelDatoFinal; i++) {
            nodoEnTurno.setDato(i, nodoEnTurno.getDato(i+1));
        }
        
        for (int i = posicionDeDatoAEliminar+2; i <= posicionDelDatoFinal; i++) {               
                if(!nodoEnTurno.esHijoVacio(i)){
                    nodoEnTurno.setHijo(i-1, nodoEnTurno.getHijo(i));
                    nodoEnTurno.setHijo(i, NodoMvias.nodoVacio());
                }   
        }
        
        nodoEnTurno.setDato(posicionDelDatoFinal, (T)NodoMvias.datoVacio());
        
    }

    //-----BOLLEAN----
     private boolean existenHijosDespuesDePosicion(NodoMvias<T> nodoEnTurno, int posicionDeDatoAEliminar) { 
        return !nodoEnTurno.esHijoVacio(posicionDeDatoAEliminar+1);
    }
     //------------RECORIDOS ---
    private T buscarSucesorInOrden(NodoMvias<T> nodoEnTurno, int posicionDeDatoAEliminar) {
        NodoMvias<T> nodoHijoDerecho = nodoEnTurno.getHijo(posicionDeDatoAEliminar+1);
        while(!NodoMvias.esNodoVacio(nodoHijoDerecho.getHijo(0))){//su izquierdo 
            nodoHijoDerecho = nodoHijoDerecho.getHijo(0);  //es como ir bajado hasta llegar lo mas  al izquierda q se pueda 
        }
        return nodoHijoDerecho.getDato(0);
    }
    //-------recorridos ------
   @Override
    public List<T> recorridoEnPreOrden()
    {
        List<T> recorrido= new ArrayList<>();
        recorridoEnPreOrden(this.raiz,recorrido);
        return recorrido;
    }
    private void recorridoEnPreOrden(NodoMvias<T> nodo,List<T> recorrido)
    {
        if(NodoMvias.esNodoVacio(nodo))
        {
            return ;
        }
        int n= nodo.nroDeDatosNoVacios();
        for (int i = 0; i < n; i++) {
            recorrido.add(nodo.getDato(i));//raiz
            recorridoEnPreOrden(nodo.getHijo(i),recorrido);//izq
        }
        recorridoEnPreOrden(nodo.getHijo(n),recorrido);//der
    }
   @Override
    public List<T> recorridoEnInOrden()
    {
        List<T> recorrido= new ArrayList<>();
        recorridoEnInOrden(this.raiz,recorrido);
        return recorrido;
    }
    private void recorridoEnInOrden(NodoMvias<T> nodo,List<T> recorrido )
    {
        if(NodoMvias.esNodoVacio(nodo))
        {
            return ;
        }
        int n= nodo.nroDeDatosNoVacios();
        for (int i = 0; i <n; i++) {
           recorridoEnInOrden(nodo.getHijo(i),recorrido); //izq
           recorrido.add(nodo.getDato(i));//raiz
           
        }
        recorridoEnInOrden(nodo.getHijo(n),recorrido); //der
    }
   @Override
     public List<T> recorridoEnPostOrden()
    {
        List<T> recorrido= new ArrayList<>();
        recorridoEnPostOrden(this.raiz,recorrido);
        return recorrido;
    }
    private void recorridoEnPostOrden(NodoMvias<T> nodo,List<T> recorrido )
    {
        if(NodoMvias.esNodoVacio(nodo))
        {
            return ;
        }
        int n= nodo.nroDeDatosNoVacios();
        recorridoEnInOrden(nodo.getHijo(0),recorrido); //izq
        for (int i = 0; i <n; i++) {
           recorridoEnInOrden(nodo.getHijo(i+1),recorrido); //der
           recorrido.add(nodo.getDato(i));//raiz
           
        }
        recorridoEnInOrden(nodo.getHijo(n),recorrido); 
    }
   @Override
    public List<T> recorridoPorNiveles()
    {
        List<T> recorrido=new ArrayList<>();
        if(this.esArbolVacio())
        {
            return recorrido;
        }
        Queue<NodoMvias<T>> cola = new LinkedList<>();
        cola.offer(this.raiz);
        while(!cola.isEmpty())
        {
            NodoMvias<T> nodo=cola.poll();
            //recorrer los datos del nodo
            for (int i = 0; i < nodo.nroDeDatosNoVacios(); i++) {
                recorrido.add(nodo.getDato(i));
            }
            //recorrer  los hijos
            for (int i = 0; i <=nodo.nroDeDatosNoVacios(); i++) {
                 if(!nodo.esHijoVacio(i))
                 {
                    cola.offer(nodo.getHijo(i)) ;
                 }
            }
        }
        return  recorrido;
    }
}

