/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.grafos.GrafosNoPesados;

/**
 *
 * @author ERIKA GRACIELA
 */
public class grafoInter {
    public static void main(String[] args){
    Grafo<String> g=new Grafo<>();
    //----------insertar vertices 
       g.insertarVertice("A");
       g.insertarVertice("B");
       g.insertarVertice("C");
       g.insertarVertice("D");
   //-----------insertar Aristas 
    g.insertarArista("A", "B");
    g.insertarArista("A", "C");
    g.insertarArista("B", "D");   
    //----------mostrar
    System.out.println(g);
    //----------cantidad
    System.out.println("Vertices: " + g.cantidadDeVertices());
    System.out.println("Aristas: " + g.cantidadDeAristas());
    //----------eliminar arista
    g.eliminarArista("A", "B");
    System.out.println("Después de eliminar arista A-B:");
    System.out.println(g);
    //----------eliminar vertice
    g.eliminarVertice("C");
    System.out.println("Después de eliminar vertice C:");
    System.out.println(g);
    //Hacer la prueba ontar mejorada
    g=new Grafo<>();
    // VERTICES
    g.insertarVertice("A");
    g.insertarVertice("B");
    g.insertarVertice("C");
    g.insertarVertice("D");
    g.insertarVertice("E");
    g.insertarVertice("F");

    // ARISTAS
    g.insertarArista("A", "B");
    g.insertarArista("A", "C");
    g.insertarArista("A", "D");
    g.insertarArista("B", "D");
    g.insertarArista("C", "D");
    g.insertarArista("C", "E");
    g.insertarArista("D", "E");
    g.insertarArista("E", "F");
     // MOSTRAR
    System.out.println(g);

    // RESULTADOS
    System.out.println("Vertices: " + g.cantidadDeVertices());
    System.out.println("Aristas simple " + g.contarAristasP());
    System.out.println("Aristas complejo " + g.cantidadAristasA());
    
    // ----------recorridos BFS-------------
        Grafo<String> g1 = new Grafo<>();

        // ---------- insertar vertices
        g1.insertarVertice("A");
        g1.insertarVertice("B");
        g1.insertarVertice("C");
        g1.insertarVertice("D");
        // ---------- insertar aristas
        g1.insertarArista("A", "B");
        g1.insertarArista("A", "C");
        g1.insertarArista("B", "D");
        // ---------- mostrar grafo
        System.out.println("GRAFO:");
        System.out.println(g1);
        //------------ BFS
        BFS<String>bfs= new BFS<>(g1,"A");
        for (String v : bfs.getRecorrido()) {
         System.out.print(v + " ");
            }
            System.out.println();
        
        // ---------- cantidad
        System.out.println("Vertices: " + g1.cantidadDeVertices());
        System.out.println("Aristas: " + g1.cantidadDeAristas());
        //----------- es conexo
        System.out.println("¿Es conexo? " + g1.esConexo());
        
        DGrafo<String> dg =new DGrafo<>();
        dg.insertarVertice("A");
        dg.insertarVertice("B");
        dg.insertarVertice("C");

        dg.insertarArista("A", "B");
        dg.insertarArista("B", "C");
        dg.insertarArista("C", "A"); // ciclo

        

        System.out.println("¿Fuertemente conexo? " + dg.esFuertementeConexo());
        // ---------- mostrar grafo
        System.out.println("DIGRAFO:");
        System.out.println(dg);
    }
   
    
    
}
