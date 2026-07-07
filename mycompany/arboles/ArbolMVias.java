/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.arboles;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 *
 * @author ERIKA GRACIELA
 * @param <T>
 */
public class ArbolMVias<T extends Comparable<T>> extends  ArbolBinarioBusqueda<T> {
     protected NodoMvias<T> raiz;
     protected int orden;
     protected static final NodoMvias NODO_VACIO=null;
     protected static final Object DATO_VACIO=null;
     protected static final int POSICION_INVALIDA=-1;
     protected static final int ORDEN_MINIMO=3;
     //instanciar
     public ArbolMVias()
     {
         this.orden=ArbolMVias.ORDEN_MINIMO;
     }
     public ArbolMVias(int orden){
         if(orden<ArbolMVias.ORDEN_MINIMO)
         {
             throw new IllegalArgumentException("valor invalido");
         }
         this.orden=orden;
     }
     @Override
     public void insertar(T datoAInsertar) {
        if (datoAInsertar == null) {
            throw new IllegalArgumentException("No se aceptan datos vacio");
        }
        if (esArbolVacio()) {
            this.raiz = new NodoMvias<>(this.orden, datoAInsertar);
            return;
        }
        NodoMvias<T> nodoAux = this.raiz;
        do {
            int posicionDeDatoAInsertar = obtenerPosicionDeDatoEnNodo(
                    nodoAux, datoAInsertar);
            if ((posicionDeDatoAInsertar != POSICION_INVALIDA)) {
                throw new IllegalArgumentException("el dato existe ");
            }
            if (nodoAux.esHoja()) {
                if (nodoAux. estanDatosLLenos()) {
                    int posicionPorDondeBajar = obtenerPosicionPorDondeBajar(
                            nodoAux, datoAInsertar);
                    NodoMvias<T> nuevoNodo = new NodoMvias<>(orden, datoAInsertar);
                    nodoAux.setHijo(posicionPorDondeBajar, nuevoNodo);
                } else {
                    insertarDatoEnNodoOrdenado(nodoAux, datoAInsertar);
                }
                nodoAux = NodoMvias.nodoVacio();
            } else { //no es Hoja
                int posicionPorDondeBajar = obtenerPosicionPorDondeBajar(
                        nodoAux, datoAInsertar);
                if (nodoAux.esHijoVacio(posicionPorDondeBajar)) {
                    NodoMvias<T> nuevoNodo = new NodoMvias<>(orden, datoAInsertar);
                    nodoAux.setHijo(posicionPorDondeBajar, nuevoNodo);
                    nodoAux = NodoMvias.nodoVacio();
                } else {
                    nodoAux = nodoAux.getHijo(posicionPorDondeBajar);
                }
            }
        } while (!NodoMvias.esNodoVacio(nodoAux));
    }

    protected void insertarDatoEnNodoOrdenado(NodoMvias<T> nodoAux, T datoAInsertar) {
        int posicionDeDatoAInsertar = obtenerPosicionPorDondeBajar(
                nodoAux, datoAInsertar);
        for (int i = nodoAux.nroDeDatosNoVacios(); i > posicionDeDatoAInsertar; i--) {
            T datoDelNodo = nodoAux.getDato(i - 1);
            nodoAux.setDato(i, datoDelNodo);
        }
        nodoAux.setDato(posicionDeDatoAInsertar, datoAInsertar);
    }
    
    protected int obtenerPosicionPorDondeBajar(NodoMvias<T> nodoAux, T datoAInsertar) {
        for (int i = 0; i < nodoAux.nroDeDatosNoVacios(); i++) {
            T datoDelNodo = nodoAux.getDato(i);
            if (datoAInsertar.compareTo(datoDelNodo) < 0) {
                return i;
            }
        }
        return nodoAux.nroDeDatosNoVacios();
    }

    protected int obtenerPosicionDeDatoEnNodo(NodoMvias<T> nodoAux, T datoAInsertar) {
        for (int i = 0; i < nodoAux.nroDeDatosNoVacios(); i++) {
            T datoDelNodo = nodoAux.getDato(i);
            if (datoAInsertar.compareTo(datoDelNodo) == 0) {
                return i;
            }
        }
        return POSICION_INVALIDA;
    } 
     @Override
    public void eliminar(T datoAEliminar) {
        if (datoAEliminar == null) {
            throw new IllegalArgumentException("No se permiten datos vacios");
        }
        this.raiz = eliminar(this.raiz, datoAEliminar);
    }

    private NodoMvias<T> eliminar(NodoMvias<T> nodoActual, T datoEliminar)
    {
        //CASO BASE el dato no existe
        if(NodoMvias.esNodoVacio(nodoActual))
        {
            throw new IllegalArgumentException("el dato no exite o ya fue eliminado");
        }
        //buscar la posicion del dato
        int pos =obtenerPosicionDeDatoEnNodo(nodoActual, datoEliminar);
        if(pos!=POSICION_INVALIDA)//existe el dato en el nodo
        {
            //CASO 1 el nodo es una hoja
            if(nodoActual.esHoja())
            {
               eliminarDatoDePosicion(nodoActual,pos);
               if(nodoActual.nroDeDatosNoVacios()==0)
               {
                   return NodoMvias.nodoVacio();
               }
               return nodoActual;          
            }
            //CASO 2 hay hijos posteriores 
            if(existenHijosDespuesDePosicion(nodoActual,pos))
            {
                T sucesor=obtenerSucesorInOrden(nodoActual,pos);
                NodoMvias<T> nuevoHijo=eliminar(nodoActual.getHijo(pos+1),sucesor);
                nodoActual.setDato(pos, sucesor);
                nodoActual.setHijo(pos+1,nuevoHijo);  
            }
            else
            {//CASO 3 no hay hijos posteriores 
               T predecesor=obtenerPredecesorInOrden(nodoActual, pos);
               nodoActual.setDato(pos, predecesor);
               NodoMvias<T>nuevoHijo=eliminar(nodoActual.getHijo(pos),predecesor);
               nodoActual.setHijo(pos, nuevoHijo);
               
            }
             return nodoActual;
        }
        //el dato no esta en el nodo ,bajar al hijo 
        int posBajar=obtenerPosicionPorDondeBajar(nodoActual, datoEliminar);
        NodoMvias<T> nuevoHijo=eliminar(nodoActual.getHijo(posBajar),datoEliminar);
        nodoActual.setHijo(posBajar, nuevoHijo);
        return nodoActual;
    }
       //------------metodo auxiliare para eliminar 
     private T obtenerPredecesorInOrden(NodoMvias<T> nodoActual, int pos) {
        NodoMvias<T> nodoAux=nodoActual.getHijo(pos);
        int ultimoHijo=nodoAux.nroDeDatosNoVacios();
        
        while(!NodoMvias.esNodoVacio(nodoAux.getHijo(ultimoHijo)))
        {
            nodoAux=nodoAux.getHijo(nodoAux.nroDeDatosNoVacios());
        }
        return nodoAux.getDato(ultimoHijo-1);
        
    }

    private T obtenerSucesorInOrden(NodoMvias<T> nodoActual, int posicion) {
      NodoMvias<T> nodoAux=nodoActual.getHijo(posicion+1); //ba al derecha 
      while(!NodoMvias.esNodoVacio(nodoAux.getHijo(0)))
      {
          nodoAux=nodoAux.getHijo(0); 
      }
      return nodoAux.getDato(0);
    }

    private boolean existenHijosDespuesDePosicion(NodoMvias<T> nodoActual, int i) {
        while (i <= nodoActual.nroDeDatosNoVacios()) {
            NodoMvias<T> nodoHijo = nodoActual.getHijo(i);
            if (!NodoMvias.esNodoVacio(nodoHijo)) {
                return true;
            }
            i++;
        }
        return false;
    }

    protected void eliminarDatoDePosicion(NodoMvias<T> nodoActual, int pos) {
        for (int j = pos; j < nodoActual.nroDeDatosNoVacios() - 1; j++) {
            T datoAMover = nodoActual.getDato(j + 1);
            nodoActual.setDato(j, datoAMover);
        }
        T datoVacio = (T)NodoMvias.datoVacio();
        nodoActual.setDato(nodoActual.nroDeDatosNoVacios()-1, datoVacio);
    }
     @Override
       public T buscar(T datoABuscar) {
        if (!this.esArbolVacio()) {
            NodoMvias<T> nodoAux = this.raiz;
            do {
                boolean cambioDeNodoAux = false;
                for (int i = 0; i < nodoAux.nroDeDatosNoVacios() &&
                        !cambioDeNodoAux; i++) {
                    T datoNodoAux = nodoAux.getDato(i);
                    if (datoABuscar.compareTo(datoNodoAux) == 0) {
                        return datoABuscar;
                    }
                    if (datoABuscar.compareTo(datoNodoAux) < 0) {
                        nodoAux = nodoAux.getHijo(i);
                        cambioDeNodoAux = true;
                    }
                }
                if (!cambioDeNodoAux) {
                    nodoAux = nodoAux.getHijo(nodoAux.nroDeDatosNoVacios());
                }
            } while (!NodoMvias.esNodoVacio(nodoAux));
        }
        return null;
    }
     @Override
    public  boolean contiene(T dato)
    {
        return false;
    }
     @Override
    public int size()
    {
        return size(this.raiz);
    }
    private int size(NodoMvias<T> nodoAux) {
        if (NodoMvias.esNodoVacio(nodoAux)) {
            return 0;
        }
        int sizeTotal = 0;
        for (int i = 0; i <= nodoAux.nroDeDatosNoVacios(); i++) {
            sizeTotal = sizeTotal + size(nodoAux.getHijo(i));
        }
        return sizeTotal + 1;
    }
      public int altura() {
        return altura(this.raiz);
    }
    private int altura(NodoMvias<T> nodoAux) {
        if (NodoMvias.esNodoVacio(nodoAux)) {
            return 0;
        }
        int alturaMayor = 0;
        for (int i = 0; i <= nodoAux.nroDeDatosNoVacios(); i++) {
            int alturaDelHijoActual = altura(nodoAux.getHijo(i));
            if (alturaDelHijoActual > alturaMayor) {
                alturaMayor = alturaDelHijoActual;
            }
        }
        return alturaMayor + 1;
    }
     @Override
    public void vaciar() {
        this.raiz = NodoMvias.nodoVacio();
    }

    /**
     *
     * @return
     */
    @Override
    public boolean esArbolVacio() {
        return NodoMvias.esNodoVacio(raiz);
    }
    public int nivel() {
        return 0;
    }
     @Override
    public List<T> recorridoEnInOrden() {
        return List.of();
    }
     @Override
    public List<T> recorridoEnPreOrden() {
        List<T> recorrido = new ArrayList<>();
        recorridoEnPreOrden(this.raiz, recorrido);
        return recorrido;
    }
    private void recorridoEnPreOrden(NodoMvias<T> nodoAux, List<T> recorrido) {
        if (NodoMvias.esNodoVacio(nodoAux)) {
            return;
        }
        for (int i = 0; i < nodoAux.nroDeDatosNoVacios(); i++) {
            recorrido.add(nodoAux.getDato(i));
            recorridoEnPreOrden(nodoAux.getHijo(i), recorrido);
        }
        recorridoEnPreOrden(nodoAux.getHijo(nodoAux.nroDeDatosNoVacios()), recorrido);
    }
     @Override
    public List<T> recorridoEnPostOrden() {
        List<T> recorrido = new ArrayList<>();
        recorridoEnPostOrden(this.raiz, recorrido);
        return recorrido;
    }
    private void recorridoEnPostOrden(NodoMvias<T> nodoAux, List<T> recorrido) {
        if (NodoMvias.esNodoVacio(nodoAux)) {
            return;
        }
        recorridoEnPostOrden(nodoAux.getHijo(0), recorrido);
        for (int i = 0; i < nodoAux.nroDeDatosNoVacios(); i++) {
            recorridoEnPostOrden(nodoAux.getHijo(i + 1), recorrido);
            recorrido.add(nodoAux.getDato(i));
        }
    }
     @Override
    public List<T> recorridoPorNiveles() {
        List<T> recorrido = new LinkedList<>();
        if (!this.esArbolVacio()) {
            Queue<NodoMvias<T>> colaDeNodos = new LinkedList<>();
            colaDeNodos.offer(this.raiz);
            do {
                NodoMvias<T> nodoAux = colaDeNodos.poll();
                for (int i = 0; i < nodoAux.nroDeDatosNoVacios(); i++) {
                    recorrido.add(nodoAux.getDato(i));
                    if (!nodoAux.esHijoVacio(i)) {
                        colaDeNodos.offer(nodoAux.getHijo(i));
                    }
                }
                if (!nodoAux.esHijoVacio(nodoAux.nroDeDatosNoVacios())) {
                    colaDeNodos.offer(nodoAux.getHijo(nodoAux.nroDeDatosNoVacios()));
                }
            } while (!colaDeNodos.isEmpty());
        }
        return recorrido;
    }
    //---- METODOS DE CONTAR ---
    public int nroHojasEnArbol()
    {
        return nroHojasEnArbol(this.raiz);
    }
    private int nroHojasEnArbol(NodoMvias<T> nodo)
    {
       if(NodoMvias.esNodoVacio(nodo))return 0;
       if(nodo.esHoja())return 1;
       int cant=0;
       
        for (int i = 0; i <=nodo.nroDeDatosNoVacios(); i++) {
            cant+=nroHojasEnArbol(nodo.getHijo(i));
        }
       return cant;
    }
    public int nroHojasArbolI()
    {
       if(esArbolVacio()) return 0;
       int cant=0;
       Queue<NodoMvias<T>>cola=new LinkedList<>();
       cola.offer(raiz);
       do{
           NodoMvias<T> nodo=cola.poll();
           if(nodo.esHoja())
           {
               cant++;
           }
           else
           {
               for (int i = 0; i <=nodo.nroDeDatosNoVacios(); i++) {
                 if(!nodo.esHijoVacio(i))
                 {
                     cola.offer(nodo.getHijo(i));
                 }
               }
           }
           
       }while(!cola.isEmpty());
       return cant;
    }
     
    public int nroDatosVacios()
    {
      if(esArbolVacio())return 0;
      int cant=0;
      Queue<NodoMvias<T>>cola=new LinkedList<>();
      cola.offer(this.raiz);
      do{
          NodoMvias<T>nodo=cola.poll();
          cant+=(this.orden-1)-nodo.nroDeDatosNoVacios();
          for (int i = 0; i <=nodo.nroDeDatosNoVacios(); i++) {
              if(!nodo.esHijoVacio(i))
              {
                  cola.offer(nodo.getHijo(i));
              }
          }
      }while(!cola.isEmpty());
      return cant;
    }
    public boolean nroDeHijosParOHojas() {
        return nroDeHijosParOHojas(this.raiz);
    }
    private boolean nroDeHijosParOHojas(NodoMvias<T> nodoActual) {
        if (NodoMvias.esNodoVacio(nodoActual)) {
            return false;
        }
        if (nodoActual.esHoja()) {
            return true;
        }

        if (nroHijosNoVacios(nodoActual) % 2 != 0) {
            return false;
        }
        boolean existeSoloHojasOParesNoVacios = true;
        for (int i = 0; i < orden && existeSoloHojasOParesNoVacios; i++) {
            if (!nodoActual.esHijoVacio(i)) {
                existeSoloHojasOParesNoVacios = nroDeHijosParOHojas(nodoActual.getHijo(i));
            }
        }
        return existeSoloHojasOParesNoVacios;
    }
     private int nroHijosNoVacios(NodoMvias<T> nodoActual) {
        int nroHijosNoVacios = 0;
        for (int i = 0; i < orden; i++) {
            if (!nodoActual.esHijoVacio(i)) {
                nroHijosNoVacios++;
            }
        }
        return nroHijosNoVacios;
    }
    
    protected boolean esNodoVacio(NodoMvias<T> nodo)
    {
        return nodo==NODO_VACIO;
    }
     //RECORRIDOS 
     public List<T> recorridoPorNivel()
     {
        List<T> recorrido=new ArrayList<>();
        if(this.esArbolVacio())
        {
            return recorrido;
        }
        Queue<NodoMvias<T>>cola=new LinkedList<>();
        cola.offer(this.raiz);
        do{
            NodoMvias<T>nodo=cola.poll();
            for (int i = 0; i < nodo.nroDeDatosNoVacios(); i++) {
                recorrido.add(nodo.getDato(i));
            }
            //se guarda los hijos 
            for (int i = 0; i <=nodo.nroDeDatosNoVacios(); i++) {
                if(!nodo.esHijoVacio(i))
                {
                    cola.offer(nodo.getHijo(i));
                }
            }
            
        }while(!cola.isEmpty());
        return recorrido;
     }
    
    
     public String toStringVertical() {
        // Si el árbol está vacío
        if (this.raiz == null) {
            return "(raíz) ||\n";
        }
        return toStringVertical("", "(raíz)", this.raiz);
    }
    
      private String toStringVertical(String prefix, String branchLabel, NodoMvias<T> nodoActual) {
        if (nodoActual == null) {
            return prefix + branchLabel + " ||\n";
        }

        // Mostrar todos los datos del nodo
        StringBuilder datosNodo = new StringBuilder("[");
        for (int i = 0; i < nodoActual.nroDeDatosNoVacios(); i++) {
            datosNodo.append(nodoActual.getDato(i));
            if (i < nodoActual.nroDeDatosNoVacios() - 1) {
                datosNodo.append(", ");
            }
        }
        datosNodo.append("]");

        // Comenzamos a construir la salida
        StringBuilder sb = new StringBuilder();
        sb.append(prefix)
                .append(branchLabel)
                .append(" ")
                .append(datosNodo)
                .append("\n");

        // Preparar prefijo para los hijos
        String childPrefix = prefix + "│  ";

        // Mostrar todos los hijos
        for (int i = 0; i < this.orden; i++) {
            NodoMvias<T> hijo = nodoActual.getHijo(i);
            String childLabel = (i == this.orden - 1) ? "└─(" + i + ")" : "├─(" + i + ")";
            if (hijo != null) {
                sb.append(toStringVertical(childPrefix, childLabel, hijo));
            } else {
                sb.append(childPrefix).append(childLabel).append(" ||\n");
            }
        }

        return sb.toString();
    }

    





     
     
}
