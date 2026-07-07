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
public abstract class ArbolBinarioBase<T> implements IArbol<T> {


    static  class NodoBinario<T> {
        T dato;
        NodoBinario<T> hijoIzquierdo;
        NodoBinario<T> hijoDerecho;
        
        public NodoBinario(T unDato){
           dato=unDato; 
        } 
    }
    protected NodoBinario<T> raiz;
    protected NodoBinario<T> NODO_VACIO=null;
    
    protected boolean esNodoVacio(NodoBinario<T> elNodo){
        return elNodo==NODO_VACIO;
    }
    @Override
    public boolean esArbolVacio() {
      return  this.esNodoVacio(this.raiz);
    }
        @Override
    public void vaciar() {
      this.raiz=NODO_VACIO;
    }
       @Override //recorrido  por niveles
    public int altura() {
       if(esArbolVacio())
       {
           return 0;
       }
       Queue<NodoBinario<T>> coladeNodos =new LinkedList<>();
       coladeNodos.offer(raiz);
       int altura=0;
       while(!coladeNodos.isEmpty())
       {
          int nivelsize=coladeNodos.size();
          altura++;
           for (int i = 0; i <nivelsize; i++) {
            NodoBinario<T> nodoActual=coladeNodos.poll();
            if(nodoActual!=null){
            if(!esNodoVacio(nodoActual.hijoIzquierdo))
                coladeNodos.offer(nodoActual.hijoIzquierdo);
             if(!esNodoVacio(nodoActual.hijoDerecho))
                coladeNodos.offer(nodoActual.hijoDerecho);
  
              }    
            }
        }
        return altura;
    }
    
            //-----------AUXILIAR CREAR NODO---------------------------
        protected NodoBinario<T> crearNodo(T dato)
        {
              return new  NodoBinario<>(dato);
        }
 
        //-----------------------metodo insertar ----------------------------
        @Override
        public void insertar(T dato) {
         if(dato==null){
             throw  new IllegalArgumentException("No se permiten datos vacios ");
         }
         //si el arbo esta vacio no se pude ingresar datos 
         if(this.esArbolVacio())
         {
              this.raiz=new NodoBinario<>(dato);
              return;
         }
            Queue<NodoBinario<T>> colaDeNodos=new LinkedList<>();
            colaDeNodos.offer(raiz);
            do{
                 NodoBinario<T> nodoEnTurno=colaDeNodos.poll();//retiro de la cola
                 if(!this.esNodoVacio(nodoEnTurno.hijoIzquierdo))
                 {
                     colaDeNodos.offer(nodoEnTurno.hijoIzquierdo);
                 }
                 else{
                     nodoEnTurno.hijoIzquierdo=crearNodo(dato);
                     return;
                     
                 }
                   if(!this.esNodoVacio(nodoEnTurno.hijoDerecho))
                 {
                     colaDeNodos.offer(nodoEnTurno.hijoDerecho);
                 }
                 else{
                     nodoEnTurno.hijoDerecho= crearNodo(dato);
                     return;
                     
                 }
                
            }while(!colaDeNodos.isEmpty());
    }
    // ----------------ES HOJA--------------------------------------------
    protected boolean esHoja(NodoBinario<T> nodoEnTurno)
    {
        return (esNodoVacio(nodoEnTurno.hijoDerecho)&& esNodoVacio(nodoEnTurno.hijoIzquierdo));
    }
    //MAS A LA DERECHA DESPLAZAMIENTO HACIA LA DERECHA
    protected NodoBinario<T> nodoMasALaDerechaDeLaRama(NodoBinario<T> nodoBase)
    {
        while(!esNodoVacio(nodoBase.hijoDerecho))
        {
            nodoBase=nodoBase.hijoDerecho;
        }
        return nodoBase;
    }
//---------------------Eliminar ---------------------------
    @Override
    public void eliminar(T dato) {
        if (dato == null) {
            throw new IllegalArgumentException("Nose permiten datos vacios");
        }
        if(esArbolVacio())return;
        //caso especial
        if(raiz.dato.equals(dato))
        {
             raiz=eliminarNodo(raiz);
             return;
        }
        Queue<NodoBinario<T>> colaDeNodos = new LinkedList<>();
        colaDeNodos.offer(raiz);
        
        do{
           NodoBinario<T> nodoEnTurno = colaDeNodos.poll();
            if (!this.esNodoVacio(nodoEnTurno.hijoIzquierdo)) {

                T datoHI = nodoEnTurno.hijoIzquierdo.dato;
                if (datoHI.equals(dato)) {
                    nodoEnTurno.hijoIzquierdo = eliminarNodo(nodoEnTurno.hijoIzquierdo);
                    return;
                }
                colaDeNodos.offer(nodoEnTurno.hijoIzquierdo);
            }
            if (!this.esNodoVacio(nodoEnTurno.hijoDerecho)) {
                T datoHD = nodoEnTurno.hijoDerecho.dato;
                if (datoHD.equals(dato)) {
                    nodoEnTurno.hijoDerecho = eliminarNodo(nodoEnTurno.hijoDerecho);
                    return;
                }
                colaDeNodos.offer(nodoEnTurno.hijoDerecho);
            }
        }while(!colaDeNodos.isEmpty());


    }

    private NodoBinario<T> eliminarNodo(NodoBinario<T> nodoEnTurno){
        if(esHoja(nodoEnTurno))
        {
            return NODO_VACIO;
        }
        if(!(esNodoVacio(nodoEnTurno.hijoIzquierdo))&&(esNodoVacio(nodoEnTurno.hijoDerecho)))
        {
            return nodoEnTurno.hijoIzquierdo;
        }
        if((esNodoVacio(nodoEnTurno.hijoIzquierdo))&&!(esNodoVacio(nodoEnTurno.hijoDerecho)))
        {
            return nodoEnTurno.hijoDerecho;
        }
        NodoBinario<T> nodoRemplazoDelEliminado=nodoEnTurno.hijoIzquierdo;
        NodoBinario<T> nodoMasALaDerecha=nodoMasALaDerechaDeLaRama(nodoEnTurno.hijoIzquierdo);
        nodoMasALaDerecha.hijoDerecho =nodoEnTurno.hijoDerecho;
        // NO es nesesario hacer  esto  nodoEnTurno.hijoIzquierdo=NODO_VACIO;
        return nodoRemplazoDelEliminado;

    }


    @Override
     //------------RECORRIDO POR  NIVELES-----------------
    public List<T> recorridoPorNiveles() {
        //crea lista vacia donde se guardan los datos por reccorrido
        List<T> recorrido = new ArrayList<>();
        if(!esArbolVacio()){ //si no esta vacio
            //se crea una cola para los nodos q faltan revisar 
            Queue<NodoBinario<T>> colaDeNodos = new LinkedList<>();
            colaDeNodos.offer(raiz); //se raiz de inicio
            
            do{
                NodoBinario<T> nodoEnTurno = colaDeNodos.poll();//saca el dato de la cola de datos para q pasa a ser el nodo en turno 
                recorrido.add(nodoEnTurno.dato);
                if(!esNodoVacio(nodoEnTurno.hijoIzquierdo)){
                   colaDeNodos.offer(nodoEnTurno.hijoIzquierdo);
                }
                if(!esNodoVacio(nodoEnTurno.hijoDerecho)){
                   colaDeNodos.offer(nodoEnTurno.hijoDerecho);
                }   
            }while(!colaDeNodos.isEmpty());
        }
        return recorrido;
    }
    //------RECORRIDO POR NIVELES RECURSIVO --------------
    private List<T> recorridoPorNivelesR()
    {
         List<T> recorrido=new ArrayList<>();
          if(!this. esArbolVacio())// si es vacio 
          {  // se crea  una cola 
              Queue<NodoBinario<T>> colaDeNodos= new LinkedList<>();
              colaDeNodos.offer( this.raiz);
           while(!colaDeNodos.isEmpty())
           {
               NodoBinario<T> nodoEnTurno=colaDeNodos.poll();
                
           }
           
             }
        return recorrido;
    }
    
    
    //------------RECORRIDO  EN PREORDEN--------------------
     @Override
    public List<T> recorridoEnPreOrden() {
        List<T> recorrido =new ArrayList<>();
        if(!this.esArbolVacio())  //si el arbol no esta vacio se crea pila (Stack)
        {
            Stack<NodoBinario<T>> pilaDeNodos=new Stack<>();
            pilaDeNodos.push(raiz);//se mete la raiz a la pila 
            do{
                NodoBinario<T> nodoEnTurno=pilaDeNodos.pop();//sacamos el ultimo nodo de la pila 
                recorrido .add(nodoEnTurno.dato);//visita
                //primero se mete el hijo derecho en el stack
                if(!this.esNodoVacio(nodoEnTurno.hijoDerecho)){
                    pilaDeNodos .push(nodoEnTurno.hijoDerecho);
                }
                //luego el hijoisquierdo por q la pila es LIFO 
                if(!this.esNodoVacio(nodoEnTurno.hijoIzquierdo)){
                    pilaDeNodos.push(nodoEnTurno.hijoIzquierdo);
                }
                     
            }while(!pilaDeNodos.isEmpty()); //mientras la pila no este vacia 
        }
        return recorrido ;
        
    }
    //------------RECORRIDO PREORDEN- recursivo ------------------

    public List<T> preOrden()
    {
        List<T> recorrido=new ArrayList<>();
        preOrden(this.raiz,recorrido);
        return recorrido;
    }
    private void preOrden(NodoBinario<T> nodo,List<T> recorrido)
    {
        if(this.esNodoVacio(nodo))
        {
            return ;
        }
        recorrido.add(nodo.dato);
        preOrden(nodo.hijoIzquierdo,recorrido);
        preOrden(nodo.hijoDerecho,recorrido);    
    }
    
    //------------RECORRIDO POST ORDEN- iterativo ------------------
    @Override
  public List<T> recorridoEnPostOrden() {
      //crear lista 
      List<T> recorrido= new ArrayList<>();
      if(!this.esArbolVacio()){
           //creamos la pila
            Stack<NodoBinario<T>>  pilaDeNodos=new Stack<>();//pila vacia 
            NodoBinario<T> nodoEnTurno=this.raiz; //rais es el nodo inicial 
            insertaPilaPos(nodoEnTurno,pilaDeNodos);
            do{
                nodoEnTurno=pilaDeNodos.pop();//sacamos de la pila 
                recorrido.add(nodoEnTurno.dato);
                if(!pilaDeNodos.isEmpty())
                {
                    NodoBinario<T> nodoDelTope=pilaDeNodos.peek(); //se mira el nodo q qedo en el tope de la pila
                    if(!this.esNodoVacio(nodoDelTope.hijoDerecho))
                    {
                         if(nodoEnTurno!=nodoDelTope.hijoDerecho){
                             insertaPilaPos(nodoDelTope.hijoDerecho,pilaDeNodos );
                         }
                    }
                }

            }while(!pilaDeNodos.isEmpty());//hasta q la pila este vacia 
       
       }
        return recorrido; 
            
    }
  //------metodo adicional para hacer el post orden -----------------
  private  void insertaPilaPos(NodoBinario<T> nodoEnTurno,Stack<NodoBinario<T>> pilaDeNodos){
         
      while(!this.esNodoVacio(nodoEnTurno))
      {
          pilaDeNodos.push(nodoEnTurno);
          if(!this.esNodoVacio(nodoEnTurno.hijoIzquierdo))
          {
              nodoEnTurno=nodoEnTurno.hijoIzquierdo;
          }
          else
          {
              nodoEnTurno=nodoEnTurno.hijoDerecho;
          }
      }
  }
  //-------RECORRIDO EN INORDEN ----------------------------------------
    @Override
    public List<T> recorridoEnInOrden() {
        List<T> recorrido =new ArrayList<>();
        if(!this.esArbolVacio())
        {
             Stack <NodoBinario<T>> pilaDeNodos=new Stack<>();
             NodoBinario<T> nodoEnTurno = this.raiz;
              insertarPilaInOrden(nodoEnTurno, pilaDeNodos);
              while(!pilaDeNodos.isEmpty())
              {
                   nodoEnTurno=pilaDeNodos.pop();
                   recorrido.add(nodoEnTurno.dato);     
                   if(!this.esNodoVacio(nodoEnTurno.hijoDerecho))
                   {
                       insertarPilaInOrden(nodoEnTurno.hijoDerecho,pilaDeNodos);
                       
                   }
              }
               
        }
        return recorrido;
    }
  //----Procedimiento auxiliar nodo de recorrido Inorden------
  private void insertarPilaInOrden(NodoBinario<T> nodoEnTurno,Stack<NodoBinario<T>>pilaDeNodos){
      
     while(!this.esNodoVacio(nodoEnTurno))
     {
            pilaDeNodos.push(nodoEnTurno);
            if(!this.esNodoVacio(nodoEnTurno.hijoIzquierdo))
            {
                 nodoEnTurno=nodoEnTurno.hijoIzquierdo;
            }else
            {
                nodoEnTurno=this.NODO_VACIO;
            }
     }
  }
//---------------Recorrido InOrden Recursivo----------
public List<T> InOrden()
{
    List<T>recorrido=new ArrayList<>();
    InOrden(this.raiz,recorrido);
    return recorrido;
}
private void InOrden(NodoBinario<T> nodo, List<T> recorrido)
{
   if(this.esNodoVacio(nodo))
   {
       return ;
   }
   InOrden(nodo.hijoIzquierdo,recorrido);
   recorrido.add(nodo.dato);
   InOrden(nodo.hijoIzquierdo,recorrido);
}
  // ---------------- Busqueda  en  preorden 
    @Override
    public T buscar(T dato) {
        if(dato==null)
        {
            throw new IllegalArgumentException();
        }
        
        return buscarRecPreOrden(this.raiz,dato);
    }
    //-------------------- buscarRecPreOrden
  private T buscarRecPreOrden(NodoBinario<T> nodoActual, T datoABuscar) {
    if (esNodoVacio(nodoActual)) {
        return null;
    }

    if (nodoActual.dato.equals(datoABuscar)) {
        return nodoActual.dato;
    }

    T izq = buscarRecPreOrden(nodoActual.hijoIzquierdo, datoABuscar);
    if (izq != null) return izq;

    return buscarRecPreOrden(nodoActual.hijoDerecho, datoABuscar);
}

    @Override
    public boolean contiene(T dato) {
        return  buscar(dato) != null;
         }
   ///----------------usar cualquie recorrido 
    
    //--------iterativa con pilacantiad  de nodos
    
    /* public  int size() {
         if(esArbolVacio())
         {
              return 0;
         }
         int contador=0;
         Stack<NodoBinario<T>> pilaDeNodos=new Stack<>();
         pilaDeNodos.push(this.raiz);
         while(!pilaDeNodos.isEmpty())
         {
             NodoBinario<T> nodo=pilaDeNodos.pop();//sacamos el nood del  tope 
             contador++;//contamos el nodo actual 
             //agregar hijos a la pila existente 
             if(!esNodoVacio(nodo.hijoIzquierdo))
             {
                 pilaDeNodos.push(nodo.hijoIzquierdo);
             }
             if(!esNodoVacio(nodo.hijoDerecho))
             {
                 pilaDeNodos.push(nodo.hijoDerecho);
             }
         }
         return contador;

     }*/
    //Izquierdo->Derecho->NodoActual posoorden
    
    ///
    /// @param nodoActual
    /// @return
    public int size(NodoBinario<T> nodoActual) {
       if(esNodoVacio(nodoActual))
       {
               return 0;
        }
        else{
                
            int  sizeXIzq=size(nodoActual.hijoIzquierdo);   
            int sizeXDer=size(nodoActual.hijoDerecho);
            return 1+ sizeXDer +sizeXIzq;
        }
     
   }

  //_____RECONSTRUCCION ARBOL CON POSTORDEN 
    
    
    
    
    @Override
    public int nivel(T dato) {
       if(esArbolVacio())
             return -1;
       Queue<NodoBinario<T>> colaDeNodos=new LinkedList<>();
       colaDeNodos.offer(raiz);
       int nivel=1;
       while(!colaDeNodos.isEmpty())
       {  
           int tamaño=colaDeNodos.size();
           for (int i = 0; i < tamaño; i++) {
             NodoBinario<T> nodo=colaDeNodos.poll();
             if(nodo.dato.equals(dato))
               return nivel;
              if (!esNodoVacio(nodo.hijoIzquierdo)) {
            colaDeNodos.offer(nodo.hijoIzquierdo);
        }

        if (!esNodoVacio(nodo.hijoDerecho)) {
            colaDeNodos.offer(nodo.hijoDerecho);
        }
                   
           }      
       }
       return nivel++;
           
    }

 
@Override
public String toString() {
    if(raiz==null)return "(arbol vacio)";
    StringBuilder acum=new StringBuilder();
    construirArbol(raiz,acum,"",true);
    return acum.toString();
  
}

private void construirArbol(NodoBinario<T> nodo,StringBuilder acum,String prefijo, boolean esUltimo) {
    if(nodo==null)return;
    //iimprime el nodo ctul
    acum.append(prefijo)
        .append(esUltimo? "o-- " : "o-- ")
        .append(nodo.dato)
        .append("\n");
    //nuevo prefijo
    String nuevoPrefijo=prefijo + (esUltimo ? "    " : "│   ");
    // -- verif si tiene hijos  
    boolean tieneIzq=nodo.hijoIzquierdo!=null;
    boolean tieneDer=nodo.hijoDerecho!=null;
    if(tieneIzq)
       construirArbol(nodo.hijoIzquierdo,acum, nuevoPrefijo, !tieneDer);
    if(tieneDer)
        construirArbol(nodo.hijoDerecho,acum, nuevoPrefijo, true);
    
}
//-------------tiene solo hi
}


