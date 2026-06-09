public class Miembro {
    //----------------------------------  Atributos ---------------------------------
    private int id;
    private String nombre;
    private String email;
    private int telefono;
    private String ciudad;


    //----------------------------------  Constructor ---------------------------------

    public Miembro(int id, String nombre, String email, int telefono, String ciudad) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.ciudad = ciudad;
    }


    //----------------------------------  Getter And Setter ---------------------------------

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }


    //----------------------------------  Methods ---------------------------------


    //----------------------------------  To String ---------------------------------


    @Override
    public String toString() {
        return "Miembro{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", email='" + email + '\'' +
                ", telefono=" + telefono +
                ", ciudad='" + ciudad + '\'' +
                '}';
    }
}
