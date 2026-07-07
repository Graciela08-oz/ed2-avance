/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.arboles;

/**
 *
 * @author ERIKA GRACIELA
 * @param <T>
 */
public class EjerMvias <T extends Comparable<T>> extends ArbolMVias<T>{
  public void inertar(T dato){ 
      if(dato==null)throw new IllegalArgumentException(" no se perminten datos nulos ");
      if(esArbolVacio()){
          this.raiz= new NodoMvias<>(orden,dato);
          return ;
      }
      NodoMvias<T> nodo=this.raiz;
      do{
          int pos=obtenerPosicionDatoNodo(nodo,dato);
          if(pos!=POSICION_INVALIDA){
              throw new IllegalArgumentException("dato ya existe"); 
          }
          if(nodo.esHoja()){
              if(nodo.estanDatosLLenos()){
                  int posBajar= obternerPosicionDondeBajar(nodo,dato);
                  NodoMvias<T> nuevoNodo=new NodoMvias<>(orden,dato);
                  nodo.setHijo(posBajar,nuevoNodo);     
              }
              else{
                  insertaDatosOrdenando(nodo,dato);
              }
              return;
          }
          else{
              int posBajar=obternerPosicionDondeBajar(nodo, dato);
              if(nodo.esHijoVacio(posBajar)){
                  NodoMvias<T> nuevoNodo= new NodoMvias<>(orden,dato);
                  nodo.setHijo(posBajar,nuevoNodo);
                  return; 
              }
              else{
                  nodo=nodo.getHijo(posBajar);
              }
                  
          }
  
      }while(!NodoMvias.esNodoVacio(nodo));
  }
  private int obtenerPosicionDatoNodo(NodoMvias<T> nodo,T dato){
      for (int i = 0; i < nodo.nroDeDatosNoVacios(); i++) {
         if(dato.compareTo(nodo.getDato(i))==0) {
           return i;  
         }
      }
      return POSICION_INVALIDA;
  }
  private int obternerPosicionDondeBajar(NodoMvias<T> nodo, T dato){
      for (int i = 0; i < nodo.nroDeDatosNoVacios(); i++) {
          if(dato.compareTo(nodo.getDato(i))<0){
              return i;
          }
      }
      return nodo.nroDeDatosNoVacios();
  }
  private void  insertaDatosOrdenando(NodoMvias<T> nodo, T dato){
      int posInsertar=obternerPosicionDondeBajar(nodo, dato);
      for (int i = nodo.nroDeDatosNoVacios(); i> posInsertar; i--) {
          T datoNodo= nodo.getDato(i-1);
          nodo.setDato(i, datoNodo);
      }
      nodo.setDato(posInsertar, dato);
  }
  @Override
  public T buscar(T dato){
      if(esArbolVacio())throw new IllegalArgumentException("el datono se encuentra  ");
      NodoMvias<T> nodo=this.raiz;
      do{
          boolean cambio=false;
          for (int i = 0; i < nodo.nroDeDatosNoVacios()&& !cambio; i++) {
              if(dato.compareTo(nodo.getDato(i))==0){
                  return nodo.getDato(i);
              }
              if(dato.compareTo(nodo.getDato(i))<0){
                  nodo=nodo.getHijo(i);
                  cambio= true;       
              }   
          }
          if(!cambio){
              nodo=nodo.getHijo(nodo.nroDeDatosNoVacios());
          }
      }while(!NodoMvias.esNodoVacio(nodo));
      return null;
  }
  //numero de hojas q tiene un arbol
  public int numeroHojas(){
     return numeroHojas(this.raiz); 
  }
  
  private int numeroHojas(NodoMvias<T> nodo){
    if(NodoMvias.esNodoVacio(nodo)) { 
        return 0;
    }
    int cantidad=0;
    if(nodo.esHoja()){
        cantidad++;
    }
      for (int i = 0; i <=nodo.nroDeDatosNoVacios(); i++) {
         cantidad+=numeroHojas(nodo.getHijo(i)) ;
      }
      return cantidad;
  }
  //cantidad de datos no vacios  q tiene ela rbbol
  public int cantidadDeDatosVacio(){
      return cantidadDeDatosVacio(this.raiz);
  }
  private int cantidadDeDatosVacio(NodoMvias<T>nodo){
      if(NodoMvias.esNodoVacio(nodo))return 0;
      int cant=0;
      cant+=(orden-1)- nodo.nroDeDatosNoVacios();
      for (int i = 0; i <=nodo.nroDeDatosNoVacios(); i++) {
         cant+=cantidadDeDatosVacio(nodo.getHijo(i));
       }   
      return cant;
   }
  
}

