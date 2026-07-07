/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.grafos.GrafosNoPesados;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author ERIKA GRACIELA
 * @param <T>
 */
public class DGrafo <T extends  Comparable<T>>extends Grafo<T> {
 
     public DGrafo(){}
     public DGrafo  (Iterable<T> vertice)
     {
         super(vertice);
     }
     //_____INSERTAR VERTICE
     public void insertarVertice(T vertice)
     {
         if(existeVertice(vertice))
         {
             throw new IllegalArgumentException("el vertice ya existe");
         }  
         listaDeVertices.add(vertice);
         List<Integer>listadeVecinos=new ArrayList<>();
         listaDeAdyacencia.add(listadeVecinos);       
     }
     public void insertarveM(T vertice)
     {
         if(existeVertice(vertice))
         {
              throw new IllegalArgumentException("el vertice ya existe");
         }
         listaDeVertices.add(vertice);
         redimencionarMatriz(); 
     }
     private void redimencionarMatriz()
     {
       int nuevoTamaño=listaDeVertices.size();
       boolean nuevaMatriz[][]= new boolean[nuevoTamaño][nuevoTamaño];
         for (int i = 0; i < matriz.length; i++) {
             for (int j = 0; j < matriz.length; j++) {
               nuevaMatriz[i][j]=matriz[i][j]; 
             }
 
         }
         matriz=nuevaMatriz;
     }
     //______INSERTAR ARISTA______
     public void insertarArista(T Origen,T Destino){
         // verificamos q esxita
         if(!existeVertice(Origen)||!existeVertice(Destino))
         {
              throw new IllegalArgumentException("No existe vértice");
         }
         if(super.existeAdyacencia(Origen,Destino)){
             throw new IllegalArgumentException("Arista ya existe");
         }
           
             //obtenemos las posiiones
             int posAristaOrigen=super.getPosicionDelVertice(Origen);
             int posAristaDestino=super.getPosicionDelVertice(Destino);
             List<Integer>AdyacenciaOrigen=super.listaDeAdyacencia.get(posAristaOrigen);
             AdyacenciaOrigen.add(posAristaDestino);
             Collections.sort(AdyacenciaOrigen);
       
     }
     public void insertarARM(T Origen,T Destino)
     {
         if(!existeVertice(Origen)||!existeVertice(Destino))
         {
              throw new IllegalArgumentException("No existe vértice");
         }
         int posOrigen=getPosicionDelVertice(Origen);
         int posDestino=getPosicionDelVertice(Destino);
         if(matriz[posOrigen][posDestino]){
              throw new IllegalArgumentException("La Arista ya existe");
         }
         
         matriz[posOrigen][posDestino]=true;
     }
    //________ELIMINAR VERTICE _________
     public void eliminarVertice(T vertice)
     {
         if(!existeVertice(vertice))
         {
            throw new IllegalArgumentException("el vertice ya fue eliminado");
         }
         int pos=getPosicionDelVertice(vertice);
         listaDeVertices.remove(pos);
         listaDeAdyacencia.remove(pos);
         for (List<Integer>listaVecinos:listaDeAdyacencia) {
             for (int i = 0; i <listaVecinos.size(); i++) {
                 int val=listaVecinos.get(i);
                 if(pos==val)
                 {
                     listaVecinos.remove(i);
                     i--;
                 }else if(val>pos)
                 {
                     listaVecinos.set(i, val-1);
                 }
                     
             }
             
         }
         
     }
     //_______ELIMINAR ARISTA_______
     @Override
     public void eliminarArista(T Origen,T Destino)
     {
        if(!super.existeAdyacencia(Origen, Destino))
        {
            throw new IllegalArgumentException("no exite arista");
        }
        else
        {
            int posOrigen=super.getPosicionDelVertice(Origen);
            int posDestino=super.getPosicionDelVertice(Destino);
            List<Integer> adyacenciasOrigen=(List)super.listaDeAdyacencia.get(posOrigen);
            adyacenciasOrigen.remove(posDestino);
        }
     }
     //______CANTIDAD DE ARISTAS_____
     @Override
     public int cantidadDeAristas()
     {
         int total=0;
         for (List<Integer>adyacencia:super.listaDeAdyacencia) {
             total=total+adyacencia.size();
         }
         return total;
     }
     //______GRADO DEL VERTCE_____
     public int gardoDelVertice(T vertice)
     {
         return this.gradoDeSalida(vertice)+
                 this.gradoDeEntrada(vertice);
     }
     //______AUX_______
     public int gradoDeSalida(T vertice)
     {
         return super.gradoDelVertice(vertice);
     }
     public int gradoDeEntrada(T vertice)
     {
         int posVertice=super.getPosicionDelVertice(vertice);
         int contador=0;
         for (List<Integer> adyacencias:super.listaDeAdyacencia) {
             if(adyacencias.contains(posVertice))
             {
                 contador ++;
             }
         }
         return contador ;
         
     }
     /*desde cualquier  vertice debe poder llegarse a cualquier otro*/
     public boolean esFuertementeConexo()
     {
         for (T vertice:listaDeVertices) {
            BFS<T> bfs=new BFS<>(this,vertice);
           if (!bfs.seVisitoTodosLosVertices())
            {
            return false;
            }
         }
         return true;
     }
    @Override
 
public String toString() {

    StringBuilder sb = new StringBuilder();

    sb.append("Digrafo :\n");

    for (int i = 0; i < listaDeVertices.size(); i++) {

        T vertice = listaDeVertices.get(i);

        sb.append(vertice)
          .append(" (")
          .append(i)
          .append(") -> ");

        List<Integer> adyacentes = listaDeAdyacencia.get(i);

        if (adyacentes.isEmpty()) {
            sb.append("[]");
        } else {
            sb.append("[");

            for (int j = 0; j < adyacentes.size(); j++) {

                int pos = adyacentes.get(j);

                sb.append(listaDeVertices.get(pos))
                  .append("(")
                  .append(pos)
                  .append(")");

                if (j < adyacentes.size() - 1) {
                    sb.append(", ");
                }
            }

            sb.append("]");
        }

        sb.append("\n");
    }

    return sb.toString();
}
  

    

   
}
