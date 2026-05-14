/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectoestructurasdedatos;

/**
 *
 * @author daya
 */
public class NodoLista {
    
    public Estudiante estudiante;
    public NodoLista siguiente;
    
    public NodoLista(Estudiante estudiante){
        this.estudiante = estudiante;
        this.siguiente=null;
    }
}
