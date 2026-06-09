/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.sql.Date;

/**
 *
 * @author jorge.bertri
 */
public class Matricula {
    
    
    
    private int idMatricula;
    private int idAlumno;
    private int idCurso;
    private Date fechaMatricula;
    private Double notaFinal;



    public Matricula(){

    }

    public Matricula(int idMatricula, int idAlumno, int idCurso, Date fechaMatricula, Double notaFinal) {
        this.idMatricula = idMatricula;
        this.idAlumno = idAlumno;
        this.idCurso = idCurso;
        this.fechaMatricula = fechaMatricula;
        this.notaFinal = notaFinal;
    }

    public int getIdMatricula() {
        return idMatricula;
    }

    public void setIdMatricula(int idMatricula) {
        this.idMatricula = idMatricula;
    }

    public int getIdAlumno() {
        return idAlumno;
    }

    public void setIdAlumno(int idAlumno) {
        this.idAlumno = idAlumno;
    }

    public int getIdCurso() {
        return idCurso;
    }

    public void setIdCurso(int idCurso) {
        this.idCurso = idCurso;
    }

    public Date getFechaMatricula() {
        return fechaMatricula;
    }

    public void setFechaMatricula(Date fechaMatricula) {
        this.fechaMatricula = fechaMatricula;
    }

    public Double getNotaFinal() {
        return notaFinal;
    }

    public void setNotaFinal(Double notaFinal) {
        this.notaFinal = notaFinal;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Matricula{");
        sb.append("idMatricula=").append(idMatricula);
        sb.append(", idAlumno=").append(idAlumno);
        sb.append(", idCurso=").append(idCurso);
        sb.append(", fechaMatricula=").append(fechaMatricula);
        sb.append(", notaFinal=").append(notaFinal);
        sb.append('}');
        return sb.toString();
    }
    
    
    
    
    
    
    
    
}
