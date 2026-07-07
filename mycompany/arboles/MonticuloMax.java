/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.arboles;

import java.util.List;

/**
 *
 * @author ERIKA GRACIELA
 * @param <T>
 */
public class MonticuloMax <T extends Comparable<T>> extends Monticulo<T>{
    public MonticuloMax()
   {
       super();
       
   }
     public MonticuloMax(List<T> listaDeElementos)
   {
       super(listaDeElementos);
       
   }
    @Override
   protected boolean seNesecitaIntercambiar(T datoPadre,T datoHijo)
   {
     return datoHijo.compareTo(datoPadre) > 0;
   }
    
}
