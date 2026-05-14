/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectoestructurasdedatos;

/**
 *
 * @author daya
 */
public class NodoBST {
    
    public Estudiante estudiante;
    public NodoBST izquierdo;
    public NodoBST derecho;
    
    public NodoBST(Estudiante estudiante){
     this.estudiante = estudiante;
     this.izquierdo=null;
     this.derecho= null;
    }
}
