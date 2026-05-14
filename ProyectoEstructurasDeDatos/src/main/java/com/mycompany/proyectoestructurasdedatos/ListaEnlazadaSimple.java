/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectoestructurasdedatos;

/**
 *
 * @author daya
 */
public class ListaEnlazadaSimple {
    
    private NodoLista inicio;
    public ListaEnlazadaSimple(){
        inicio= null;
    }
    
    public boolean agregar(Estudiante estudiante){
        if (estaInscrito(estudiante.getMatricula())) {
            System.out.println("El estudiante ya esta inscrito en este curso.");
            return false;
        }
        NodoLista nuevo = new NodoLista(estudiante);
        
        if(inicio==null){
            inicio=nuevo;
        }else{
            NodoLista actual = inicio;
            
            while(actual.siguiente!= null ){
                actual= actual.siguiente;
            }
            
            actual.siguiente = nuevo;
        }
        System.out.println("Estudiante inscrito de manera exitosa");
        return true;
    }
    
    private boolean estaInscrito(int matricula){
        NodoLista actual = inicio;
        
        while (actual != null) {
            if (actual.estudiante.getMatricula() == matricula) {
                return true;
            }

            actual = actual.siguiente;
        }

        return false;
    }
    
    public void mostrar() {
        if (inicio == null) {
            System.out.println("No hay estudiantes inscritos en este curso.");
            return;
        }

        NodoLista actual = inicio;

        while (actual != null) {
            System.out.println(actual.estudiante);
            actual = actual.siguiente;
        }
    }
}
