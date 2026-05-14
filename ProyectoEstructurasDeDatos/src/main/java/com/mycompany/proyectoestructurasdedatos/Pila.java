/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectoestructurasdedatos;

/**
 *
 * @author daya
 */
public class Pila {
    private NodoPila cima;
    
    public Pila(){
        cima= null;
    }
    
    public void push(String accion){
        NodoPila nuevo = new NodoPila(accion);
        nuevo.siguiente=cima;
        cima= nuevo;
    }
    
    public String pop(){
        if(cima==null){
            return null;
        }
        
        String accion = cima.accion;
        cima=cima.siguiente;
        return accion;
    }
    
    public void mostrar(){
        if(cima==null){
            System.out.println("No existe acciones en el historial");
            return ;
        }
        
        NodoPila actual=cima;
        
        System.out.println("Historial de acciones");
        while(actual!=null){
            System.out.println("- " + actual.accion);
            actual = actual.siguiente;
    }
    }
}
