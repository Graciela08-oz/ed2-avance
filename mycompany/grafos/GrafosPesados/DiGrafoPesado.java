/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.grafos.GrafosPesados;


import java.util.Collections;
import java.util.List;

/**
 *
 * @author ERIKA GRACIELA
 * @param <T>
 */
public class DiGrafoPesado <T extends Comparable<T>> extends GrafoPesado<T> {
    
    public DiGrafoPesado(){
        super(); // aqui llamamos al contructor de la clase padre
    }
    
    public DiGrafoPesado(Iterable<T> vertices){
        super(vertices);
    }
   
    @Override
    public void insertarArista(T verticeOrigen, T verticeDestino, double peso) {
        if(super.existeAdyacencia(verticeOrigen, verticeDestino)){
            throw new IllegalArgumentException("el arista no existe");
        }
        int posAristaOrigen = super.getPosicionDeVertice(verticeOrigen);
        int posAristaDestino = super.getPosicionDeVertice(verticeDestino);
        List<AdyacenteConPeso> AdyacenciasOrigen = super.listaDeAdyacencia.get(posAristaOrigen);
        AdyacenciasOrigen.add(new AdyacenteConPeso(posAristaDestino,peso));
        Collections.sort(AdyacenciasOrigen);
    }

    /**
     *
     * @param verticeOrigen
     * @param verticeDestino
     * @throws ExcepcionAristaNoExiste
     */
    
    @Override
    public void eliminarArista(T verticeOrigen, T verticeDestino){
       if(!super.existeAdyacencia(verticeOrigen, verticeDestino)){
           throw new IllegalArgumentException("no existe adyacencia");
       } 
       int posVerticeOrigen = super.getPosicionDeVertice(verticeOrigen);
       int posVerticeDestino = super.getPosicionDeVertice(verticeDestino);
       
       List<AdyacenteConPeso> adyacenciasOrigen = super.listaDeAdyacencia.get(posVerticeOrigen);     
       adyacenciasOrigen.remove(new AdyacenteConPeso(posVerticeDestino));
    }
    
    public int cantidadDeAristas(){
        int totalAristas = 0;
        for(List<AdyacenteConPeso> adyacencias : super.listaDeAdyacencia){
            totalAristas+=adyacencias.size();
        }
        return totalAristas;
    }
    
    @Override
    public int gradoDelVertice(T vertice){
        return gradoDeEntrada(vertice) + gradoDeSalida(vertice);
    }
    
    public int gradoDeSalida(T vertice){
        return super.gradoDelVertice(vertice);
    }
    
    public int gradoDeEntrada(T vertice){
        int posVertice = super.getPosicionDeVertice(vertice); //con esto buscamos
        int contadorGradosEntrada = 0;
        for(List<AdyacenteConPeso> adyacencias : super.listaDeAdyacencia){
            if(adyacencias.contains(new AdyacenteConPeso(posVertice))){
                contadorGradosEntrada++;
            }
        }      
        return contadorGradosEntrada;
    }
    /*
    public boolean esFuertementeConexo(){
        DiGrafoPesado<T> digrafoAuxi = new DiGrafoPesado<>();
        
        digrafoAuxi.listaDeAdyacencia = this.listaDeAdyacencia;
        digrafoAuxi.listaDeVertices = this.listaDeVertices;
        
        WarshallGrafosConPeso<T> algortimoWarshall = new WarshallGrafosConPeso<>(digrafoAuxi);
        int[][] matrizDeCaminos = algortimoWarshall.getMatrizCaminos();
        for (int[] matrizDeCamino : matrizDeCaminos) {
            for (int j = 0; j < matrizDeCamino.length; j++) {
                if (matrizDeCamino[j] != 1) {
                    return false;
                }
            }
        }
        
        return true;
    }
    */
   /* 
    public boolean esFuertementeConexo2(){
       
        DiGrafoPesado<T> DiGrafoAux = new DiGrafoPesado<>();
        
        DiGrafoAux.listaDeAdyacencia = new LinkedList<>(this.listaDeAdyacencia);
        DiGrafoAux.listaDeVertices = new LinkedList<>(this.listaDeVertices);
        
        
        for(T vertice : this.listaDeVertices){
            DFS_Pesado<T> recorrido = new DFS_Pesado<>(DiGrafoAux,vertice);
            if(!recorrido.seVisitoTodosLosVertices()){
                return false;
            }
        }
        
        return true;
    }

//      Algoritmo para determinar si un grafo dirigido es débilmente conexo, sabiendo que no es fuertemente conexo
//     Crear un grafo no dirigido auxiliar usando los vértices y adyacencias que tiene el grafo dirigido y luego determinar 
//      si el grafo no dirigido auxiliar es conexo, si lo es entonces el grafo dirigido es débilmente conexo.
    public boolean esDebilmenteconexo(){
        //asumimos que no es fuertemente conexo
        DiGrafoPesado<T> digrafoClon = new DiGrafoPesado<>();
        digrafoClon.listaDeAdyacencia = new ArrayList<>(listaDeAdyacencia);
        digrafoClon.listaDeVertices = new ArrayList<>(this.listaDeVertices);
        if(this.esFuertementeConexo()){
            return false;
        }
        Grafo<T> grafoNoDirigido = crearDigrafoAGrafoNoDirigido(digrafoClon);
        return grafoNoDirigido.esConexo();
    } 

    private Grafo<T> crearDigrafoAGrafoNoDirigido(DiGrafoPesado<T> digrafoClon) throws ExcepcionAristaYaExiste {
        Grafo<T> grafoADebolver = new Grafo<>(digrafoClon.getVerticeS());
        
        for(T verticeOrigen:digrafoClon.listaDeVertices){
            for(T verticeDestino : digrafoClon.getAdyacentesDeVertice(verticeOrigen)){
                if(!grafoADebolver.existeAdyacencia(verticeOrigen, verticeDestino)){
                    grafoADebolver.insertarArista(verticeOrigen, verticeDestino);
                }
            }
        } 
        return grafoADebolver;
    }  
    
    
    
    public boolean esDebilmenteconexoConRecorrido() throws ExcepcionAristaYaExiste{ //falta arreglar
        //asumimos que no es fuertemente conexo
        DigrafoPesado<T> digrafoClon = new DigrafoPesado<>();
        digrafoClon.listaDeAdyacencias = new ArrayList<>(listaDeAdyacencias);
        digrafoClon.listaDeVertices = new ArrayList<>(this.listaDeVertices);
        if(this.esFuertementeConexo()){
            return false;
        }
        BFS_Pesado<T> recorrido = new BFS_Pesado<>(digrafoClon, digrafoClon.listaDeVertices.getFirst());
        
        if(recorrido.seVisitoTodosLosVertices()){
            return true;
        }
        
        do {
            // aqui buscamos el primer vertice no marcado
            T verticeNoMarcado = null;
            for(T vertice : digrafoClon.getVertices()){
                if(!recorrido.seVisitoElVertice(vertice)){
                    verticeNoMarcado = vertice;
                    break;
                }
            }
            // aqui buscamos si ese vertice tiene adyacente que se hayan marcado
            int cantidadDeAdyacentesMarcadosDelVerticeNoMarcado = 0;
            T verticeMarcado = null;
            for (T adyacenteDelVerticeNoMarcado : digrafoClon.getAdyacentesDeVertice(verticeNoMarcado) ) {
                if(recorrido.seVisitoElVertice(adyacenteDelVerticeNoMarcado)){
                    cantidadDeAdyacentesMarcadosDelVerticeNoMarcado++;
                    verticeMarcado = adyacenteDelVerticeNoMarcado;
                }
            }
            
            if(cantidadDeAdyacentesMarcadosDelVerticeNoMarcado > 0){
                recorrido.ejecutarRecorrido(verticeMarcado);
            }else{
                return false;
            }
            
        } while (!recorrido.seVisitoTodosLosVertices());
        
        return true;
    } 
    
    
    
    @Override
    public boolean existeCiclo(){
        DiGrafoPesado<T> grafoAux = new DiGrafoPesado<>(this.getVertice());
        grafoAux.listaDeAdyacencia = this.listaDeAdyacencias;
        WarshallGrafosConPeso<T> matrizDeCaminos = new WarshallGrafosConPeso<>(grafoAux);
        
        int[][] matriCaminos = matrizDeCaminos.getMatrizCaminos();
        for (int i = 0; i < matriCaminos.length; i++) {
             if(matriCaminos[i][i] == 1){
                 return true;
             }
        }
        
        return false;
    }
    
   */
        
    
    
    

}
    