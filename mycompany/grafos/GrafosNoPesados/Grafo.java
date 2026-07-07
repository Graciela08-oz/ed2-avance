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
public class Grafo <T extends Comparable<T>>{ //  definiion de clase 
    protected List<T> listaDeVertices; // [A,B,C] se guardad todos los nodos en un grafo 
    protected List<List<Integer>>listaDeAdyacencia; // LISTA DE LISTAS  posicion q representa a un vertie  
    boolean esDigrafo;
    boolean matriz[][];
    protected static final int NRO_VERTICE_INVALIDO=-1;
    
    public Grafo()
    {
        listaDeVertices=new ArrayList<>();
        listaDeAdyacencia=new ArrayList<>(); 
        matriz=new boolean[0][0];
    }
    //---------ONSTRUCTOR CON VERTICES-----
    public Grafo(Iterable<T> vertices)
    {
        this();//llamado a construtor vacio
        for (T unVertice:vertices) //for_each 
        {
            insertarVertice(unVertice);//llamdo a metodo insertar
        }
    }
    //--------- 1 INSERTAR  VERTICE---------
    public void insertarVertice(T unVertice)
    { 
        // 1 verificar si el vertice existe 
        if(existeVertice(unVertice))
        {
            return;
        }
        //2  Agregar vertice
        listaDeVertices.add(unVertice);
        List<Integer> listaDeAdyacenciaDeVertice=new ArrayList<>();
        listaDeAdyacencia.add(listaDeAdyacenciaDeVertice);  
    }
    //insertar vertice con Matriz
    public void invertaverticeM(T vertice)
    {
        if(existeVertice(vertice))
        {
            return;
        }
        listaDeVertices.add(vertice);
        redimencionarMatriz();
    }
    private void redimencionarMatriz()
    {
       int nuevoT=listaDeVertices.size();
       boolean nuevaMatriz[][]= new boolean[nuevoT][nuevoT];
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
               nuevaMatriz[i][j] =matriz[i][j];
            }
            
        }
        matriz=nuevaMatriz;
    }
    //-------- 1 INSERTAR ARISTA -------------
    public void insertarArista(T Origen,T Destino)
    {
        //1 verificar q ambos verties existan
        if(!existeVertice(Origen)|| !existeVertice(Destino))
        {
            throw new IllegalArgumentException("no existe vertice Origen o vertice Destino");
        }
        //2 existe un Adyacencia
        if(existeAdyacencia(Origen,Destino)){
           throw new IllegalArgumentException("la adyaencia ya existe");
        }
            int posOrigen=getPosicionDelVertice(Origen);
            int posDestino=getPosicionDelVertice(Destino);
            List<Integer> listaDeAdyacenciaDelOrigen=listaDeAdyacencia.get(posOrigen);
            listaDeAdyacenciaDelOrigen.add(posDestino);
            Collections.sort(listaDeAdyacenciaDelOrigen);//q es ?
            
            if(posOrigen!=posDestino)
            {
                List<Integer> listaDeAdyacenciaDestino= listaDeAdyacencia.get(posDestino);
                listaDeAdyacenciaDestino.add(posOrigen);
                Collections.sort(listaDeAdyacenciaDestino);
                
            }
               
    }
     // INSERTAR  ON MATRIZ
    public void insertarAristM(T origen,T destino) throws IllegalAccessException
    {
        if(!existeVertice(origen) || !existeVertice(destino))
        {
            throw new IllegalAccessException("no existe uno de los vertices");
        }
        int posOrigen=getPosicionDelVertice(origen);
        int posDestino=getPosicionDelVertice(destino);
        if(matriz[posOrigen][posDestino])
        {
            throw new IllegalArgumentException("la arista ya exite");
        }
        matriz[posOrigen][posDestino]=true;
        if(posOrigen !=posDestino)
        {
            matriz[posDestino][posOrigen]=true;
        }
        
        
    }
    //----------AUXILIARES----------------
    // existe vertice
    public boolean existeVertice(T unVertice)
    {
        for (T vertice:listaDeVertices) {
            if(vertice.compareTo(unVertice)==0){
             return true;
            }
        }
        return false;
    }
    
    public boolean existeAdyacencia(T Origen ,T Destino)
    {
      validarVertice(Origen);
      validarVertice(Destino);
      int posOrigen=getPosicionDelVertice(Origen);
      int posDestino=getPosicionDelVertice(Destino);
      List<Integer>adyacentesDelOrigen=listaDeAdyacencia.get(posOrigen);
      return adyacentesDelOrigen.contains(posDestino);
    }
    //----------2 ELIMINAR  VERTICE----------
    public void eliminarVertice(T unVertice)
    {   //  1 verifica
        if(!existeVertice(unVertice))
        {
            throw new  IllegalArgumentException("El vertie no existe en el Grafo");
        }
        // 2 obtener posicion
         int posicion=getPosicionDelVertice(unVertice);
         // 3 eliminar vertices y suss listas 
         listaDeAdyacencia.remove(posicion);
         listaDeVertices.remove(posicion);
         //4 reajustar 
         for ( List<Integer> adyacentesDeUnVertice:listaDeAdyacencia) {
             //recorremos
             for (int i = 0; i < adyacentesDeUnVertice.size(); i++) {
               int val=adyacentesDeUnVertice.get(i);
               if(val==posicion)//valor onetado al q elimine
               {
                   adyacentesDeUnVertice.remove(i);
                   i--;
               }
               else if(val>posicion)
               {
                   adyacentesDeUnVertice.set(i, val-1);
               }
               
             }
        }
          
              
        }
    //----- 2 ELIMINAR ARISTA  NO DIRIGIDO-------
    public void eliminarArista(T verticeOrigen,T verticeDestino )
    {
        //1 verifica q el arista exista 
        if(!existeAdyacencia(verticeOrigen,verticeDestino))
        {
            throw new IllegalArgumentException("La Arista que desea eliminar no existe ");
        }else
        {     
             int posOrigen=getPosicionDelVertice(verticeOrigen);
             int posDestino =getPosicionDelVertice(verticeDestino);
             List<Integer>listaAdyacenciaOrigen=listaDeAdyacencia.get(posOrigen);
             //elimina en origen la conexion
             listaAdyacenciaOrigen.remove((Integer)posDestino); //eliminar por valor
             if(posOrigen!=posDestino)
             {
                List<Integer>listaAdyacenciaDestino= listaDeAdyacencia .get(posDestino);
                listaAdyacenciaDestino.remove((Integer)posOrigen);
             }
        }
    }
    //ELIMINAR ARISTA DIRIGINO 
    public void eliminarAristaD(T verticeOrigen, T verticeDestino) {

    // 1. Verificar que exista la arista
    if (!existeAdyacencia(verticeOrigen, verticeDestino)) {
        throw new IllegalArgumentException("La arista no existe");
    }
    int posOrigen = getPosicionDelVertice(verticeOrigen);
    int posDestino = getPosicionDelVertice(verticeDestino);

    // 3. Eliminar SOLO en origen
    List<Integer> listaOrigen = listaDeAdyacencia.get(posOrigen);
    listaOrigen.remove((Integer) posDestino);
}
    // --------3 ANTIDAD DE ARISTAS --------
    public int cantidadAristas()
    {
        int contadorAristas=0;
        Integer comparativo=0;
       
        for (List<Integer>listaDeVertice:this.listaDeAdyacencia ) {
           if(!listaDeVertice.isEmpty())
           {
               for (Integer posicionVeritice:listaDeVertice) {
                   if(posicionVeritice >comparativo)//evita contar  dos veces 
                   {
                        contadorAristas++;
                   }
                   }
            }
            comparativo=comparativo+1;
           }
        return contadorAristas;
    }
    //canntidada de aristas mas sencillo 
     public int cantidadAristasA()
     {
         int total=0;
         for (List<Integer>adyacentes:listaDeAdyacencia) {
             total=total+adyacentes.size();    
         }
         if(!esDigrafo)
         {
             total=total/2;
         }
         return total;
             
     }
     // CONTAR ARISTAS MEJORADO 
     public int contarAristasP()
     {
         int contador=0;
         for (int i = 0; i < listaDeAdyacencia.size(); i++) {
             List<Integer> adyacentes=listaDeAdyacencia.get(i);
             for(Integer  vecino :adyacentes)
             {
                 if(vecino>i)
                 {
                     contador++;
                 }
             }
         }
         return contador ;
         
     }
    //-------- funiona para dirigidos y no dirigidos 
    public int cantidadDeAristas()
    {
        int cantidadAristas=0;
        for (List<Integer>adyacentes:listaDeAdyacencia) {
            cantidadAristas+=adyacentes.size();
        }
        
        return cantidadAristas/2;
    }
    /// cantidad de vertices
    public int cantidadDeVertices()
    {
        return listaDeVertices.size();
    }
    // ----auxiliares 
    public void retarPosiciones(int posAcomparar,int posAdyacencia)
    { 
        List<Integer> adyacenciaDeVertice=(List)this.listaDeAdyacencia.get(posAcomparar);
        int longuitud= adyacenciaDeVertice.size()-1;
        for (int i = longuitud; i >=0; i--) {
            
        }
      
    }
     
    
    public int getPosicionDelVertice(T unVertice)
    {
        for (int i = 0; i < listaDeVertices.size(); i++) {
          T verticeEnTurno=(T)this.listaDeVertices.get(i);
          if(unVertice.compareTo(verticeEnTurno)==0)
          {
              return i;
          }
        }
        return -1;
    }
    protected void validarVertice(T unVertice)
    { 
        int posDelVertice=this.getPosicionDelVertice(unVertice);
        if(unVertice==null||!existeVertice(unVertice))
        {
          throw new IllegalArgumentException("El vertice no existe");
        }
    }
    //-------Implementaccion de la clase de hoy 
    
    // devuelve todos los vertices del grafo
     public Iterable<T> getVertices() {
         List<T> copiadeVertice= new ArrayList<>();
         for (T unVertice:listaDeVertices) {
             copiadeVertice.add(unVertice);
         }
        return copiadeVertice;
    }
    //----------grado del vertice   es decir uantos veinos tiene 
    public int gradoDelVertice(T vertice) {
        this.validarVertice(vertice);
        int posDelVertce = this.getPosicionDelVertice(vertice);
        return ((List)this.listaDeAdyacencia.get(posDelVertce)).size();
    }
    //-------------Adyacente del vertice 
     public Iterable<T> getAdyacentesDeVertice(T unVertice) {
         //Validar vertice 
        this.validarVertice(unVertice);
        int posVertice = this.getPosicionDelVertice(unVertice);
        List<Integer> listaDeAdyacentesDelUnvertice = (List)this.listaDeAdyacencia.get(posVertice);
        List<T> listaDeverticesAdyacentes = new ArrayList<>();

        for(Integer posiDeUnVertice : listaDeAdyacentesDelUnvertice) {
            T verticeEnturno = (T)(this.listaDeVertices.get(posiDeUnVertice));
            listaDeverticesAdyacentes.add(verticeEnturno);
        }

        return listaDeverticesAdyacentes;
    }
    //-------------get del vertice por numero 
     public T getVerticeNro(int posicion)
     {
         if(posicion<0 || posicion>=this.listaDeVertices.size())
         {
             throw new IllegalArgumentException("Posicion invalida");
         }
         return this.listaDeVertices.get(posicion);
     }
     // vereificar y un grafo es Conexo
     public boolean esConexo()
     {
         T verticeInicial = listaDeVertices.get(0);
         BFS<T> bfs= new BFS<>(this,verticeInicial);
         return bfs.seVisitoTodosLosVertices();
         
     }
   
   
    @Override
    public String toString() {
       StringBuilder sb = new StringBuilder();

    sb.append("Grafo :\n");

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
