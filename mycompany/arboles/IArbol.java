/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.arboles;

import java.util.List;

/**
 *
 * @author ERIKA GRACIELA
 * @param <T>
 */
public interface IArbol <T> {
     void insertar (T dato);
    void eliminar(T dato);
    T buscar(T dato);
    boolean contiene(T dato);
    int size();
    int altura();
    void vaciar();
    void imprimir();
    boolean esArbolVacio();
    int nivel(T dato);
    
    
    List<T> recorridoEnInOrden();
    List<T> recorridoEnPreOrden();
    List<T> recorridoEnPostOrden();
    List<T> recorridoPorNiveles();
}
