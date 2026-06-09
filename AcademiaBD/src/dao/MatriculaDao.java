/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.*;

import excepciones.*;
import log.LogManager;
import conexion.Conexion;

import java.util.HashMap;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import modelo.Alumno;
import modelo.Matricula;

/**
 * @author jorge.bertri
 */
public class MatriculaDao {

    //Matricular a un alumno en varios cursos en una única operación.
    public void anadirMatricula(int idAlumno, List<Integer> listaCursos) throws SQLException, ErrorTransaccionException, MatriculaDuplicadaException {
        Logger logger = LogManager.getLogger();
        logger.info("Iniciando transacción:");

        String sql = "INSERT INTO matriculas " +
                "(id_alumno,id_curso,fecha_matricula,nota_final) VALUES(?,?,?,?)";


        Connection con = null;
        ResultSet rs = null;

        try {


            con = Conexion.conectar();
            con.setAutoCommit(false);

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                for (int curso : listaCursos) {
                    ps.setInt(1, idAlumno);
                    ps.setInt(2, curso);
                    java.sql.Date fechaActual = new java.sql.Date(new java.util.Date().getTime());
                    ps.setDate(3, fechaActual);
                    ps.setDouble(4, 0.0);

                    ps.executeUpdate();
                }

            }


            con.commit();
            logger.info("Transaccion CONFIRMADA");
        } catch (SQLException e) {
            if (con != null) {
                con.rollback();
                logger.log(Level.SEVERE, "Transaccion cancelada (rollback) por error " + e);
            }
            if (e.getErrorCode() == 1062) {
                logger.log(Level.SEVERE, "Excepcion lanzada MatriculaDuplicadaException ");
                throw new MatriculaDuplicadaException("id de matricula duplicada",e);

            } else if (e.getErrorCode() == 1451) {
                logger.log(Level.SEVERE, "Excepcion lanzada ErrorTransaccionException ");
                throw new ErrorTransaccionException("No se pudo completar la tranzaccion debido a: " + e.getMessage());

            }

        } finally {
            if (con != null) {
                con.setAutoCommit(true);
                con.close();
                logger.log(Level.INFO, "Se ha cerrado la conexion y restaurado autocomit a true");
            }
        }
    }

    public HashMap<Alumno, Integer> listasAlumnosConCursoOVarios() throws SQLException {
        Logger logger = LogManager.getLogger();
        HashMap<Alumno, Integer> lista = new HashMap<>();
        logger.log(Level.INFO, "Comenzando consulta...");

        String sql = "SELECT a.nombre, c.nombre_curso, m.fecha_matricula, m.nota_final,c.id_curso\n"
                + "FROM alumnos a\n"
                + "INNER JOIN matriculas m ON a.id_alumno = m.id_alumno\n"
                + "INNER JOIN cursos c ON m.id_curso = c.id_curso;";

        try (Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {


            Alumno a = new Alumno();
            a.setIdAlumno(rs.getInt("id_alumno"));
            a.setNombre(rs.getString("nombre"));

            int numCursos = rs.getInt("NUM CURSOS");
            lista.put(a, numCursos);
            logger.log(Level.INFO, "Consulta completada");

            return lista;
        } catch (SQLException e) {

            logger.log(Level.SEVERE, "Error en colsulta: " + e.getMessage());
            System.out.println(e.getMessage());
            if (e.getErrorCode() == 1064) {
                throw new SQLException("Consulta mal redactada en estructura o sintaxis.");
            }
            throw e;


        }


    }


}
