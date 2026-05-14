/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectoestructurasdedatos;

/**
 *
 * @author daya
 */
public class ArregloEstudiantes {
    
    private Estudiante[] estudiantes;
    private int cantidad;
    
    public ArregloEstudiantes(){
        estudiantes = new Estudiante[5];
        cantidad =0;
    }
    
    public void agregar(Estudiante estudiante) {
        if (cantidad == estudiantes.length) {
            aumentarTamanio();
        }

        estudiantes[cantidad] = estudiante;
        cantidad++;
    }
    private void aumentarTamanio(){
        Estudiante[] nuevo = new Estudiante[estudiantes.length*2];
        
        for(int i=0; i<estudiantes.length; i++){
            nuevo[i] = estudiantes[i];
        }
        estudiantes = nuevo;
    }
    
     public void ordenarPorPromedio() {
        for (int i = 0; i < cantidad - 1; i++) {
            for (int j = 0; j < cantidad - 1 - i; j++) {
                if (estudiantes[j].obtenerPromedio() < estudiantes[j + 1].obtenerPromedio()) {
                    Estudiante temp = estudiantes[j];
                    estudiantes[j] = estudiantes[j + 1];
                    estudiantes[j + 1] = temp;
                }
            }
        }
    }
     
     public void mostrar(){
         if(cantidad==0){
             System.out.println("No hay estudiantes para mostrar");
             return;
         }
         for(int i=0; i<cantidad; i++){
             System.out.println(estudiantes[i]);
         }
     }
}
