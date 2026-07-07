/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.arboles;

import java.util.Stack;

/**
 *
 * @author ERIKA GRACIELA
 */
public class ArboLBinarioEntero extends ArbolBinario<Integer> {
    @Override
    public boolean esZurdo()
    {
        if(esArbolVacio())
        {
            return true;
        }
        Stack<NodoBinario<Integer>>pila=new Stack<>();
        pila.push(this.raiz);
        while(!pila.isEmpty())
        {
            NodoBinario<Integer>nodo=pila.pop(); 
            if(esHoja(nodo))
            {
                continue;
            }
            int Izq=size(nodo.hijoIzquierdo);
            int Der=size(nodo.hijoDerecho);
            if(Izq<=Der)
            {
                return false;
            }
            if(!esNodoVacio(nodo.hijoDerecho))
            {
              pila.push(nodo.hijoDerecho);
            }
            if(!esNodoVacio(nodo.hijoIzquierdo))
            {
              pila.push(nodo.hijoIzquierdo);
            }
            
        }
        return true;
        
    }
    
    //recursivo 
    private boolean esZurdo(NodoBinario<Integer> nodo)
    {
        if(esNodoVacio(nodo))
        {
            return true;
        }
        if(esHoja(nodo))
        {
            return true;
        }
        boolean Izq=esZurdo(nodo.hijoIzquierdo);
        boolean Der=esZurdo(nodo.hijoDerecho);
        
        int desIz=size(nodo.hijoIzquierdo);
        int desDer=size(nodo.hijoDerecho);
        
        return Izq && Der && desIz>desDer;
    }
    //posOrden 
      public boolean esZurdoP()
    {
        if(esArbolVacio())
        {
            return true;
        }
        Stack<NodoBinario<Integer>>pila=new Stack<>();
        pila.push(this.raiz);
        Stack<NodoBinario<Integer>>pila2=new Stack<>();
        while(!pila.isEmpty())
        {
            NodoBinario<Integer>nodo=pila.pop(); 
            pila2.push(nodo);
           
            if(!esNodoVacio(nodo.hijoDerecho))
            {
              pila.push(nodo.hijoDerecho);
            }
            if(!esNodoVacio(nodo.hijoIzquierdo))
            {
              pila.push(nodo.hijoIzquierdo);
            }
            
        }
        while(!pila2.empty())
        {
             NodoBinario<Integer>nodo=pila2.pop();
             if(esHoja(nodo))
             {
                 continue;
             }
             int Izq=size(nodo.hijoIzquierdo);
             int Der=size(nodo.hijoDerecho);
             if(Izq<=Der)
             {
                 return false;
             }
             
        }
        return true;
        
    }
    /*Usando la lógica del recorrido postOrden Iterativo, 
      calcular cuantas hojas y nodos con al menos un hijo 
      tiene un Árbol Binario (35%) */
      public void contarH()
      {
          if(esArbolVacio())
          {
              return;
          }
          int hojas=0;
          int hijos=0;
          Stack<NodoBinario<Integer>>pila1=new Stack<>();
          Stack<NodoBinario<Integer>>pila2=new Stack<>();
          pila1.push(this.raiz);
          while(!pila1.isEmpty()){
              NodoBinario<Integer>nodo=pila1.pop();
              pila2.push(nodo);
              if(!esNodoVacio(nodo.hijoDerecho))
              {
                pila1.push(nodo.hijoDerecho);
              }
              if(!esNodoVacio(nodo.hijoIzquierdo))
              {
                pila1.push(nodo.hijoIzquierdo);
              }
          }
          while(!pila2.isEmpty())
          {
              NodoBinario<Integer>nodo=pila2.pop();
              if(esHoja(nodo))
              {
                  hojas++;
              }
              else
              {
                  hijos++;
              }
     
          }
          System.out.print("Hojas:"+ hojas);
          System.out.print("Nodos con almenos un hijo:"+hijos);
      }
      // 3. Hacer el método buscar para un Árbol B (35%) 

    /**
     *
     * @param dato
     * @return
     */
      public int Buscar(int  dato){
          if(esArbolVacio())
          {
              return 0;
          }
          Stack<NodoBinario<Integer>>pila= new Stack<>();
          pila.push(this.raiz);
          while(!pila.isEmpty())
          {
              NodoBinario<Integer>nodo=pila.pop();
             /* if(nodo.dato.equals(dato))
              {
                return  1;
              }*/
              if(!esNodoVacio(nodo.hijoDerecho))
              {
                  pila.push(nodo.hijoDerecho);
              }
               if(!esNodoVacio(nodo.hijoIzquierdo))
              {
                  pila.push(nodo.hijoIzquierdo);
              }
          }
          return 0;
      }
      public int sumar()
    {
      if(esArbolVacio())
      {
         return 0; 
      }
      int suma=0;
      Stack<NodoBinario<Integer>>pila=new Stack<>();
      NodoBinario<Integer>nodo=this.raiz;
      while(!esNodoVacio(nodo)|| !pila.isEmpty())
      {
          while(!esNodoVacio(nodo)){
              pila.push(nodo);
              nodo=nodo.hijoIzquierdo;
          }
          nodo=pila.pop();
          if(esHoja(nodo))
          {
             suma+=nodo.dato;
          }
          nodo=nodo.hijoDerecho;
          
      }
      return suma;
      
    }
    //conatr hojas desde un nivel 
      public int contarDesdeNivel(int nivel)
      {
          if(esArbolVacio())
          {
              return 0;
          }
          int cant=0;
          int nivelAct=0;
          Stack<NodoBinario<Integer>>pila=new Stack<>();
          NodoBinario<Integer>nodo=this.raiz;
          Stack<Integer>pilaNivel=new Stack<>();
          while(!pila.isEmpty() || !esNodoVacio(nodo) && nivelAct>nivel)
          {
              while(!esNodoVacio(nodo))
              {
                  pila.push(nodo);
                  nodo=nodo.hijoIzquierdo;
                  pilaNivel.push(nivelAct);
                  nivelAct++;
              }
              nodo=pila.pop();
              nivelAct=pilaNivel.pop();
              if(esHoja(nodo)&& nivelAct>=nivel)
              {
                   cant++;
              }
              nodo=nodo.hijoDerecho;
              nivelAct++;
          }
         return cant; 
        
      }
    
    
}
