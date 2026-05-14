/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectoestructurasdedatos;

/**
 *
 * @author daya
 */
public class ArbolEstudiantesBST {
    private NodoBST raiz;
    private boolean insertado;

    public ArbolEstudiantesBST() {
        raiz = null;
    }

    public boolean insertar(Estudiante estudiante) {
        insertado = false;
        raiz = insertarRecursivo(raiz, estudiante);
        return insertado;
    }

    private NodoBST insertarRecursivo(NodoBST actual, Estudiante estudiante) {
        if (actual == null) {
            insertado = true;
            return new NodoBST(estudiante);
        }

        if (estudiante.getMatricula() < actual.estudiante.getMatricula()) {
            actual.izquierdo = insertarRecursivo(actual.izquierdo, estudiante);
        } else if (estudiante.getMatricula() > actual.estudiante.getMatricula()) {
            actual.derecho = insertarRecursivo(actual.derecho, estudiante);
        } else {
            System.out.println("Ya existe un estudiante con esa matricula.");
        }

        return actual;
    }
    
    public Estudiante buscar(int matricula){
        return buscarRecursivo(raiz,matricula);
    }
    
    private Estudiante buscarRecursivo(NodoBST actual, int matricula){
        if(actual==null){
            return null;
        }
        
        if(matricula==actual.estudiante.getMatricula()){
            return actual.estudiante;
        }
        
        if(matricula<actual.estudiante.getMatricula()){
            return buscarRecursivo(actual.izquierdo, matricula);
        }else{
            return buscarRecursivo(actual.derecho,matricula);
        }
    }
    
    public void listarInOrder(){
        if(raiz==null){
            System.out.println("No existen estudiantes registrados");
        }else{
            listarInOrderRecursivo(raiz);
       }
    }
    
    public void listarInOrderRecursivo(NodoBST actual){
        if(actual!= null){
            listarInOrderRecursivo(actual.izquierdo);
            System.out.println(actual.estudiante);
            listarInOrderRecursivo(actual.derecho);
        }
    }
    
    public void llenarArreglo(ArregloEstudiantes arreglo){
        llenarArregloRecursivo(raiz,arreglo);
    }
    
    private void llenarArregloRecursivo(NodoBST actual, ArregloEstudiantes arreglo) {
        if (actual != null) {
            llenarArregloRecursivo(actual.izquierdo, arreglo);
            arreglo.agregar(actual.estudiante);
            llenarArregloRecursivo(actual.derecho, arreglo);
        }
    }
}
