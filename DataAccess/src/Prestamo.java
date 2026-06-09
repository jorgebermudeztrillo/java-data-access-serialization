import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Prestamo {

    //----------------------------------  Atributos ---------------------------------
    private Miembro m;
    private Libro l;
    private LocalDate fecha;


    //----------------------------------  Construtor ---------------------------------

    public Prestamo(Miembro m,Libro l, String fecha ) {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        this.fecha = LocalDate.parse(fecha,dtf);
        this.l = l;
        this.m = m;
    }


    //----------------------------------  Getter And Setter ---------------------------------

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Libro getL() {
        return l;
    }

    public void setL(Libro l) {
        this.l = l;
    }

    public Miembro getM() {
        return m;
    }

    public void setM(Miembro m) {
        this.m = m;
    }


    //----------------------------------  Methods ---------------------------------


    //----------------------------------  To String  ---------------------------------


    @Override
    public String toString() {
        return "Prestamo{" +
                "m=" + m +
                ", l=" + l +
                ", fecha=" + fecha +
                '}';
    }
}
