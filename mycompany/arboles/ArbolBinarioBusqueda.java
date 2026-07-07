/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.arboles;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;

/**
 *
 * @author ERIKA GRACIELA
 * @param <T>
 */
public class ArbolBinarioBusqueda <T extends Comparable<T>> extends ArbolBinario<T> {
         public ArbolBinarioBusqueda(){
        super();
    }

 //reconstruir un arbol --------
    public ArbolBinarioBusqueda(List<T>  inOrden,List<T> noInOrden,boolean conPreOrden)
    {
        if(inOrden.size()!=noInOrden.size())
        {
            throw new IllegalArgumentException("REcorridos inconsistentes ");
        }
        if(conPreOrden)
        {
            raiz=reconstruirConPreOrden(inOrden,noInOrden);
        }else
        {
            raiz=reconstruirConPostOrden(inOrden,noInOrden);
        }
    }
    //-----RECOSTRUIR CON POST ORDEN  recursiva
    private NodoBinario<T> reconstruirConPostOrden(List<T> inOrden,List<T> postOrden)
    {
        if(inOrden.isEmpty())
            return null;
        T datoDelPadre=postOrden.get(postOrden.size()-1);// cntidad de elementos -1 
        int posDelDatoPadreEnInOrden=obtenerPosicionDeDatoEnInorden(inOrden,datoDelPadre);
        
        //Lista inorden
        List<T> inOrdenIzq=inOrden.subList(0,posDelDatoPadreEnInOrden);
        List<T> inOrdenDer=inOrden.subList(posDelDatoPadreEnInOrden+1,inOrden.size());
        //lista PostOrden
        List<T> postOrdenIzq=postOrden.subList(0,posDelDatoPadreEnInOrden);
        List<T> postOrdenDer=postOrden.subList(posDelDatoPadreEnInOrden, postOrden.size()-1);
        //recontruccion 
        NodoBinario<T> nodoPadre=crearNodo(datoDelPadre);
        nodoPadre.hijoIzquierdo=reconstruirConPostOrden(inOrdenIzq,postOrdenIzq);
        nodoPadre.hijoDerecho=reconstruirConPostOrden(inOrdenDer,postOrdenDer);
        
        return nodoPadre;
  }
    //-------aux obtener posicion del dato en Inorden 
    public int obtenerPosicionDeDatoEnInorden(List<T> inOrden,T dato)
    {  
        for (int i = 0; i < inOrden.size(); i++) {
            if(inOrden.get(i).equals(dato))
            {
              return i;  
            }
        }
        return -1 ;
    }
 //---------Reconstruir arbol Preorden
  public NodoBinario<T> reconstruirConPreOrden(List<T> inOrden,List<T> preOrden)
  {
      if(inOrden.isEmpty())
           return null;
      T datoDelPadre=preOrden.get(0);
      int posDelDatoPadreInOrden=obtenerPosicionDeDatoEnInorden(inOrden,datoDelPadre);
      
      //listas de inOrden
      List<T> inOrdenIzq=inOrden.subList(0,posDelDatoPadreInOrden);
       List<T> inOrdenDer=inOrden.subList(posDelDatoPadreInOrden+1,inOrden.size()); 
       
       //listas con preorden 
        List<T> preOrdenIzq=preOrden.subList(1,posDelDatoPadreInOrden+1); 
        List<T> preOrdenDer=preOrden.subList(posDelDatoPadreInOrden+1,preOrden.size());
       //recontrucion
       NodoBinario<T> nodoPadre=crearNodo(datoDelPadre);
       nodoPadre.hijoIzquierdo=reconstruirConPreOrden(inOrdenIzq,preOrdenIzq);
       nodoPadre.hijoDerecho=reconstruirConPreOrden(inOrdenDer,preOrdenDer);
       return nodoPadre;
  }
 //----------Insertar  ITERTIVA-------------------------  
    public void inserta(T datoInserta)
    {
        if(datoInserta==null){
            throw new IllegalArgumentException("El elemento no puede ser nulo");
          }
        if(esArbolVacio())//si el arbol es vacio crea la raiz
        {
            raiz=crearNodo(datoInserta);
            return;
        }
        NodoBinario<T>  nodoAnterior= null;
        NodoBinario<T> nodoActual=raiz;
        do{
            T datoDelNodoActual=nodoActual.dato;//leo el dato del nodo atual
            nodoAnterior =nodoActual; //se guarda el nodo padre
            if(datoInserta.compareTo(datoDelNodoActual)<0) //si el nuvo dato es menor
            {
                nodoActual=nodoActual.hijoIzquierdo;//va a la izquierda
            }else if(datoInserta.compareTo(datoDelNodoActual)>0) 
            {
                nodoActual=nodoActual.hijoDerecho; //va la derecha
            }
            else
            {
                throw new IllegalArgumentException("El arbol no permite  datos repetidos ");
            }
      
        }while(!esNodoVacio(nodoActual));
        NodoBinario<T>  nuevoNodo=crearNodo(datoInserta);
        if(datoInserta.compareTo(nodoAnterior.dato)<0)
        {
            nodoAnterior.hijoIzquierdo=nuevoNodo;
            
        }else{ 
            nodoAnterior.hijoDerecho=nuevoNodo;
        }  
    }
    //----------Insertar RECURSIVA
    public  void insertarR(T datoAInsertar)
    {
        raiz= insertarRec(raiz,datoAInsertar);
    }
    private NodoBinario<T> insertarRec(NodoBinario<T> nodo,T datoAInsertar)
    {
         //caso 1 nodo vacio
        if(nodo==null)
        {
            return crearNodo(datoAInsertar);
        }
        //por izquierda 
        if(datoAInsertar.compareTo(nodo.dato)<0)
        {
           nodo.hijoIzquierdo=insertarRec(nodo.hijoIzquierdo,datoAInsertar);
        }//por la derecha
        else if(datoAInsertar.compareTo(nodo.dato)>0)
        {
           nodo.hijoDerecho=insertarRec(nodo.hijoDerecho,datoAInsertar);
        }//repetodos
        else
        {
            throw new IllegalArgumentException("El Arbol no permite dato repetido");
        }
        
        return nodo;
    }
    //-------Busqueda binaria---
  /*  public boolean Buscar(T datoABuscar)
    {
        NodoBinario<T> nodoActual=raiz;
        while(nodoActual!=null)
        {
            if(datoABuscar.compareTo(nodoActual.dato)==0)
                return true;
            if(datoABuscar.compareTo(nodoActual.dato)<0)
                nodoActual=nodoActual.hijoIzquierdo;
            else
               nodoActual=nodoActual.hijoDerecho; 
        }
        return false ;
        
    }*/
    //--------Buscar ing--------------
    public T buscar(T datoBuscar)
    {
        if(datoBuscar==null)
        {
            throw new IllegalArgumentException("El elemento no puede ser nulo");    
        }
        if(esArbolVacio())
        {
            return null;
        }
        NodoBinario<T> nodoActual=super.raiz;
        do
        {
            T datoDelNodoActual=nodoActual.dato;
            if(datoBuscar.compareTo(datoDelNodoActual)<0)
            {
                nodoActual =nodoActual.hijoIzquierdo;
            }
            else if(datoBuscar.compareTo(datoDelNodoActual)>0)
            {
                nodoActual =nodoActual.hijoDerecho;
            }
            else
            {
                return nodoActual.dato;
            }
        }while(!esNodoVacio(nodoActual));
        return null;
    }
    /*public void eliminar(T datoAEliminar)
    {  if(datoAEliminar==null){
         throw  new IllegalArgumentException("El dato no puede ser nullo");
         }
         super.raiz=eliminar(raiz,datoAEliminar);
    
        
    }
    private void eliminar(NodoBinario<T> nodoActual,T datoAEliminar)
    {
        if(esNodoVacio(nodoActual))
            throw new IllegalArgumentException("Dato A eliminar no se encuentra");
        if(datoAEliminar.compareTo(nodoActual.dato)<0)
        {
            NodoBinario<T> nodoNuevo=eliminar(nodoActual.hijoIzquierdo,datoAEliminar);
        }
            
            
            
    }*/
     
    //----------SON IGULES  ARBOLES --------
    public boolean equalsRec(ArbolBinario<T> arbolDeEntrada){
        return (equalsRec(super.raiz,arbolDeEntrada.raiz));
    }
    
    private boolean equalsRec(NodoBinario<T> nodoActual, NodoBinario<T> nodoDeEntrada){
        //----1 vlidamos q el caso 1 ambos vacios 
        if ( super.esNodoVacio(nodoDeEntrada) && super.esNodoVacio(nodoDeEntrada)) {
            return true;
        }
        //----2-uno vacio y el otro no 
        if(super.esNodoVacio(nodoActual)|| super.esNodoVacio(nodoDeEntrada))
        {
            return false;
        }
        //----------3 si los datos no son iguales 
        if(nodoActual.dato.compareTo(nodoDeEntrada.dato)!=0)
        {
             return false;
        }
        // ----4---comprara los nodo hijos 
        boolean izquierdo=equalsRec(nodoActual.hijoIzquierdo,nodoDeEntrada.hijoIzquierdo);
        if(!izquierdo){return false;
        
        }
        boolean derecho=equalsRec(nodoActual.hijoDerecho,nodoDeEntrada.hijoDerecho);
        if(!derecho){
            return false;
        }
        
      return true;  
    }
    //---------EL MAYOR DE UN ARBOL BINARIO de busqueda----
    public T encontrarElMayor()
    {
        if(esArbolVacio())
        {
            return null;
        }
        NodoBinario<T> actual=raiz;
        while(!esNodoVacio(actual.hijoDerecho))
        {
            actual=actual.hijoDerecho;
        }
        return actual.dato;
            
    }
    //----------imprimir--------------
    //
    void imprimirB()
    {
         System.out.println(this.toString());
    }
    //________ETAPA 1  CONTAR 
        //1.CONTAR HOJAS RECURSIVAS
        public int cantHojas()
        {
            return cantHojas(this.raiz);
        }
        private int cantHojas(NodoBinario<T> nodo){
            if(this.esNodoVacio(nodo))
            {
                return 0;
            }
            if(this.esHoja(nodo))
            {
                return 1;
            }
            return cantHojas(nodo.hijoIzquierdo)+cantHojas(nodo.hijoDerecho);
        }
         //1.CONTAR HOJAS ITERATIVA
        public int cantHoja()
        {
            if(this.esArbolVacio())
            {
                return 0;
            }
            int cantidad=0;
            Stack<NodoBinario<T>>pila=new Stack<>();
            pila.push(raiz);
            while(!pila.isEmpty())
            {
                NodoBinario<T> nodoEnTurno=pila.pop();
                if(esHoja(nodoEnTurno))
                {
                    cantidad++;
                }
                if(!esNodoVacio(nodoEnTurno.hijoIzquierdo))
                {
                    pila.push(nodoEnTurno.hijoIzquierdo);
                }
                if(!esNodoVacio(nodoEnTurno.hijoDerecho))
                {
                    pila.push(nodoEnTurno.hijoDerecho);
                }
            }
            return cantidad;
        }  
        //2.CONTAR NODOS QUE SOLO TENGAN HIJOS IZQUIERDO
        public int cantHijoIzq()
        {
            if(esArbolVacio())
            {
                return 0;
            }
            int cant=0;
            Stack<NodoBinario<T>> pila=new Stack<>();
            pila.push(raiz);
            while(!pila.isEmpty())
            {
                NodoBinario<T> nodo=pila.pop();
                if(!esNodoVacio(nodo.hijoIzquierdo)&& esNodoVacio(nodo.hijoDerecho))
                {
                    cant++;
                }
                if(!this.esNodoVacio(nodo.hijoIzquierdo))
                {
                    pila.push(nodo.hijoIzquierdo);
                }
                 if(!this.esNodoVacio(nodo.hijoDerecho))
                {
                    pila.push(nodo.hijoDerecho);
                }
  
            }
            return cant;
        }
        //3.CONTAR NODOS QUE SOLO TENGA HIJOS DERECHOS
        public int cantHijoDer()
        {
            if(esArbolVacio())
            {
                return 0;
            }
            int cant=0;
            Stack<NodoBinario<T>> pila=new Stack<>();
            pila.push(raiz);
            while(!pila.isEmpty())
            {
                NodoBinario<T> nodo=pila.pop();
                if(esNodoVacio(nodo.hijoIzquierdo)&& !esNodoVacio(nodo.hijoDerecho))
                {
                    cant++;
                }
                if(!this.esNodoVacio(nodo.hijoIzquierdo))
                {
                    pila.push(nodo.hijoIzquierdo);
                }
                 if(!this.esNodoVacio(nodo.hijoDerecho))
                {
                    pila.push(nodo.hijoDerecho);
                }
  
            }
            return cant;
        }
        // 4.CONTAR NODOS COMPLETOS 
        public int cantNodosCom()
        {
           if(esArbolVacio())
           {
               return 0;
           }
           int cant=0;
           Stack<NodoBinario<T>>pila=new Stack<>();
           pila.push(raiz);
           while(!pila.isEmpty())
           {
               NodoBinario<T>nodo=pila.pop();
               if(!esNodoVacio(nodo.hijoIzquierdo)&&!esNodoVacio(nodo.hijoDerecho))
               {
                   cant++;
               }
                if(!this.esNodoVacio(nodo.hijoIzquierdo))
                {
                    pila.push(nodo.hijoIzquierdo);
                }
                 if(!this.esNodoVacio(nodo.hijoDerecho))
                {
                    pila.push(nodo.hijoDerecho);
                }
               
           }
           return cant;
        } 
    //_____ETAPA  2 COMPARACIONES
        // 1.DOS ARBOLES SON IGUALES RECURSIVO
        public boolean sonArbolesIguales(ArbolBinario<T> arbol)
        {
            return sonArbolesIguales(this.raiz,arbol.raiz);
           
        }
        private boolean sonArbolesIguales(NodoBinario<T> nodoActual,NodoBinario<T> nodoEntrada )
        {
           if(esNodoVacio(nodoActual)&&esNodoVacio(nodoEntrada))
           {
             return true;
           }
           if(esNodoVacio(nodoActual) || esNodoVacio(nodoEntrada))
           {
             return false;
           }
           //datos distintos
           if(nodoActual.dato.compareTo(nodoEntrada.dato)!=0)
           {
               return false;
           }
           boolean izquierdo=sonArbolesIguales(nodoActual.hijoIzquierdo,nodoEntrada.hijoIzquierdo);
           if(!izquierdo){
               return false;
           }
           boolean derecho=sonArbolesIguales(nodoActual.hijoDerecho,nodoEntrada.hijoDerecho);
           return derecho;
        }
        //1.DOS ARBOLES SON IGUALES ITERATIVO
        public boolean sonIguales(ArbolBinario<T> arbol2)
        {
            //ambos vacios 
            if(this.esArbolVacio()&& arbol2.esArbolVacio())
            {
                return true;
            }
            //uno vacio
            if(this.esArbolVacio()|| arbol2.esArbolVacio())
            {
                return false;
            }
            Queue<NodoBinario<T>>cola1=new LinkedList<>();
            Queue<NodoBinario<T>>cola2=new LinkedList<>();
            cola1.offer(this.raiz);
            cola2.offer(arbol2.raiz);
            while(!cola1.isEmpty()&&! cola2.isEmpty())
            {
                NodoBinario<T>nodo1=cola1.poll();
                NodoBinario<T>nodo2=cola2.poll();
                //comparar datos
                if(nodo1.dato.compareTo(nodo2.dato)!=0)
                {
                    return false;
                }
                //comparar hijos izquierdos 
                if(esNodoVacio(nodo1.hijoIzquierdo)!= esNodoVacio(nodo2.hijoIzquierdo))
                {
                    return false;
                }
                //comparar derecho
                 if(esNodoVacio(nodo1.hijoDerecho)!= esNodoVacio(nodo2.hijoDerecho))
                {
                    return false;
                }
                //meter izquierdo 
                if(!esNodoVacio(nodo1.hijoIzquierdo))
                {
                    cola1.offer(nodo1.hijoIzquierdo);
                    cola2.offer(nodo2.hijoIzquierdo);
                }
                //meter derecho
                if(!esNodoVacio(nodo1.hijoDerecho))
                {
                  cola1.offer(nodo1.hijoDerecho);
                  cola2.offer(nodo2.hijoDerecho);
                }
            }
              return true;    
        }
        //2.ESPEJO 
        public boolean esEspejo(ArbolBinario<T> arbol2)
        {
            //ambos son vacios
           if(this.esArbolVacio() && arbol2.esArbolVacio())
           {
               return true;
           }
           //almenos 1
           if(this.esArbolVacio() || arbol2.esArbolVacio())
           {
               return false;
           }
           //creamos las pilas
           Queue<NodoBinario<T>> cola1=new LinkedList<>();
           Queue<NodoBinario<T>> cola2=new LinkedList<>();
           //ponemos las raices
           cola1.offer(this.raiz);
           cola2.offer(arbol2.raiz);
           
           //ciclo 
           while(!cola1.isEmpty() && !cola2.isEmpty())
           {
              NodoBinario<T>nodo1=cola1.poll();
              NodoBinario<T>nodo2=cola2.poll();
              //compara datos 
              if(nodo1.dato.compareTo(nodo2.dato)!=0)
              {
                  return false;
              }
              if(nodo1.hijoIzquierdo != nodo2.hijoDerecho)
              {
                  return false ;
              }
              if(nodo1.hijoDerecho!=nodo2.hijoIzquierdo)
              {
                  return false;
              }
              //meter espejo
              if(!esNodoVacio(nodo1.hijoIzquierdo))
              {
                  cola1.offer(nodo1.hijoIzquierdo);
                  cola2.offer(nodo2.hijoDerecho);
              }
              if(!esNodoVacio(nodo1.hijoDerecho))
              {
                  cola1.offer(nodo1.hijoDerecho);
                  cola2.offer(nodo2.hijoIzquierdo);
              }
              
           } 
           return true;
        }
    //ETAPA 3 TRANSFORMACIONES 
       //1.INVERTIR ARBOL  RECURSIVO 
       public void invertir()
       {
          invertir(this.raiz);
       }
       private void invertir(NodoBinario<T> nodo)
       {
           if(this.esNodoVacio(nodo))
           {
               return;
           }
           NodoBinario<T>aux=nodo.hijoIzquierdo;
           nodo.hijoIzquierdo=nodo.hijoDerecho;
           nodo.hijoDerecho=aux;
           invertir(nodo.hijoIzquierdo);
           invertir(nodo.hijoDerecho);
       }
       //1.INVERTIR ARBOL ITERATIVO 
       public void InvertirI()
       {
           if(this.esArbolVacio())
           {
               return;
           }
           Stack<NodoBinario<T>>pila=new Stack<>();
           pila.push(this.raiz);
           while(!pila.isEmpty())
           {
               NodoBinario<T> nodo=pila.pop();
               //intercambio
               NodoBinario<T> aux=nodo.hijoIzquierdo;
               nodo.hijoIzquierdo=nodo.hijoDerecho;
               nodo.hijoDerecho=aux;
               //avanzamos 
               if(!this.esNodoVacio(nodo.hijoIzquierdo))
               {
                   pila.push(nodo.hijoIzquierdo);
               }
               if(!this.esNodoVacio(nodo.hijoDerecho))
               {
                   pila.push(nodo.hijoDerecho);
               }
           }
       }
       // INVERTIR 2 PERO CREANDO OTRO ARBOL recursivo
       public ArbolBinarioBusqueda<T>reflejo()
       {
            ArbolBinarioBusqueda<T>nuevo=new ArbolBinarioBusqueda<>();
            nuevo.raiz=reflejo(this.raiz);
            return nuevo;
       }
       private NodoBinario<T>reflejo(NodoBinario<T> nodo)
       {
            if(esNodoVacio(nodo))
            {
               return null; 
            }
            NodoBinario<T> nuevo=crearNodo(nodo.dato);
            nuevo.hijoIzquierdo=reflejo(nodo.hijoDerecho);
            nuevo.hijoDerecho=reflejo(nodo.hijoIzquierdo);
            return nuevo;      
       }
       // INVERTIR 2 ITERATIVO 
       public ArbolBinarioBusqueda<T> reflejo2()
       {
           ArbolBinarioBusqueda<T> nuevoArbol= new ArbolBinarioBusqueda<>();
           if(this.esArbolVacio()){
              return nuevoArbol;
           }
           nuevoArbol.raiz=crearNodo(this.raiz.dato);
           //crear dos pilas 
           Stack<NodoBinario<T>>pilaOriginal=new Stack<>();
           Stack<NodoBinario<T>>pilaCopia=new Stack<>();
           //meter los datos a la pila 
           pilaOriginal.push(this.raiz);
           pilaCopia.push(nuevoArbol.raiz);
           while(!pilaOriginal.isEmpty())
           {
               NodoBinario<T> original=pilaOriginal.pop();
               NodoBinario<T> copia=pilaCopia.pop();
               if(!esNodoVacio(original.hijoIzquierdo))
               {
                   copia.hijoDerecho=crearNodo(original.hijoIzquierdo.dato);
                   pilaOriginal.push(original.hijoIzquierdo);
                   pilaCopia.push(copia.hijoDerecho);
               }
               if(!esNodoVacio(original.hijoDerecho))
               {
                   copia.hijoIzquierdo=crearNodo(original.hijoDerecho.dato);
                   pilaOriginal.push(original.hijoDerecho);
                   pilaCopia.push(copia.hijoIzquierdo);
               }
           }
           return nuevoArbol; 
       }
       
       
  
       //3 ELIMINAR ABOL
       //4.CLONAR ARBOL 
    // ____ETAPA 4 TRAS   
     
    //arbol reflejo
       public ArbolBinarioBusqueda<T> REFLEJO()
       {
           ArbolBinarioBusqueda<T>nuevoArbol=new ArbolBinarioBusqueda<>();
           if(this.esArbolVacio())
           {
               return null;
           }
           nuevoArbol.raiz=crearNodo(this.raiz.dato);
           Stack<NodoBinario<T>>pilaOriginal=new Stack<>();
           Stack<NodoBinario<T>>pilaCopia=new Stack<>();
           pilaOriginal.push(this.raiz);
           pilaCopia.push(nuevoArbol.raiz);
           while(!pilaOriginal.isEmpty())       
           {
              NodoBinario<T>nodoOriginal=pilaOriginal.pop();
              NodoBinario<T>nodoCopia=pilaCopia.pop();
              if(!esNodoVacio(nodoOriginal.hijoDerecho))
              {
                  pilaOriginal.push(nodoOriginal.hijoDerecho);
                  nodoCopia.hijoIzquierdo=crearNodo(nodoOriginal.hijoDerecho.dato);
                  pilaCopia.push(nodoCopia.hijoIzquierdo);
              }
               if(!esNodoVacio(nodoOriginal.hijoIzquierdo))
              {
                  pilaOriginal.push(nodoOriginal.hijoIzquierdo);
                  nodoCopia.hijoDerecho=crearNodo(nodoOriginal.hijoIzquierdo.dato);
                  pilaCopia.push(nodoCopia.hijoDerecho);
              }
              
           }
          return  nuevoArbol;
       }
      //completo cuando todos los niveles estan llenos  exepto el ultimo
      public boolean esCompleto()
      {
          if(esArbolVacio())
          {
              return true;
          }
            Queue<NodoBinario<T>>cola=new LinkedList<>();
            cola.offer(this.raiz);
             boolean hueco=false;
             while(!cola.isEmpty())
             {
                  NodoBinario<T> nodo=cola.poll();
                 if(!esNodoVacio(nodo.hijoIzquierdo))
                 {
                     if(hueco)
                     {
                         return false;
                     }
                     cola.offer(nodo.hijoIzquierdo);
                 }
                 else
                 {
                     hueco=true;
                 }
                 if(!esNodoVacio(nodo.hijoDerecho))
                 {
                   if(hueco)
                   {
                       return false;
                   }
                   cola.offer(nodo.hijoDerecho);
                 }
                 else
                 {
                     hueco =true;
                 }
                
                 
             }
             return true;
      }
    public int nodosFaltantes()
    {
        int altura=altura();
        int actuales=size();
        int maximo=(int)Math.pow(2,altura)-1;
        return maximo-actuales;
    }
    //sumar el total 
    public List<T> mayores(int k){
        List<T> mayores= new ArrayList<>();
        if(esArbolVacio() || k<=0)
        {
            return mayores;
        }
        Stack<NodoBinario<T>>pila=new Stack<>();
        NodoBinario<T>nodo=this.raiz;
        while(!esNodoVacio(nodo)|| !pila.isEmpty() && mayores.size()<k)
        {
            while(!esNodoVacio(nodo))
            {
                pila.push(nodo);
                nodo=nodo.hijoDerecho;
            
            }
            nodo=pila.pop();
            mayores.add(nodo.dato);
            nodo=nodo.hijoIzquierdo;
            
        }
        return mayores;
    }
    //son  iguales 
    public boolean sonIguales(ArbolBinarioBusqueda<T> arbol2)
    {
       if(esArbolVacio() && arbol2.esArbolVacio())
       {
           return true;
       }
       if(esArbolVacio() || arbol2.esArbolVacio())
       {
           return false;
       }
       Stack<NodoBinario<T>>pila1=new Stack<>();
       Stack<NodoBinario<T>>pila2=new Stack<>();
       pila1.push(this.raiz);
       pila2.push(arbol2.raiz);
       while(!pila1.isEmpty() && !pila2.isEmpty())
       {
           NodoBinario<T>nodo1=pila1.pop();
           NodoBinario<T>nodo2=pila2.pop();
           if(!(nodo1.dato.equals(nodo2.dato)))
           {
              return false;
           }
           // verificar estructura izquierda
        if(esNodoVacio(nodo1.hijoIzquierdo) !=
           esNodoVacio(nodo2.hijoIzquierdo))
        {
            return false;
        }

        // verificar estructura derecha
        if(esNodoVacio(nodo1.hijoDerecho) !=
           esNodoVacio(nodo2.hijoDerecho))
        {
            return false;
        }
           if(!esNodoVacio(nodo1.hijoDerecho))
           {
               pila1.push(nodo1.hijoDerecho);
               pila2.push(nodo2.hijoDerecho);
           }
           if(!esNodoVacio(nodo1.hijoIzquierdo))
           {
               pila1.push(nodo1.hijoIzquierdo);
               pila2.push(nodo2.hijoIzquierdo);
           }
           
       }
       return pila1.isEmpty()&& pila2.isEmpty();
       
    }
    //son iguale recursivo 
  public boolean sonIgualesR(ArbolBinarioBusqueda<T> arbol2)
{
    return sonIgualesR(this.raiz, arbol2.raiz);
}

private boolean sonIgualesR(NodoBinario<T> n1,
                           NodoBinario<T> n2)
{
    if(esNodoVacio(n1) && esNodoVacio(n2))
    {
        return true;
    }

    if(esNodoVacio(n1) || esNodoVacio(n2))
    {
        return false;
    }

    if(!n1.dato.equals(n2.dato))
    {
        return false;
    }

    return sonIgualesR(n1.hijoIzquierdo, n2.hijoIzquierdo)
        && sonIgualesR(n1.hijoDerecho, n2.hijoDerecho);
}
    
 public boolean sonEspejos(ArbolBinarioBusqueda<T> arbol2)
    {
       if(esArbolVacio() && arbol2.esArbolVacio())
       {
           return true;
       }
       if(esArbolVacio() || arbol2.esArbolVacio())
       {
           return false;
       }
       Stack<NodoBinario<T>>pila1=new Stack<>();
       Stack<NodoBinario<T>>pila2=new Stack<>();
       pila1.push(this.raiz);
       pila2.push(arbol2.raiz);
       while(!pila1.isEmpty() && !pila2.isEmpty())
       {
           NodoBinario<T>nodo1=pila1.pop();
           NodoBinario<T>nodo2=pila2.pop();
           if(!(nodo1.dato.equals(nodo2.dato)))
           {
              return false;
           }
           // verificar estructura izquierda
        if(esNodoVacio(nodo1.hijoIzquierdo) !=
           esNodoVacio(nodo2.hijoDerecho))
        {
            return false;
        }

        // verificar estructura derecha
        if(esNodoVacio(nodo1.hijoDerecho) !=
           esNodoVacio(nodo2.hijoIzquierdo))
        {
            return false;
        }
           if(!esNodoVacio(nodo1.hijoDerecho) )
           {
               pila1.push(nodo1.hijoDerecho);
               pila2.push(nodo2.hijoIzquierdo);
           }
           if(!esNodoVacio(nodo1.hijoIzquierdo) )
           {
               pila1.push(nodo1.hijoIzquierdo);
               pila2.push(nodo2.hijoDerecho);
           }
           
       }
       return pila1.isEmpty()&& pila2.isEmpty();
       
    }
    //Buscar recursivo
 public boolean BUSCAR(NodoBinario<T>nodo,T dato)
 {
     if(dato==null || esNodoVacio(nodo))
     {
         return false;
     }
     if(nodo.dato.equals(dato))
     {
         return true;
     }
     if(dato.compareTo(nodo.dato)<0)
     {
         return BUSCAR(nodo.hijoIzquierdo,dato);
     }
     else
     {
         return BUSCAR(nodo.hijoDerecho,dato);
     }
 }
 public boolean BuscarI(T dato)
 {
     if(esArbolVacio())
     {
         return false;
     }
     NodoBinario<T>nodo=this.raiz;
     while(!esNodoVacio(nodo))
     {
         if(nodo.dato.equals(dato))
         {
             return true;
         }
         if(dato.compareTo(nodo.dato)<0)
         {
             nodo=nodo.hijoIzquierdo;
         }
         else 
         {
             nodo= nodo.hijoDerecho;
         }
       
     }
     return false;
 }
 //____INSERTAR___
 public NodoBinario<T> insertarI(NodoBinario<T>nodo,T dato)
 {
     if(nodo==null){
         return crearNodo(dato);
     }
     if(dato.compareTo(nodo.dato)<0)
     {
         nodo.hijoIzquierdo=insertarI(nodo.hijoIzquierdo,dato);
     }
     else if(dato.compareTo(nodo.dato)>0)
     {
         nodo.hijoDerecho=insertarI(nodo.hijoDerecho,dato);
     }
     return nodo;
 }
 //MAYOR ELEMENTO ITERatvo
 public  T mayor()
 {
     if(esArbolVacio())
         return null;
     NodoBinario<T> nodo=this.raiz;
     while(!esNodoVacio(nodo.hijoDerecho))
     {
         nodo=nodo.hijoDerecho;
     }
     return nodo.dato;
         
 }
 //suma de nodos
 public int SumaDeNodos(NodoBinario<T> nodo)
 {
     if(esNodoVacio(nodo))
     {
         return 0;
     }
     int Izq=SumaDeNodos(nodo.hijoIzquierdo);
     int Der=SumaDeNodos(nodo.hijoDerecho);
     return Izq+Der+(Integer)nodo.dato;
 
 }
 //contar nodos mayores q k
 public int ContarNodosMayores(NodoBinario<T> nodo ,T k)
 {
     if(esNodoVacio(nodo))
     {
         return 0;
     }
     if(nodo.dato.compareTo(k)<=0)
     {
         return  ContarNodosMayores(nodo.hijoDerecho,k);
     }
     return 1 +ContarNodosMayores(nodo.hijoIzquierdo,k) +ContarNodosMayores(nodo.hijoDerecho,k); 
     
     
 }
 
 public boolean SonIguales(ArbolBinarioBusqueda<T> arbol2)
 {
     if(this.esArbolVacio() && arbol2.esArbolVacio())
     {
          return true;
     }
     if(this.esArbolVacio() || arbol2.esArbolVacio())
     {
          return false;
     }
     Stack<NodoBinario<T>>pila1=new Stack<>();
     Stack<NodoBinario<T>>pila2=new Stack<>();
     pila1.push(this.raiz);
     pila2.push(arbol2.raiz);
     while(!pila1.isEmpty() && !pila2.isEmpty())
     {
         NodoBinario<T>nodo1=pila1.pop();
         NodoBinario<T>nodo2=pila2.pop();
         if(!nodo1.equals(nodo2))
         {
             return false;
         }
         
         if(!esNodoVacio(nodo1.hijoDerecho))
         {
             pila1.push(nodo1.hijoDerecho);
               pila2.push(nodo2.hijoDerecho);
         }
         if(!esNodoVacio(nodo1.hijoIzquierdo))
         {
             pila1.push(nodo1.hijoIzquierdo);
               pila2.push(nodo2.hijoIzquierdo);
         }
     }
     return pila1.isEmpty() && pila2.isEmpty();
 }
}
