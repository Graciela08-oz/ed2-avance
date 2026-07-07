/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.arboles;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

/**
 *
 * @author ERIKA GRACIELA
 * @param <T>
 */
/* cada nodo tiene datos e hijos */
public class ArbolB<T extends Comparable<T>> extends ArbolMVias<T>{
     private static final NodoMvias<?> NODO_VACIO = null;
    public ArbolB()
    {
        super();
    }
   
    public ArbolB(int orden)
    {
        super(orden);
    }
    
    public int getNroMaximoDeHijos()
    {
        return orden ;
    }
    public int getNroMaximoDeDatos()
    {
        return orden -1;
    }
    public int getNroMinimoDeDatos()
    {
        return (int)Math.ceil(getNroMaximoDeDatos()/2.0);
    }
    public int getNroMinimoDeHijos()
    {
       return  getNroMinimoDeDatos()+1;
    }
    
    @Override
    public void insertar(T dato)
    {
        if(dato== null)
        {
            throw new  IllegalArgumentException("No se permiten datos vacios ");          
        }
        //caso 1 no existe - crar
        if(esArbolVacio())
        {
            this.raiz= new NodoMvias<>(this.orden,dato);
            return;
        }
        Stack<NodoMvias<T>> pilaDeAnsestros=  new Stack<>();
        NodoMvias<T> nodoAux=this.raiz;
        do{
            int posDatoInsertar=super.obtenerPosicionDeDatoEnNodo(nodoAux, dato);
            if(posDatoInsertar!=POSICION_INVALIDA)
            {
                throw new IllegalArgumentException("el dato ya existe ");
            }
            //caso 2 nodo es hoja 
            
            if(nodoAux.esHoja())// es hoja
            {
                super.insertarDatoEnNodoOrdenado(nodoAux, dato);
                if(nodoAux.estanDatosLLenos())
                {
                   dividirYEmpujar(nodoAux,pilaDeAnsestros );
                }
                return;
            }
            else// no es hoja 
            {
                int posBajar= super.obtenerPosicionPorDondeBajar(nodoAux, dato);
                pilaDeAnsestros.push(nodoAux);
                nodoAux=nodoAux.getHijo(posBajar);
            }
        }while(!NodoMvias.esNodoVacio(nodoAux));
        
    }
    //----------Dividir y Empujar
    private void dividirYEmpujar(NodoMvias<T> nodo,Stack<NodoMvias<T>>pila)
    {
       //paso 1 buscar el dato del medio 
       int posMedio=nodo.nroDeDatosNoVacios()/2;
       T datoMedio=nodo.listaDeDatos.get(posMedio);
       //paso 2  creamos 2 nodos 
       NodoMvias<T> nodoIzq= new NodoMvias<>(orden);
       NodoMvias<T> nodoDer= new NodoMvias<>(orden);
       //paso 3 copiamos los datos 
        int p=0;// izq
        for (int i = 0; i < posMedio; i++) {
            nodoIzq.setDato(p, nodo.getDato(i));
            p++;
        }
        p=0;//deer
        for (int i = posMedio+1; i < nodo.nroDeDatosNoVacios(); i++) {
            nodoDer.setDato(p, nodo.getDato(i));
            p++;
        }
        //paso 4 si tiene hijos copia los hoijos
       if(!nodo.esHoja())
       {
           for (int i = 0; i <=posMedio; i++) {
               nodoIzq.setHijo(i,nodo.getHijo(i));
           }
           p=0;
           for (int i = posMedio+1; i <=nodo.nroDeDatosNoVacios(); i++) {
               nodoDer.setHijo(p, nodo.getHijo(i));
               p++;
           }
       }//paso 5 subir los datos del medio
       if(pila.isEmpty())//caso A no hay padre  
       {
           NodoMvias<T> nuevaRaiz=new NodoMvias<>(orden,datoMedio);
           nuevaRaiz.setHijo(0, nodoIzq);
           nuevaRaiz.setHijo(1, nodoDer);
           this.raiz=nuevaRaiz;
           return ;
       }
       //caso B con padre 
        //inserta el dato del medio
        NodoMvias<T> padre=pila.pop();
        insertarDatoEnNodoOrdenado(padre, datoMedio);
       
        int posPadre=obtenerPosicionPorDondeBajar(padre, datoMedio);
        //mover una posicion al aderecha para hace r espacio
        for (int i = padre.nroDeDatosNoVacios(); i>posPadre; i--) {
            padre.setHijo(i, padre.getHijo(i-1));
        }
        //conectar nuevos hijos 
        padre.setHijo(posPadre, nodoIzq);
        padre.setHijo(posPadre+1, nodoDer);
        if(padre.estanDatosLLenos())
        {
            dividirYEmpujar(padre,pila);
        }
      
    }
    //_____________ELIMINAR____________//
    
   
    
    @Override
    public void eliminar(T  dato)
    {
        if(dato==null)
        {
            throw new IllegalArgumentException("el dato no existe o ya fue eliminado");
        }
        Stack<NodoMvias<T>> pilaDeNodos= new Stack<>();
        NodoMvias<T> nodo=this.raiz;
        NodoMvias<T> nodoEliminar=(NodoMvias<T>) NODO_VACIO;
        int posEliminar=POSICION_INVALIDA;
        while(!esNodoVacio(nodo))
        {
            //paso 1 buscamos el dato a eliminar 
            int posDato=obtenerPosicionDeDatoEnNodo(nodo, dato);
            if(posDato!=POSICION_INVALIDA) {
               nodoEliminar=nodo;//guarda el nodo
               posEliminar=posDato;//gurda la por
               nodo=(NodoMvias<T>)NODO_VACIO;
            }else{
                int posBajar=obtenerPosicionPorDondeBajar(nodo, dato);
                pilaDeNodos.push(nodo);//antes de bajar guarda el padre
                nodo=nodo.getHijo(posBajar);
            }
        }//sale cuando ya se entro el dato 
        if(nodoEliminar.esHoja()){
            eliminarDatoDePosicion(nodoEliminar, posEliminar);
            if(nodoEliminar.nroDeDatosNoVacios()<getNroMinimoDeDatos()){
               prestarOFusionar(nodoEliminar,pilaDeNodos);
            }
        }
        else{
            pilaDeNodos.push(nodoEliminar);
            NodoMvias<T> nodoPredecesor= obterNodoDelPredecesor(nodoEliminar.getHijo(posEliminar),pilaDeNodos);//imple
           
            T datoPredecesor=nodoPredecesor.getDato(nodoPredecesor.nroDeDatosNoVacios()-1);
            eliminarDatoDePosicion(nodoPredecesor, nodoPredecesor.nroDeDatosNoVacios()-1);
            
            nodoEliminar.setDato(posEliminar,datoPredecesor);
            if(nodoPredecesor.nroDeDatosNoVacios()<getNroMinimoDeDatos()){
               prestarOFusionar(nodoPredecesor,pilaDeNodos);
            }
        }  
    }
    //prestar o fusionarse 
    private void prestarOFusionar(NodoMvias<T> nodo ,Stack<NodoMvias<T>> pilaDeAncestros){
         NodoMvias<T> padre=pilaDeAncestros.pop();
         int posHijo=obtenerPosicionDeHijo(padre,nodo);
         if(prestarseHermanoDerecho(padre ,nodo,posHijo)){
             return ;
         }if(prestarseHermanoIzquierdo(padre ,nodo,posHijo)){
             return ;
         }
         fusionarse(nodo,padre,posHijo,pilaDeAncestros); 
    }
    //prestar*/
    private int obtenerPosicionDeHijo(NodoMvias<T> padre,NodoMvias<T> hijo)  {
        for (int i = 0; i <=padre.nroDeDatosNoVacios(); i++) {
            if(padre.getHijo(i)==hijo) {
                return i;
            }
        }
        return POSICION_INVALIDA;
    }
    
    //obtener nodo predesesor 
   private NodoMvias<T> obterNodoDelPredecesor(NodoMvias<T> nodo,Stack<NodoMvias<T>> pila) {
       while(!nodo.esHoja()){
           pila.push(nodo);
           int posDerecha=nodo.nroDeDatosNoVacios();
           nodo=nodo.getHijo(posDerecha);
       }
       return nodo;
    }
    //prestarse hermano derecho 
    private boolean prestarseHermanoIzquierdo(NodoMvias<T> padre, NodoMvias<T> nodo, int posHijo) {
    if (posHijo <= 0) return false; 
    NodoMvias<T> izq = padre.getHijo(posHijo - 1);
    if (izq.nroDeDatosNoVacios() > getNroMinimoDeDatos()) {
        super.insertarDatoEnNodoOrdenado(nodo, padre.getDato(posHijo - 1));
        if (!nodo.esHoja()) {
            nodo.setHijo(0, izq.getHijo(izq.nroDeDatosNoVacios()));
        }
        padre.setDato(posHijo - 1, izq.getDato(izq.nroDeDatosNoVacios() - 1));
        super.eliminarDatoDePosicion(izq, izq.nroDeDatosNoVacios() - 1);
        return true;
        }
     return false;
    }
    private boolean prestarseHermanoDerecho(NodoMvias<T> padre, NodoMvias<T> nodo, int posHijo) {
    if (posHijo >= padre.nroDeDatosNoVacios()) return false; // No tiene hermano derecho
    
    NodoMvias<T> der = padre.getHijo(posHijo + 1);
    if (der.nroDeDatosNoVacios() > getNroMinimoDeDatos()) {
        nodo.setDato(nodo.nroDeDatosNoVacios(), padre.getDato(posHijo));
        if (!nodo.esHoja()) {
            nodo.setHijo(nodo.nroDeDatosNoVacios(), der.getHijo(0));
            for (int i = 0; i < der.nroDeDatosNoVacios(); i++) {
                der.setHijo(i, der.getHijo(i + 1));
            }
        }
        padre.setDato(posHijo, der.getDato(0));
        super.eliminarDatoDePosicion(der, 0);
        return true;
    }
    return false;
}
    private void fusionarse(NodoMvias<T> padre, NodoMvias<T> nodo, int posHijo, Stack<NodoMvias<T>> pilaDeAncestros) {
        int posPadreDato;
        NodoMvias<T> izq, der;
       if (posHijo > 0) { // El nodo tiene un hermano a su izquierda
            izq = padre.getHijo(posHijo - 1);
            der = nodo;
            posPadreDato = posHijo - 1; // El dato del padre que está al medio de ambos
       } else { // El nodo es el primer hijo, así que usamos a su hermano derecho
            izq = nodo;
            der = padre.getHijo(posHijo + 1);
            posPadreDato = posHijo; // El dato del padre que está al medio de ambos
        }
     izq.setDato(izq.nroDeDatosNoVacios(), padre.getDato(posPadreDato));
        int inicioCopia = izq.nroDeDatosNoVacios();
        for (int i = 0; i < der.nroDeDatosNoVacios(); i++) {
            izq.setDato(inicioCopia + i, der.getDato(i));
        if (!der.esHoja()) {
            izq.setHijo(inicioCopia + i, der.getHijo(i));
        }
        }
        if (!der.esHoja()) {
            izq.setHijo(inicioCopia + der.nroDeDatosNoVacios(), der.getHijo(der.nroDeDatosNoVacios()));
        }
  
    super.eliminarDatoDePosicion(padre, posPadreDato);
    for (int i = posPadreDato + 1; i <= padre.nroDeDatosNoVacios() + 1; i++) {
        padre.setHijo(i, padre.getHijo(i + 1));
    }
    if (padre.nroDeDatosNoVacios() < getNroMinimoDeDatos()) {
        prestarOFusionar(padre, pilaDeAncestros);
    }
}
    
    //______________BUSCAR_____________//
    @Override
    public T buscar(T dato)
    {   if(esArbolVacio())throw new IllegalArgumentException("no existe");
        Queue<NodoMvias<T>> cola= new LinkedList<>();
        cola.offer(this.raiz);
        do
        {
            NodoMvias<T> nodo=cola.poll();
            for (int i = 0; i <nodo.nroDeDatosNoVacios(); i++) {
               if(nodo.getDato(i).compareTo(dato)==0) 
                   return nodo.getDato(i);
            }
            for (int i = 0; i <=nodo.nroDeDatosNoVacios(); i++) {
                if(!nodo.esHijoVacio(i))
                    cola.offer(nodo.getHijo(i));
            }
            
        }while(!cola.isEmpty());
        return null;
    }
    //devolver predesesor InOden 
    public T obtenerPredecesorInOrden(NodoMvias<T>nodo,int pos)
    {
        NodoMvias<T> nodoAux=nodo.getHijo(pos);
        while(!esNodoVacio(nodoAux.getHijo(nodoAux.nroDeDatosNoVacios())))
        {
            nodoAux=nodoAux.getHijo(nodoAux.nroDeDatosNoVacios());
        }
        return nodoAux.getDato(nodoAux.nroDeDatosNoVacios()-1);
    }
    //devolver el susesorInOrden
    public T obtenerelSucesorInOrden(NodoMvias<T>nodo,int pos)
    {
        NodoMvias<T> nodoAux=nodo.getHijo(pos+1);
        while(!esNodoVacio(nodoAux.getHijo(0)))
        {
            nodoAux=nodoAux.getHijo(0);
        }
        return nodoAux.getDato(0);
                
    }
    // contar cuantos  nodos estan con los dato lleno apartir de un nivel
    public int cantNodosLlenos(int nivel)
    {
        if(esArbolVacio())return 0;
        int nivelActual=0;
        int cant=0;
        Queue<NodoMvias<T>> cola =new LinkedList<>();
        cola.offer(this.raiz);
        do
        {   
            int cantidad=cola.size();
            for (int i = 0; i < cantidad; i++) {
                NodoMvias<T> nodo=cola.poll();
                if(nivelActual>=nivel && nodo.estanDatosLLenos())
                {
                    cant++;
                }
                for (int j = 0; j <=nodo.nroDeDatosNoVacios(); j++) {
                    if(!esNodoVacio(nodo.getHijo(j)))
                        cola.offer(nodo.getHijo(j));
                }
            }
           nivelActual ++;
        }while(!cola.isEmpty());
        return cant;
    }
}
