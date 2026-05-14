/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectoestructurasdedatos;

/**
 *
 * @author daya
 */
public class ArregloCursos {
    
     private Curso[] cursos;
    private int cantidad;

    public ArregloCursos() {
        cursos = new Curso[5];
        cantidad = 0;
    }

    public void agregar(Curso curso) {
        if (cantidad == cursos.length) {
            aumentarTamanio();
        }

        cursos[cantidad] = curso;
        cantidad++;
    }

    private void aumentarTamanio() {
        Curso[] nuevo = new Curso[cursos.length * 2];

        for (int i = 0; i < cursos.length; i++) {
            nuevo[i] = cursos[i];
        }

        cursos = nuevo;
    }

    public Curso buscar(String clave) {
        for (int i = 0; i < cantidad; i++) {
            if (cursos[i].getClave().equalsIgnoreCase(clave)) {
                return cursos[i];
            }
        }

        return null;
    }
    
    public boolean eliminar(String clave){
        for (int i = 0; i < cantidad; i++) {
            if (cursos[i].getClave().equalsIgnoreCase(clave)) {

                for (int j = i; j < cantidad - 1; j++) {
                    cursos[j] = cursos[j + 1];
                }

                cursos[cantidad - 1] = null;
                cantidad--;
                return true;
            }
        }

        return false;
    }
    
     public void listar() {
        if (cantidad == 0) {
            System.out.println("No hay cursos registrados.");
            return;
        }

        for (int i = 0; i < cantidad; i++) {
            System.out.println(cursos[i]);
        }
    }
}

    
        
