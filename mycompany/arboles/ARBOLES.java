/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.arboles;

import java.util.List;

/**
 *
 * @author ERIKA GRACIELA
 */
public class ARBOLES {
    public static void main(String[] argumentos) {

    IArbol <Integer>arbol=new ArbolBinario<>() ; //ArbolBinarioGeneral<>();
        arbol.insertar(48);
       arbol.insertar(20);
        arbol.insertar(1);
        arbol.insertar(40);
        arbol.insertar(5);
        arbol.insertar(7);

      
        System.out.println("Árbol:");
        System.out.println(arbol);

        // RECORRIDOS 
        System.out.println("\nPreOrden: " + limpiar(arbol.recorridoEnPreOrden()));
        System.out.println("InOrden: " + limpiar(arbol.recorridoEnInOrden()));
        System.out.println("PostOrden: " + limpiar(arbol.recorridoEnPostOrden()));
        System.out.println("Por niveles: " + limpiar(arbol.recorridoPorNiveles()));

        // OTRAS PRUEBAS
        System.out.println("\nTamaño: " + arbol.size());
        System.out.println("Altura: " + arbol.altura());

        // ELIMINAR Y VER CAMBIO
        arbol.eliminar(20);
        System.out.println("\nDespués de eliminar 20:");
        System.out.println(arbol);
        
        //EXPRECIONES POSFIJA
        // ------------------ Árbol de expresión ------------------
       System.out.println("ARBOL DE EXPRECION"); 
        String[] expresion = {"3", "4", "+", "2", "*"}; 

    ArbolExpresion arbolExpresion = new ArbolExpresion(expresion);

    System.out.println("exprecion:");
    arbolExpresion.imprimir();

    System.out.println("arbol:");
    System.out.println(arbolExpresion);
    System.out.println("Infija:");
    System.out.println(arbolExpresion.infija());

    System.out.println("postfija:");
    System.out.println(arbolExpresion.postfija());

    double resultado = arbolExpresion.evaluar();
    System.out.println("evaluar: " + resultado);
    //----------Arboles de Busqda Binria---
    ArbolBinarioBusqueda<Integer> arbolB=new ArbolBinarioBusqueda<>();
  
    //------INSERTAR------
    arbolB.inserta(20);
    arbolB.inserta(1);
    arbolB.inserta(40);
    arbolB.inserta(5);
    arbolB.inserta(25);
    arbolB.inserta(10);
    arbolB.inserta(6);
    arbolB.inserta(7);
    //----MOSTRAR---
    System.out.println("\n ARBOL DE BUSQUEDA BINARIA");
     
    arbolB.imprimirB();
    //---TAMAÑO Y ALTURA---
    System.out.println("Tamaño: "+ arbolB.size());
    System.out.println("Altura: "+ arbolB.altura());
   
     //-------Reconstruccion de Arboles Binarios -----------
     //----------- ARBOL AVL -----------------
ArbolAVL<Integer> arbolAVL = new ArbolAVL<>();

// Insertar
arbolAVL.insertar(20);
arbolAVL.insertar(10);
arbolAVL.insertar(30);
arbolAVL.insertar(5);
arbolAVL.insertar(15);
arbolAVL.insertar(25);
arbolAVL.insertar(35);

// Mostrar
System.out.println("\n===== ARBOL AVL =====");
arbolAVL.imprimirB();   // o System.out.println(arbolAVL);

// Recorridos
System.out.println("PreOrden: " + limpiar(arbolAVL.recorridoEnPreOrden()));
System.out.println("InOrden: " + limpiar(arbolAVL.recorridoEnInOrden()));
System.out.println("PostOrden: " + limpiar(arbolAVL.recorridoEnPostOrden()));

// Buscar
System.out.println("Buscar 25: " + arbolAVL.buscar(25));
System.out.println("Buscar 100: " + arbolAVL.buscar(100));

// Altura
System.out.println("Altura: " + arbolAVL.altura());

// Eliminar
arbolAVL.eliminar(30);

System.out.println("\nDespués de eliminar 30");
arbolAVL.imprimirB();
// -----MONTICULO------
MonticuloMax<Integer> max = new MonticuloMax<>();
max.inserta(20);
max.inserta(40);
max.inserta(10);
max.inserta(70);
max.inserta(50);
max.inserta(90);
max.inserta(60);

System.out.println("Montículo Max:");
System.out.println(max);

System.out.println("Tamaño: " + max.size());

System.out.println("Eliminado: " + max.eliminarTope());

System.out.println("Después de eliminar:");
System.out.println(max);

System.out.println("Tamaño: " + max.size());

    }
    // SOLO PARA MOSTRAR BONITO (NO TOCA TU ÁRBOL)
    public static String limpiar(List<?> lista) {
        return lista.toString().replace("[", "").replace("]", "");
    
   
    }
    
   
    
}


