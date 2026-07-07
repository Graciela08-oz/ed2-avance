/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.arboles;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 *
 * @author ERIKA GRACIELA
 * @param <T>
 */
public class ArbolBinario<T extends Comparable<T>> extends  ArbolBinarioBase<T>
   implements IArbol<T>{
    
    
    
   @Override
   public void imprimir()
   {
       System.out.println(toString());
   }
       @Override
    public boolean esArbolVacio() {
      return  this.esNodoVacio(this.raiz);
    }
        @Override
    public void vaciar() {
      this.raiz=NODO_VACIO;
    }
       @Override //recorrido  por niveles
    public int altura() {
       if(esArbolVacio())
       {
           return 0;
       }
       Queue<NodoBinario<T>> coladeNodos =new LinkedList<>();
       coladeNodos.offer(raiz);
       int altura=0;
       while(!coladeNodos.isEmpty())
       {
          int nivelsize=coladeNodos.size();
          altura++;
           for (int i = 0; i <nivelsize; i++) {
            NodoBinario<T> nodoActual=coladeNodos.poll();
            if(nodoActual!=null){
            if(!esNodoVacio(nodoActual.hijoIzquierdo))
                coladeNodos.offer(nodoActual.hijoIzquierdo);
             if(!esNodoVacio(nodoActual.hijoDerecho))
                coladeNodos.offer(nodoActual.hijoDerecho);
  
              }    
            }
        }
        return altura;
    }
    
     //Buscar nodo del dato RECURSIVO por niveles
         private NodoBinario<T> buscarNodoDelDato(T datoABuscar){
        //preo si el datoABuscar no es nulo
         if(this.esArbolVacio())
         {
             return this.NODO_VACIO;
         }
         //creamo una cola
        Queue<NodoBinario<T>> colaDeNodos=new LinkedList<>();
         colaDeNodos.offer(raiz);
         do{
             NodoBinario<T> nodoEnTurno= colaDeNodos.poll();
             T datoActual=nodoEnTurno.dato;
             if(datoActual.equals(datoABuscar) )
             {
                 return nodoEnTurno;
             }
             if(!this.esNodoVacio(nodoEnTurno.hijoIzquierdo))
             {
                 colaDeNodos.offer(nodoEnTurno.hijoIzquierdo);
             }
             if(!this.esNodoVacio(nodoEnTurno.hijoDerecho))
             {
                 colaDeNodos.offer(nodoEnTurno.hijoDerecho);
             }

         }while(!colaDeNodos.isEmpty());
         return this.NODO_VACIO;
    }
    //Insertar a Derecha
    public void insertarDerecha(T datoDelPadre,T datoDelHijo)
    {
        if(datoDelPadre==null)
        {
            throw  new IllegalArgumentException("El dato del padre no puede ser nulo");
        }
        if(datoDelHijo==null)
        {
            throw  new IllegalArgumentException("El dato del hijo no puede ser nulo");
        }
        NodoBinario<T>nodoPadre=buscarNodoDelDato(datoDelPadre);
        if(esNodoVacio(nodoPadre))
        {
     //       throw new ExcepcionOperacionNoPermitida();
        }
        if(!esNodoVacio(nodoPadre.hijoDerecho))
        {
       //     throw new ExcepcionOperacionNoPermitida();

        }
        nodoPadre.hijoDerecho=super.crearNodo(datoDelHijo);
    }
    //-----CUANTOS NODOS TIENEN UN HIJO NO VACIO
    public  int contarNodosConUnHijo(NodoBinario<T> nodoContar)
    {
         if(esNodoVacio(nodoContar))
         {
           return 0;
         }
         int contador=0;
         if((esNodoVacio(nodoContar.hijoDerecho) && !esNodoVacio(nodoContar.hijoIzquierdo))
          || (!esNodoVacio(nodoContar.hijoDerecho) &&esNodoVacio(nodoContar.hijoIzquierdo)))
         {
             contador=1;
         }
         return contador + contarNodosConUnHijo(nodoContar.hijoDerecho)
                 + contarNodosConUnHijo(nodoContar.hijoIzquierdo);
    }
    // ______EJERCICIOS 
    //____buscar recursivo preorden
    public NodoBinario<T> Buscar(T dato)
    {
        return Buscar(super.raiz,dato);
    }
    private NodoBinario<T> Buscar(NodoBinario<T> nodo, T dato)
    {
        if(super.esNodoVacio(nodo))
        {
            return null;
        }
        
        if(nodo.dato.equals(dato))
        {
            return nodo;
        }
        NodoBinario<T> Izq=Buscar(nodo.hijoIzquierdo,dato);
        if(Izq!=null)
        {
            return Izq;
        }
        return Buscar(nodo.hijoDerecho,dato);  
    }
    //BUSCAR POR NIVELES ITERATIVO 
    public NodoBinario<T>BucarI(T dato)
    {
        if(this.esArbolVacio())
        {
            return null;
        }
        Queue<NodoBinario<T>>cola=new LinkedList<>();
        cola.offer(this.raiz);
        while(! cola.isEmpty())
        {
            NodoBinario<T>nodo=cola.poll();
            if(nodo.dato.equals(dato))
            {
                return nodo;
            }
            if(!this.esNodoVacio(nodo.hijoIzquierdo))
            {
                cola.offer(nodo.hijoIzquierdo);
            }
            if(!this.esNodoVacio(nodo.hijoDerecho))
            {
                cola.offer(nodo.hijoDerecho);
            }
        }
        return null;
    }
    //BUSCAR RECURSIVO INORDEN 
    public NodoBinario<T> BuscarInOrden(T dato)
    {
        return BuscarInOrden(this.raiz,dato);
    }
    private NodoBinario<T> BuscarInOrden(NodoBinario<T> nodo,T dato)
    {
        if(esNodoVacio(nodo))
        {
            return null;
        }
        NodoBinario<T> Izq=BuscarInOrden(nodo.hijoIzquierdo,dato);
        if(Izq!=null)
        {
            return Izq;
        }
        if(nodo.dato.equals(dato))
        {
            return nodo;
        }
        return BuscarInOrden(nodo.hijoDerecho,dato);
    }
    public NodoBinario<T> BuscarP(T dato)
    {
        return BuscarP(this.raiz,dato);
    }
    private NodoBinario<T> BuscarP(NodoBinario<T>nodo,T dato)
    {
        if(esNodoVacio(nodo))
        {
            return null;
        }
        NodoBinario<T> Izq=BuscarP(nodo.hijoIzquierdo,dato);
        if(Izq!=null)
        {
            return Izq;
        }
        NodoBinario<T> Der=BuscarP(nodo.hijoDerecho,dato);
        if(Der!=null)
        {
            return Der;
        }
        if(nodo.dato.equals(dato))
        {
            return nodo;
        }
        return null;
    }
    
    //______ALTURA PARA AVL
    protected int altura(NodoBinario<T> nodo)
    {
        if(esNodoVacio(nodo))
        {
            return 0;
        }
         int alturaIzq = altura(nodo.hijoIzquierdo);
          int alturaDer = altura(nodo.hijoDerecho);

    return Math.max(alturaIzq, alturaDer) + 1;
    }
    //METODO QUE RETORNE VERDADERO  SI EL ARBOL ES ZURDO,FALSO EN CASO CONTRARIO
    //metodo auxiliar 
    private int contar(NodoBinario<T> nodo)
    {
        if(esNodoVacio(nodo))
        {
            return 0;
        }
        return  contar(nodo.hijoIzquierdo)+ contar(nodo.hijoDerecho) +1;  
    }
    public boolean esZurdo()
    {
       return esZurdo(this.raiz);
    }
    private boolean esZurdo(NodoBinario<T> nodo)
    {
        if(esNodoVacio(nodo))
        {
            return true;
        }
        if(esHoja(nodo))
        {
            return true;
        }
        int Izq=contar(nodo.hijoIzquierdo);
        int Der=contar(nodo.hijoDerecho);
        if(Izq<=Der)
        {
           return false; 
        }
        return esZurdo(nodo.hijoIzquierdo) && esZurdo(nodo.hijoDerecho);
    }
   //_____OBTENER POSICION
    public int obtenerPos(List<T> inOrden,T dato )
    {
        for (int i = 0; i <inOrden.size(); i++) {
            if(inOrden.get(i).equals(dato)) {
               return i; 
            }
 
        }
        return -1;
    }
    //RECONSTRUCCION DE UN ARBOL BINARIO 
    
    // USANDO POSTORDEN E INORDEN

    @Override
    public int size()
{
    return size(raiz);
}

     public int size(NodoBinario<T> nodo)
        {
            if (nodo == null) {
                return 0;
            }

            return 1 + size(nodo.hijoIzquierdo) + size(nodo.hijoDerecho);
        }
     //HEAP 
    //insertar Dato 
    public void  insertaMin(T dato){
       if(dato ==null)
       {
           throw new IllegalArgumentException("El dato no es valido");
       }
       NodoBinario<T>nuevoNodo=crearNodo(dato);
       if(esArbolVacio())
       {
         this.raiz=nuevoNodo;
       }
       Queue<NodoBinario<T>> colaDeNodos=new LinkedList<>();
       colaDeNodos.offer(raiz);
       while(!colaDeNodos.isEmpty())
       {
           NodoBinario<T> nodoActual=colaDeNodos.poll();
           if(esNodoVacio(nodoActual.hijoIzquierdo))
           {
               nodoActual.hijoIzquierdo=nuevoNodo;
 
           }
           else
           {
               colaDeNodos.offer(nodoActual.hijoIzquierdo);
           }
            if(esNodoVacio(nodoActual.hijoDerecho))
           {
               nodoActual.hijoDerecho=nuevoNodo;
 
           }
           else
           {
               colaDeNodos.offer(nodoActual.hijoIzquierdo);
           }
       
       }
        flotar(raiz);
    }
     //flotar
    public void flotar(NodoBinario<T> nodo)
    {
      if(esNodoVacio(nodo))
      {
          return;
      }
      if(!esNodoVacio(nodo.hijoIzquierdo))
      {
          if(nodo.hijoIzquierdo.dato.compareTo(nodo.dato)<0)
          {
             T aux=nodo.dato;
             nodo.dato=nodo.hijoIzquierdo.dato;
             nodo.hijoIzquierdo.dato=aux;
          
          }
          flotar(nodo.hijoIzquierdo) ;
      }
      if(!esNodoVacio(nodo.hijoDerecho))
      {
          if(nodo.hijoDerecho.dato.compareTo(nodo.dato)<0)
          {
             T aux=nodo.dato;
             nodo.dato=nodo.hijoDerecho.dato;
             nodo.hijoDerecho.dato=aux;
          }
          flotar(nodo.hijoDerecho);
      }
      
    }
    //obtener datos por niveles 
    public List<NodoBinario<T>> obtenerNodosPorNivel()
    {
        List<NodoBinario<T>> lista=new LinkedList<>();
        if(esArbolVacio())
        {
            return lista;
        }
        Queue<NodoBinario<T>> cola= new LinkedList<>();
        cola.offer(raiz);
        while(!cola.isEmpty())
        {
            NodoBinario<T> nodo=cola.poll();
            lista.add(nodo);
            if(!esNodoVacio(nodo.hijoIzquierdo))
        {
            cola.offer(nodo.hijoIzquierdo);
        }

        if(!esNodoVacio(nodo.hijoDerecho))
        {
            cola.offer(nodo.hijoDerecho);
        }
        }
        return lista;
    
    }
   
}
