import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ClubLectura cl = new ClubLectura();
        Miembro m = new Miembro(101, "Carlos López Díaz", "carlos.lopez@gmail.com", 555123456, "Madrid");
        Libro l = new Libro("El nombre del viento", "Patrick Rothfuss", "Anagrama");
        Prestamo p = new Prestamo(m, l, "28/09/2019");


        int opcion = -1;

        while(opcion!=5){
            System.out.println(
                    "1.      Cargar los datos desde el fichero prestamos.txt\n" +
                            "2.      Mostrar miembros con libros de la editorial Anagrama\n" +
                            "3.      Añadir nuevos miembros al fichero\n" +
                            "4.      Generar el fichero devolucion.txt con los préstamos antiguos\n" +
                            "5.      Salir del programa");
            opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    try {
                        cl.leerFichero();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    break;
                case 2:

                    cl.filtarEditorial("Anagrama");


                    break;
                case 3:
                    try {
                        cl.anadirMiembro(p);
                    } catch (IOException e) {
                        e.getMessage();
                    }
                    break;
                case 4:
                    try {
                        cl.devolucion();
                    } catch (IOException e) {
                        e.getMessage();
                        e.printStackTrace();
                    }

                    break;
                case 5:
                    System.out.println("Has saldio del programa :)");
                    break;
                default:
                    System.out.println("Escribe un numero entre 1 y 5");
                    break;
            }
        }

    }
}