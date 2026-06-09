import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;

public class Libro {

    //----------------------------------  Atributos ---------------------------------

    private String tituloLibro;
    private String autor;
    private String editorial;



    //----------------------------------  Constructor ---------------------------------

    public Libro(String tituloLibro, String autor, String editorial ) {
        this.autor = autor;
        this.editorial = editorial;
        this.tituloLibro = tituloLibro;
    }


    //----------------------------------  Getter And Setter ---------------------------------

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getEditorial() {
        return editorial;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }

    public String getTituloLibro() {
        return tituloLibro;
    }

    public void setTituloLibro(String tituloLibro) {
        this.tituloLibro = tituloLibro;
    }


    //----------------------------------  Methods ---------------------------------



    //----------------------------------  To String  ---------------------------------


    @Override
    public String toString() {
        return "Libro{" +
                "tituloLibro='" + tituloLibro + '\'' +
                ", autor='" + autor + '\'' +
                ", editorial='" + editorial + '\'' +
                '}';
    }
}
