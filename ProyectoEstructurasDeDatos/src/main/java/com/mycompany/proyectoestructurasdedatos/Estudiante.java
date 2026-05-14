/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectoestructurasdedatos;

/**
 *
 * @author daya
 */
public class Estudiante {
    
    private int matricula;
    private String nombreCompleto;
    private String telefono;
    private String email;
    private String domicilio;
    private ArregloCalificaciones calificaciones;

    public Estudiante(int matricula, String nombreCompleto, String telefono, String email, String domicilio, ArregloCalificaciones calificaciones) {
        this.matricula = matricula;
        this.nombreCompleto = nombreCompleto;
        this.telefono = telefono;
        this.email = email;
        this.domicilio = domicilio;
        this.calificaciones = new ArregloCalificaciones();
    }

    public int getMatricula() {
        return matricula;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }
    
    public void agregarCalificacion(double calificacion){
        calificaciones.agregar(calificacion);
    }
    
    public void mostrarCalificaciones() {
        calificaciones.mostrar();
        System.out.println("Promedio: " + obtenerPromedio());
    }
    
    public double obtenerPromedio(){
        return calificaciones.obtenerPromedio();
    }
    
    @Override
    public String toString(){
        return "Matricula: "+matricula
                +"-Nombre: "+nombreCompleto
                +"-Email: "+email
                +"-Domicilio: "+domicilio
                +"-Promedio: "+obtenerPromedio();
    }
    
}
