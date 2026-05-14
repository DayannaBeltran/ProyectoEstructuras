/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectoestructurasdedatos;

/**
 *
 * @author daya
 */
public class ArregloCalificaciones {
    
    private double[] calificaciones;
    private int cantidad;
    
    public ArregloCalificaciones(){
        calificaciones = new double[5];
        cantidad=0;
    }
    
    public void agregar (double calificacion){
        if(cantidad==calificaciones.length){
            aumentarTamanio();
        }
        calificaciones[cantidad]=calificacion;
        cantidad++;
    }
    
    public void aumentarTamanio(){
        double[] nuevo = new double[calificaciones.length*2];
        
        for(int i=0; i<calificaciones.length; i++){
            nuevo[i] = calificaciones[i];
        }
        calificaciones = nuevo;
    }
    
    public void mostrar(){
        if(cantidad==0){
            System.out.println("El estudiante no tiene calificaciones registradas");
            return;
        }
        System.out.println("Calificaciones: ");
        for(int i=0; i<cantidad; i++){
            System.out.println(" - - "+ calificaciones[i]);
        }
    }
    
    public double obtenerPromedio(){
        if(cantidad==0){
            return 0;
        }
        double suma = 0;
        
        for(int i=0; i<cantidad; i++){
            suma+= calificaciones[i];
        }
        return suma/cantidad;
    }
    
    
}
