/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.grafos.GrafosPesados;

/**
 *
 * @author ERIKA GRACIELA
 */

public  class AdyacenteConPeso implements Comparable<AdyacenteConPeso>  {
   private int indiceVertice;
   private double peso;
   public AdyacenteConPeso(int vertice)
   {
       this.indiceVertice=vertice;
   }
   public AdyacenteConPeso(int vertice ,double peso){
       
       this.indiceVertice=vertice;
       this.peso=peso;
   }
  
   public int getIndiceVertice(){
       return this.indiceVertice;
   }
   public  void setIndiceVertise(int vertice){
       this.indiceVertice= vertice;
       
   }
   public double getPeso()
   { 
       return this.peso;
   }
   public void setPeso(double peso){
    if(peso < 0){
        throw new IllegalArgumentException("Peso inválido");
    }
    this.peso = peso;
}
   
    @Override
    public int compareTo(AdyacenteConPeso vertice)
   {
       Integer esteVertice=this.indiceVertice;
       Integer elOtroVertice=vertice.indiceVertice;
       return esteVertice.compareTo(elOtroVertice);
       
   }  
   @Override
   public int hashCode()// no tan nesesarion
   {
      int hash =3;
      hash=67*hash + this.indiceVertice;
      return hash;
   }
   @Override
   public boolean equals(Object otro)
   {
        if (otro == null) {
            return false;
        } else if (this.getClass() != otro.getClass()) {
            return false;
        } else {
            AdyacenteConPeso other = (AdyacenteConPeso)otro;
            return this.indiceVertice == other.indiceVertice;
        }
   }

  @Override
public String toString() {
    return "(" + indiceVertice + ", " + peso + ")";
} 
   
    
}
