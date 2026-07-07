/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.arboles;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ERIKA GRACIELA
 * @param <T>
 */
public abstract class Monticulo <T extends  Comparable<T>>{
    private List<T> elementos ;
    public Monticulo()
    {
         elementos=new ArrayList<>();
    }
    public Monticulo(List<T> listaDeElementos)
    {
        elementos= new ArrayList<>(listaDeElementos);
       construirMonticulo();
    }
    //------------calculos-----
    private int getPosicionDelPadre(int pos)
    {
        return (pos-1)/2;
    }
    private int  getPosicionDelHijoIzq(int pos)
    {
        return 2*pos+1;
    }
     private int  getPosicionDelHijoDer(int pos)
    {
        return 2*pos+2;
    }
     /*protected abstract boolean seNesecitaIntercambiar(T datoPadre,T datoHijo)
     {
         return datoHijo.compareTo(datoPadre)<0; //min
        // return datoHijo.compareTo(datoPadre)>0;
     }*/
     protected abstract boolean seNesecitaIntercambiar(T datoPadre,T datoHijo); 
     
    //------------- insertar ------------
    public void inserta(T dato)
    {
        if(dato== null)
        {
            throw new IllegalArgumentException("dato no valido");
          
        }
         elementos.add(dato);
         flotar(elementos.size()-1);
    }
   
    //-------eliminar tope--------
    public T eliminarTope()
    {
        if(esMonticuloVacio())
        {
            throw new IllegalArgumentException("el monticulo esta vacio");
        }
        T tope =elementos.get(0);
        T ultimo = elementos.remove(size()-1);
        if(!esMonticuloVacio())
        {
            elementos.set(0,ultimo);
            hundir(0);
        }
        return tope;
    }
    //--------- obtener tope -------
    public T obtenerTope()
    {
        if(esMonticuloVacio())
        {
            throw new IllegalArgumentException("el monticulo esta vacio");
        }
        return elementos.get(0);
    }
    //-------intercambiar--------
    private void intercambiar(int i,int j)
    {
        T aux= elementos.get(i);
        elementos.set(i,elementos.get(j));//i<-j
        elementos.set(j, aux);//j<- aux
    }
    
    //--------- flotar aux para insertar ------------
    private void flotar(int indice)
    {
        while(indice>0)
        {
            int posPadre=getPosicionDelPadre(indice);
            T datoPadre= elementos.get(posPadre);
            T datoHijo=elementos.get(indice);
            if(seNesecitaIntercambiar(datoPadre, datoHijo))//<0 si es minn
            {
                intercambiar(indice,posPadre);
                indice=posPadre;
            }
            else
            {
                indice=-1;
            }      
        }
    }
    
    //-------- hundir------------
    private void hundir(int indice)// pos donde se encustra el padre
    {
        int tamano=size();
        int posPadre=indice;
      while(indice<tamano)
      {
         int posHijoIzq=getPosicionDelHijoIzq(indice);
         int posHijoDer=getPosicionDelHijoDer(indice);
         
         int nuevoPadre=indice;
         if(posHijoIzq<tamano && seNesecitaIntercambiar(elementos.get(indice),elementos.get(posHijoIzq)))
         {
             nuevoPadre=posHijoIzq;
         }
         if(posHijoDer<tamano && seNesecitaIntercambiar(elementos.get(indice), elementos.get(posHijoDer)))
         {
             nuevoPadre=posHijoDer;
         }
         if(nuevoPadre==indice)
         {
             return ;
         }
         intercambiar(indice,nuevoPadre);
         indice=nuevoPadre;
      }
    }
    //------ construirMonticculo--------
    private void construirMonticulo()
    {
        int ultimoPadre = (size()/2)-1;
        for (int i = ultimoPadre; i >=0; i--) {
            hundir(i);
        }
    }
    //---------es monticlo vacio ?--------------
     public boolean esMonticuloVacio()
    {
        return elementos.isEmpty();
    }
    public int size()
    {
        return elementos.size();
    }
    //------------to string------
    @Override
    public String toString()
    {
        return elementos.toString();
    }
   
    
    
}
