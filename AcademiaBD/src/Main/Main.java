package Main;

import dao.AlumnoDao;
import dao.MatriculaDao;
import dao.CursoDao;
import excepciones.AlumnoNoExisteException;
import excepciones.CursoNoExisteException;
import excepciones.ErrorTransaccionException;
import excepciones.MatriculaDuplicadaException;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import modelo.Alumno;
import modelo.Curso;
import modelo.Matricula;

import log.LogManager;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 * @author jorge.bertri
 */
public class Main {
    static LogManager logger = new LogManager();
    static AlumnoDao ad = new AlumnoDao();
    static MatriculaDao md = new MatriculaDao();
    static CursoDao cd = new CursoDao();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion = 0;

        do {
            System.out.println("- 1. AlumnoDao\n" + "- 2. MatriculaDao\n" + "- 3. CursoDao");

            opcion = sc.nextInt();

            switch (opcion) {
                case 1:

                    int opcion2 = 0;

                    do {

                        System.out.println("- 1. Añadir Alumno\n"
                                + "- 2. Eliminar Alumno\n"
                                + "- 3. Modificar Alumno\n"
                                + "- 4. Listar Alumnos\n"
                                + "- 5. Listar Alumnos Con Mas Cursos \n"
                                + "- 6. Alumno Matriculado En Curso\n"
                                + "- 7. Alumnos sin Curso\n" +
                                "- 8. Salir");

                        opcion2 = sc.nextInt();
                        switch (opcion2) {
                            case 1:
                                try {

                                    Alumno a = new Alumno("Enzo", "González Peá", "enzogonzpe@gmail.com", "06/04/1964");
                                    boolean esExitoso = ad.anadirAlumno(a);
                                    System.out.println("¿INSERCION EXITOSA? " + esExitoso);

                                } catch (MatriculaDuplicadaException e) {

                                    System.out.println(e.getMessage());
                                    System.out.println(e.getCause());

                                } catch (SQLException e) {
                                    e.getMessage();
                                    e.getErrorCode();
                                    e.getSQLState();
                                    e.printStackTrace();
                                }

                                break;
                            case 2:

                                try {
                                    boolean esExitosa = ad.eliminarAlumno(6);
                                    System.out.println("¿INSERCION EXITOSA? " + esExitosa);

                                } catch (AlumnoNoExisteException e) {
                                    System.out.println(e.getMessage());
                                    System.out.println(e.getCause());

                                } catch (SQLException e) {
                                    e.getMessage();
                                    e.getErrorCode();
                                    e.getSQLState();
                                    e.printStackTrace();
                                }

                                break;
                            case 3:

                                Alumno a2 = new Alumno(6, "Julian", "Bermúdez Peña", "julianberpa@gmail.com", "03/08/1990");
                                try {
                                    boolean esExitosa = ad.modificarAlumno(a2);
                                    System.out.println("¿MODIFICACION EXITOSA? " + esExitosa);

                                } catch (AlumnoNoExisteException e) {
                                    e.getMessage();
                                    e.printStackTrace();
                                } catch (SQLException e) {
                                    e.getMessage();
                                    e.getErrorCode();
                                    e.getSQLState();
                                    e.printStackTrace();
                                }

                                break;
                            case 4:

                                try {
                                    List<Alumno> listaAlu = ad.listarAlumnos();
                                    for (Alumno alumno : listaAlu) {
                                        System.out.println(alumno);
                                    }

                                } catch (SQLException e) {
                                    e.getMessage();
                                    e.getErrorCode();
                                    e.getSQLState();
                                    e.printStackTrace();
                                }

                                break;
                            case 5:

                                try {

                                    HashMap<Alumno, Integer> mapAlu = ad.listarAlumnosConMasCursos(1);

                                    for (Map.Entry<Alumno, Integer> entry : mapAlu.entrySet()) {
                                        Alumno key = entry.getKey();
                                        Integer value = entry.getValue();

                                        System.out.println("Alumno: " + entry.getKey() + " Cursos: " + entry.getValue());
                                    }

                                } catch (SQLException e) {
                                    e.getMessage();
                                    e.getErrorCode();
                                    e.getSQLState();
                                    e.printStackTrace();
                                }

                                break;
                            case 6:

                                try {

                                    HashMap<Alumno, Matricula> lista = ad.alumnoMatriculadoEnCurso(2);

                                    for (Map.Entry<Alumno, Matricula> entry : lista.entrySet()) {
                                        Alumno key = entry.getKey();
                                        Matricula value = entry.getValue();

                                        System.out.println("Alumno: " + entry.getKey() + " Curso: " + entry.getValue());

                                    }

                                } catch (SQLException e) {
                                    e.getMessage();
                                    e.getErrorCode();
                                    e.getSQLState();
                                    e.printStackTrace();
                                }

                                break;
                            case 7:

                                try {

                                    List<Alumno> lista = ad.alumnosSinCurso();
                                    for (Alumno alumno : lista) {

                                        System.out.println(alumno);
                                    }

                                } catch (SQLException e) {
                                    System.out.println(e.getMessage());
                                    e.printStackTrace();
                                }

                            case 8:
                                System.err.println("SALIENDO DEL ALUMNODAO");
                                break;
                            default:
                                System.err.println("Elige una opcion entre 1-7");
                        }

                    } while (opcion2 != 8);

                    break;
                case 2:
                    int opcion3 = 0;

                    do {

                        System.out.println("- 1.Matricular a un alumno en varios cursos en una única operación.\n"
                                + "- 2.Lista de Alumnos Con  un Curso O Varios.\n"
                                + "- 3.Salir");

                        opcion3 = sc.nextInt();

                        switch (opcion3) {
                            case 1:

                                try {

                                    int c1 = 3;
                                    int c2 = 4;
                                    int c3 = 5;
                                    List<Integer> lista = new ArrayList<>();
                                    lista.add(c1);
                                    lista.add(c2);
                                    lista.add(c3);

                                    md.anadirMatricula(3, lista);

                                } catch (ErrorTransaccionException e) {
                                    System.out.println(e.getMessage());

                                } catch (MatriculaDuplicadaException e) {
                                    System.out.println(e.getMessage());

                                }catch (SQLException e) {
                                    System.out.println(e.getMessage());
                                    System.out.println(e.getErrorCode());
                                    System.out.println(e.getSQLState());

                                }

                                break;
                            case 2:

                                try {
                                    HashMap<Alumno, Integer> hashLista = md.listasAlumnosConCursoOVarios();
                                    for (Map.Entry<Alumno, Integer> entry : hashLista.entrySet()) {
                                        Alumno key = entry.getKey();
                                        Integer value = entry.getValue();
                                        System.out.println("Alumno: " + entry.getKey() + " Cursos: " + entry.getValue());
                                    }

                                } catch (SQLException e) {
                                    System.out.println(e.getMessage());
                                    System.out.println(e.getErrorCode());
                                    System.out.println(e.getSQLState());
                                }

                                break;
                            case 3:
                                System.err.println("Saliendo de MatriculaDao");
                                break;
                            default:
                                System.err.println("Introduce un numero entr 1- 3");

                        }

                    } while (opcion3 != 3);

                    break;
                case 3:
                    int opcion4 = 0;

                    do {

                        System.out.println("- 1.Añadir Curso\n"
                                + "- 2.Eliminar Curso\n"
                                + "- 3.Modificar Curso\n"
                                + "- 4.Listar Cursos de Alumnos\n"
                                + "- 5.Salir");

                        opcion4 = sc.nextInt();

                        switch (opcion4) {
                            case 1:

                                try {
                                    Curso c = new Curso("Pyhton", 180, 100.05);


                                    cd.anadirCurso(c);

                                } catch (CursoNoExisteException e) {
                                    System.out.println(e.getMessage());

                                } catch (SQLException e) {
                                    System.out.println(e.getMessage());
                                    System.out.println(e.getErrorCode());
                                    System.out.println(e.getSQLState());
                                }

                                break;
                            case 2:

                                try {

                                    cd.eliminarCurso(6);

                                } catch (CursoNoExisteException e) {
                                    System.out.println(e.getMessage());

                                } catch (SQLException e) {
                                    System.out.println(e.getMessage());
                                    System.out.println(e.getErrorCode());
                                    System.out.println(e.getSQLState());
                                }
                                break;
                            case 3:

                                try {

                                    Curso c1 = new Curso(6, "JavaScript", 220, 150.80);
                                    cd.modificarCurso(c1);

                                } catch (CursoNoExisteException e) {
                                    System.out.println(e.getMessage());

                                } catch (SQLException e) {
                                    System.out.println(e.getMessage());
                                    System.out.println(e.getErrorCode());
                                    System.out.println(e.getSQLState());
                                }
                                break;
                            case 4:

                                try {

                                    Curso c1 = new Curso(6, "JavaScript", 220, 150.80);
                                    HashMap<Curso, Matricula> hashLista = cd.listarCursosDeAlumno(6);

                                    for (Map.Entry<Curso, Matricula> entry : hashLista.entrySet()) {
                                        Curso key = entry.getKey();
                                        Matricula value = entry.getValue();
                                        System.out.println("Curso: " + entry.getKey() + " Matricula: " + entry.getValue());

                                    }

                                } catch (SQLException e) {
                                    System.out.println(e.getMessage());
                                    System.out.println(e.getErrorCode());
                                    System.out.println(e.getSQLState());
                                }
                                break;
                            case 5:
                                System.err.println("Saliendo de CursoDao");
                                break;
                            default:
                                System.err.println("Introduce un numero entre 1- 5 ");

                        }

                    } while (opcion4 != 5);

                    break;
                case 4:
                    System.err.println("SALIENDO DEL PROGRAMA");
                    break;

                default:
                    System.out.println("Escribe una opcion entre 1 y 4");
            }

        } while (opcion != 4);

    }

}
