import java.io.*;
import java.sql.SQLOutput;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class ClubLectura {

    //----------------------------------  Atributos ---------------------------------

    private ArrayList<Prestamo> listaPrestamos;


    //----------------------------------  Constructor ---------------------------------


    public ClubLectura() {
        this.listaPrestamos = new ArrayList<>();
    }

    //----------------------------------  Getter and Setter ---------------------------------


    public ArrayList<Prestamo> getListaMiembros() {
        return listaPrestamos;
    }

    public void setListaMiembros(ArrayList<Miembro> listaMiembros) {
        this.listaPrestamos = listaPrestamos;
    }

    //----------------------------------  Methods ---------------------------------



    public void leerFichero() throws IOException {
/*    a) Lectura del fichero
·         Lee el fichero miembros.txt y almacena la información en un ArrayList<Prestamos>*/

        try {

            String linea;
            String[] partes;


            // try-with-resources: se cierra solo al terminar el bloque, no hace falta br.close()
            try (BufferedReader br = new BufferedReader(new FileReader("./data/prestamos.txt"))) {

                while ((linea = br.readLine()) != null) {
                    DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                    partes = linea.split(";");

                    if (partes.length == 9) {
                        int id = Integer.parseInt(partes[0]);
                        String nombre = partes[1];
                        String mail = partes[2];
                        int tlfo = Integer.parseInt(partes[3]);
                        String ciudad = partes[4];
                        String tituloLibro = partes[5];
                        String autor = partes[6];
                        String editorial = partes[7];
                        String fecha = partes[8];

                        Libro l = new Libro(tituloLibro, autor, editorial);
                        Miembro m = new Miembro(id, nombre, mail, tlfo, ciudad);
                        Prestamo p = new Prestamo(m, l, fecha);

                        listaPrestamos.add(p);
                    }
                }
            } // aquí se cierra automáticamente el BufferedReader




            for (Prestamo dato : listaPrestamos) {
                System.out.println(dato);
            }

        } catch (FileNotFoundException e) {
            System.out.println("El archivo no se encontró: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }

    }


    public ArrayList<Prestamo> filtarEditorial(String editorial) {
       /*   b) Filtrado por editorial
·         Muestra por consola los datos de todos los miembros que tienen en préstamo libros de la editorial "Anagrama".
    */
        ArrayList<Prestamo> prestamosEditorial = new ArrayList<>();

        try {
            leerFichero();
        } catch (IOException e) {
            e.getMessage();
        }

        for (Prestamo lp : listaPrestamos) {
            if (lp.getL().getEditorial().equals(editorial)) {
                prestamosEditorial.add(lp);
            }
        }

        for (Prestamo prestamo : prestamosEditorial) {
            System.out.println(prestamo);
        }
        return listaPrestamos;
    }


    public void anadirMiembro(Prestamo p) throws IOException {

          /*  c) Añadir nuevos miembros
·         Implementa un método que permita añadir nuevos registros al fichero miembros.txt manteniendo el mismo formato.
·         Para probarlo, añade los siguientes registros:
            101;Carlos López Díaz;carlos.lopez@gmail.com;555123456;Madrid;El nombre del viento;Patrick Rothfuss;Anagrama;28/09/2019
*/
        File f = new File("./data/prestamos.txt");

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(f, true))) {

            listaPrestamos.add(p);
            bw.write(p.toString());
            bw.newLine();
            for (Prestamo lp : listaPrestamos) {
                System.out.println(lp);

            }

        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("No se pudo añadir miembro al ArrayList");


        }


    }


    public void devolucion() throws IOException {
        /*    d) Creación de un fichero de devolución

    Implementa un método que cree un nuevo fichero llamado devolucion.txt con los datos de todos los
    miembros cuyo préstamo sea del año 2019 o anterior, ya que el club quiere solicitarles la devolución
    de esos libros para cambiarlos por nuevas ediciones.*/


        File f = new File("./data/devolucion.txt");
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(f))) {

            for (Prestamo lp : listaPrestamos) {

                if (lp.getFecha().getYear() < 2019) {
                    bw.write(lp.toString());
                    bw.newLine();
                }
            }
            System.out.println("El archivo se ha creado correctamente :)");
        } catch (IOException e) {
            e.getMessage();
            e.printStackTrace();
        }
    }
    //----------------------------------  To String ---------------------------------

    @Override
    public String toString() {
        return "ClubLectura{" +
                "listaMiembros=" + listaPrestamos +
                '}';
    }
}
