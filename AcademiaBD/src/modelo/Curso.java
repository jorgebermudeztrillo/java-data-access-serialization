/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 * @author jorge.bertri
 */
public class Curso {

    private int idCurso;
    private String nombreCurso;
    private int horas;
    private double precio;


    public Curso() {

    }

    public Curso(String nombreCurso, int horas, double precio) {
        this.nombreCurso = nombreCurso;
        this.horas = horas;
        this.precio = precio;
    }

    public Curso(int idCurso, String nombreCurso, int horas, double precio) {
        this.idCurso = idCurso;
        this.nombreCurso = nombreCurso;
        this.horas = horas;
        this.precio = precio;
    }


    public int getIdCurso() {
        return idCurso;
    }

    public void setIdCurso(int idCurso) {
        this.idCurso = idCurso;
    }

    public String getNombreCurso() {
        return nombreCurso;
    }

    public void setNombreCurso(String nombreCurso) {
        this.nombreCurso = nombreCurso;
    }

    public int getHoras() {
        return horas;
    }

    public void setHoras(int horas) {
        this.horas = horas;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Curso{");
        sb.append("idCurso=").append(idCurso);
        sb.append(", nombreCurso=").append(nombreCurso);
        sb.append(", horas=").append(horas);
        sb.append(", precio=").append(precio);
        sb.append('}');
        return sb.toString();
    }


}
