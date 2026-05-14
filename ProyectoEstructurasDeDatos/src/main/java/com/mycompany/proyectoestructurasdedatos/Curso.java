/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectoestructurasdedatos;

/**
 *
 * @author daya
 */
public class Curso {
    
    private String clave;
    private String nombre;
    private ListaEnlazadaSimple inscritos;
    
    public Curso(String clave, String nombre){
        this.clave=clave;
        this.nombre=nombre;
        this.inscritos = new ListaEnlazadaSimple();
    }

    public String getClave() {
        return clave;
    }
    
    public boolean inscribirEstudiante(Estudiante estudiante){
        return inscritos.agregar(estudiante);
        
    }
    
    public void mostrarInscritos(){
        inscritos.mostrar();
    }
    
    @Override
    public String toString(){
        return "Clave: "+clave+"- -Nombre"+nombre;
    
    }
}
