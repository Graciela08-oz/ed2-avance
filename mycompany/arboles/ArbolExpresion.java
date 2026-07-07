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
public class ArbolExpresion extends ArbolBinarioBase<Object>{    

    @Override
    public int size() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

 
           static  class NodoExpresion extends NodoBinario<Object>{
            
                 public NodoExpresion(Object unDato)
                 { 
                     super(unDato);
                 }
                 
                 public NodoExpresion (NodoExpresion hijoIzq,   Object dato,NodoExpresion hijoDer){
                        super(dato);
                        super.hijoIzquierdo=hijoIzq;
                        super.hijoDerecho=hijoDer;
                        
                 }
      
       }
     
     // ===============CONSTRUCTOR================
        public  ArbolExpresion(String[] expresion)
        {
            Stack<NodoExpresion> pilaDeNodos = new Stack<>();
            for (String token : expresion) {
                
              if(esOperador(token)){
                    if(pilaDeNodos.size()<2)
                    {
                        throw new IllegalArgumentException("Expresion mal formada");
                    }
                    NodoExpresion hijoDerecho=pilaDeNodos.pop();
                    NodoExpresion hijoIzquierdo=pilaDeNodos.pop();
                    NodoExpresion nodoExpresion=new NodoExpresion(hijoIzquierdo, token.charAt(0),hijoDerecho);
                    pilaDeNodos.push(nodoExpresion);
                
                
            }
            else{
                    try{
                    Double numero =Double.parseDouble(token);
                    NodoExpresion nodoNumero=new  NodoExpresion(numero);
                    pilaDeNodos.push(nodoNumero);
                    
                            } catch (Exception ex){
                        throw new IllegalArgumentException("Token numerico invalido");
                           }
                         
                      }
            
             }
             if(pilaDeNodos.size()!=1)
             {
                 throw new IllegalArgumentException("Expresion mal formado: Sobran Operandos ");
             }
             super.raiz=pilaDeNodos.pop();
            
        }
    ///===========VALIDACIONES===================
    /// @param token=
    /// @return 
 
     public boolean esOperador(String token)
     { 
      return token.length()==1 && "+-*/^".contains(token);
    }
     private boolean esArbolVacio(NodoExpresion nodo)
     {
         return nodo==null;
     }
    
    //--------tarea Evaluar------
    
    public double evaluar()
    {
        return evaluarRec((NodoExpresion)super.raiz);
    }
    //-----evaluar-------
    private double evaluarRec(NodoExpresion nodo)
    {
         if(esArbolVacio(nodo))
         {
             throw new IllegalArgumentException("Arbol vacio"); 
         }
    
         if(esNodoVacio(nodo.hijoIzquierdo) && esNodoVacio(nodo.hijoDerecho))
         {
             return (Double )nodo.dato;//si es hoja
         }
        
         double Izq=evaluarRec((NodoExpresion) nodo.hijoIzquierdo);
          double Der=evaluarRec((NodoExpresion) nodo.hijoDerecho);
          
          char operador= (char)nodo.dato;
          switch (operador)
          {
              case '+': return Izq+Der;
               case '-': return Izq-Der;
                case '*': return Izq*Der;
               case '/':
                   if(Der==0 )
                       throw new ArithmeticException("Division por cero");
                               return Izq/Der;  
                case '^': return Math.pow(Izq,Der);
                default:
                 throw new IllegalArgumentException("Operador inválido: " + operador);
             
          }
    }

   
 //-----------------infija ----------
public String infija() {
    return infijaRec((NodoExpresion) super.raiz);
}

private String infijaRec(NodoExpresion nodo) {
    if (nodo == null) return "";

    if (nodo.hijoIzquierdo == null && nodo.hijoDerecho == null) {
        return nodo.dato.toString();
    }
    return "(" 
        + infijaRec((NodoExpresion) nodo.hijoIzquierdo)
        + nodo.dato.toString()
        + infijaRec((NodoExpresion) nodo.hijoDerecho)
        + ")";
}
//--------------------prefija
 public String prefija() {

        return prefijaRec(
                (NodoExpresion) super.raiz
        ).trim();
    }

    private String prefijaRec(NodoExpresion nodo) {

        if (nodo == null) {
            return "";
        }

        return nodo.dato + " "
                + prefijaRec(
                        (NodoExpresion) nodo.hijoIzquierdo
                )
                + prefijaRec(
                        (NodoExpresion) nodo.hijoDerecho
                );
    }
//--------------------postfija
public String postfija() {
    return postfijaRec((NodoExpresion) super.raiz).trim();
}

private String postfijaRec(NodoExpresion nodo) {
    if (nodo == null) return "";

    return postfijaRec((NodoExpresion) nodo.hijoIzquierdo)
         + postfijaRec((NodoExpresion) nodo.hijoDerecho)
         + nodo.dato.toString() + " ";
}


           @Override
public void imprimir() {
   System.out.println(this.toString());
}

  
}
      
        
   

             
           
           

