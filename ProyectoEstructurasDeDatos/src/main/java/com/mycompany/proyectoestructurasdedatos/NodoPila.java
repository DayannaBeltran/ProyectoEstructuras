/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectoestructurasdedatos;

/**
 *
 * @author daya
 */
public class NodoPila {
    
    public String accion;
    public NodoPila siguiente;
    
    public NodoPila(String accion){
        this.accion = accion;
        this.siguiente= null;
    }
}
