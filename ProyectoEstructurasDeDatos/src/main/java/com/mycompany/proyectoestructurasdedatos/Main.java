/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.proyectoestructurasdedatos;

import java.util.Scanner;

/**
 *
 * @author daya
 */
public class Main {
    
    static Scanner sc = new Scanner(System.in);
    static ArbolEstudiantesBST arbolEstudiantes = new ArbolEstudiantesBST();
    static ArregloCursos arregloCursos = new ArregloCursos();
    static Pila historial = new Pila();
    
    /**
     * @param args the command line arguments
     */
     public static void main(String[] args) {

        int opcion;

        do {
            mostrarMenuPrincipal();
            opcion = leerEntero("Elige una opcion: ");

            switch (opcion) {
                case 1:
                    menuEstudiantes();
                    break;
                case 2:
                    menuCursos();
                    break;
                case 3:
                    menuInscripciones();
                    break;
                case 4:
                    menuCalificaciones();
                    break;
                case 5:
                    menuHistorial();
                    break;
                case 6:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 6);
    }

    public static void mostrarMenuPrincipal() {
        System.out.println("\n===== SISTEMA DE ESTUDIANTES Y CURSOS =====");
        System.out.println("1. Estudiantes");
        System.out.println("2. Cursos");
        System.out.println("3. Inscripciones");
        System.out.println("4. Calificaciones");
        System.out.println("5. Historial de acciones");
        System.out.println("6. Salir");
    }

    public static void menuEstudiantes() {
        int opcion;

        do {
            System.out.println("\n--- ESTUDIANTES ---");
            System.out.println("1. Registrar estudiante");
            System.out.println("2. Buscar estudiante");
            System.out.println("3. Listar estudiantes");
            System.out.println("4. Regresar");

            opcion = leerEntero("Elige una opcion: ");

            switch (opcion) {
                case 1:
                    registrarEstudiante();
                    break;
                case 2:
                    buscarEstudiante();
                    break;
                case 3:
                    arbolEstudiantes.listarInOrder();
                    break;
                case 4:
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 4);
    }

    public static void registrarEstudiante() {
        int matricula = leerEntero("Matricula: ");

        sc.nextLine();

        System.out.print("Nombre completo: ");
        String nombre = sc.nextLine();

        System.out.print("Telefono: ");
        String telefono = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Domicilio: ");
        String domicilio = sc.nextLine();

        Estudiante estudiante = new Estudiante(matricula, nombre, telefono, email, domicilio, new ArregloCalificaciones());
        boolean registrado = arbolEstudiantes.insertar(estudiante);

        if (registrado) {
            historial.push("Se registro el estudiante " + matricula);
            System.out.println("Estudiante registrado correctamente.");
        } else {
            System.out.println("No se pudo registrar porque la matricula ya existe.");
        }
    }

    public static void buscarEstudiante() {
        int matricula = leerEntero("Ingresa la matricula a buscar: ");

        Estudiante estudiante = arbolEstudiantes.buscar(matricula);

        if (estudiante == null) {
            System.out.println("No se encontro el estudiante.");
        } else {
            System.out.println("Estudiante encontrado:");
            System.out.println(estudiante);
        }
    }

    public static void menuCursos() {
        int opcion;

        do {
            System.out.println("\n--- CURSOS ---");
            System.out.println("1. Agregar curso");
            System.out.println("2. Eliminar curso");
            System.out.println("3. Listar cursos");
            System.out.println("4. Regresar");

            opcion = leerEntero("Elige una opcion: ");

            switch (opcion) {
                case 1:
                    agregarCurso();
                    break;
                case 2:
                    eliminarCurso();
                    break;
                case 3:
                    arregloCursos.listar();
                    break;
                case 4:
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 4);
    }

    public static void agregarCurso() {
        sc.nextLine();

        System.out.print("Clave del curso: ");
        String clave = sc.nextLine();

        System.out.print("Nombre del curso: ");
        String nombre = sc.nextLine();

        Curso curso = new Curso(clave, nombre);
        arregloCursos.agregar(curso);

        historial.push("Se agrego el curso " + clave);

        System.out.println("Curso agregado correctamente.");
    }

    public static void eliminarCurso() {
        sc.nextLine();

        System.out.print("Clave del curso a eliminar: ");
        String clave = sc.nextLine();

        boolean eliminado = arregloCursos.eliminar(clave);

        if (eliminado) {
            historial.push("Se elimino el curso " + clave);
            System.out.println("Curso eliminado correctamente.");
        } else {
            System.out.println("No se encontro el curso.");
        }
    }

    public static void menuInscripciones() {
        int opcion;

        do {
            System.out.println("\n--- INSCRIPCIONES ---");
            System.out.println("1. Inscribir estudiante en un curso");
            System.out.println("2. Ver inscritos de un curso");
            System.out.println("3. Regresar");

            opcion = leerEntero("Elige una opcion: ");

            switch (opcion) {
                case 1:
                    inscribirEstudianteCurso();
                    break;
                case 2:
                    verInscritosCurso();
                    break;
                case 3:
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 3);
    }

    public static void inscribirEstudianteCurso() {
        int matricula = leerEntero("Matricula del estudiante: ");

        Estudiante estudiante = arbolEstudiantes.buscar(matricula);

        if (estudiante == null) {
            System.out.println("El estudiante no existe.");
            return;
        }

        sc.nextLine();

        System.out.print("Clave del curso: ");
        String clave = sc.nextLine();

        Curso curso = arregloCursos.buscar(clave);

        if (curso == null) {
            System.out.println("El curso no existe.");
            return;
        }

        boolean inscrito = curso.inscribirEstudiante(estudiante);

        if (inscrito) {
            historial.push("Se inscribio el estudiante " + matricula + " al curso " + clave);
        }
    }

    public static void verInscritosCurso() {
        sc.nextLine();

        System.out.print("Clave del curso: ");
        String clave = sc.nextLine();

        Curso curso = arregloCursos.buscar(clave);

        if (curso == null) {
            System.out.println("El curso no existe.");
        } else {
            System.out.println("Estudiantes inscritos en el curso " + clave + ":");
            curso.mostrarInscritos();
        }
    }

    public static void menuCalificaciones() {
        int opcion;

        do {
            System.out.println("\n--- CALIFICACIONES ---");
            System.out.println("1. Agregar calificacion");
            System.out.println("2. Mostrar calificaciones y promedio");
            System.out.println("3. Listar estudiantes ordenados por promedio");
            System.out.println("4. Regresar");

            opcion = leerEntero("Elige una opcion: ");

            switch (opcion) {
                case 1:
                    agregarCalificacion();
                    break;
                case 2:
                    mostrarCalificacionesPromedio();
                    break;
                case 3:
                    listarOrdenadosPorPromedio();
                    break;
                case 4:
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 4);
    }

    public static void agregarCalificacion() {
        int matricula = leerEntero("Matricula del estudiante: ");

        Estudiante estudiante = arbolEstudiantes.buscar(matricula);

        if (estudiante == null) {
            System.out.println("El estudiante no existe.");
            return;
        }

        double calificacion = leerDouble("Calificacion: ");

        estudiante.agregarCalificacion(calificacion);
        historial.push("Se agrego una calificacion al estudiante " + matricula);

        System.out.println("Calificacion agregada correctamente.");
    }

    public static void mostrarCalificacionesPromedio() {
        int matricula = leerEntero("Matricula del estudiante: ");

        Estudiante estudiante = arbolEstudiantes.buscar(matricula);

        if (estudiante == null) {
            System.out.println("El estudiante no existe.");
        } else {
            System.out.println("Estudiante: " + estudiante.getNombreCompleto());
            estudiante.mostrarCalificaciones();
        }
    }

    public static void listarOrdenadosPorPromedio() {
        ArregloEstudiantes arreglo = new ArregloEstudiantes();

        arbolEstudiantes.llenarArreglo(arreglo);
        arreglo.ordenarPorPromedio();

        System.out.println("Estudiantes ordenados por promedio:");
        arreglo.mostrar();
    }

    public static void menuHistorial() {
        int opcion;

        do {
            System.out.println("\n--- HISTORIAL ---");
            System.out.println("1. Mostrar historial");
            System.out.println("2. Deshacer ultima accion");
            System.out.println("3. Regresar");

            opcion = leerEntero("Elige una opcion: ");

            switch (opcion) {
                case 1:
                    historial.mostrar();
                    break;
                case 2:
                    deshacerUltimaAccion();
                    break;
                case 3:
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 3);
    }

    public static void deshacerUltimaAccion() {
        String accion = historial.pop();

        if (accion == null) {
            System.out.println("No hay acciones para deshacer.");
        } else {
            System.out.println("Se deshizo la ultima accion:");
            System.out.println(accion);
        }
    }

    public static int leerEntero(String mensaje) {
        System.out.print(mensaje);

        while (!sc.hasNextInt()) {
            System.out.println("Debes ingresar un numero entero.");
            sc.next();
            System.out.print(mensaje);
        }

        return sc.nextInt();
    }

    public static double leerDouble(String mensaje) {
        System.out.print(mensaje);

        while (!sc.hasNextDouble()) {
            System.out.println("Debes ingresar un numero.");
            sc.next();
            System.out.print(mensaje);
        }

        return sc.nextDouble();
    }
}