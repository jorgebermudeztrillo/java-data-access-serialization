/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.Conexion;
import modelo.Curso;
import modelo.Matricula;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

import excepciones.*;

import log.LogManager;

public class CursoDao {
    /**
     * @author jorge.bertri
     */

    private static Logger logger = LogManager.getLogger();


    public boolean anadirCurso(Curso c) throws SQLException, CursoNoExisteException {

        String sql = "INSERT INTO cursos (nombre_curso,horas,precio) VALUES (?,?,?)";

        try (Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getNombreCurso());
            ps.setInt(2, c.getHoras());
            ps.setDouble(3, c.getPrecio());

            int filasAfec = ps.executeUpdate();
            logger.log(Level.INFO, "ÉXITO, INSERCION COMPLETADA");
            return filasAfec > 0;
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "ERROR. NO SE PUDO COMLETAR LA INSERCION");

            if (e.getErrorCode() == 1451) {
                throw new CursoNoExisteException("EROR, Curso inexistente ", e);
            }

            throw e;
        }
    }

    public boolean eliminarCurso(int id) throws SQLException, CursoNoExisteException {

        String sql = "DELETE FROM cursos WHERE id_curso =?";

        try (Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            int filasAfec = ps.executeUpdate();

            logger.log(Level.INFO, "ÉXITO, ELIMINACIÓN COMPLETADA");
            return filasAfec > 0;

        } catch (SQLException e) {
            logger.log(Level.INFO,"ERROR");
            if (e.getErrorCode()==1451) {
                throw new CursoNoExisteException("EROR, Curso inexistente", e);

            }
            throw e;
        }
    }

    public boolean modificarCurso(Curso c) throws SQLException,CursoNoExisteException {

        String sql = "UPDATE  cursos SET nombre_curso=?,horas=?,precio=? WHERE id_curso =? ";

        try (Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getNombreCurso());
            ps.setInt(2, c.getHoras());
            ps.setDouble(3, c.getPrecio());
            ps.setInt(4, c.getIdCurso());
            int filasAfec = ps.executeUpdate();
            return filasAfec > 0;
        } catch (SQLException e) {
            if (e.getErrorCode()==1451) {
                throw new CursoNoExisteException("ERROR, CURSO CON ID " + c.getIdCurso() +" INEXISTENTE");
            }
            throw e;
        }
    }

    public HashMap<Curso, Matricula> listarCursosDeAlumno(int idAlumno) throws SQLException {

        HashMap<Curso, Matricula> lista = new HashMap<>();

        String sql = "SELECT c.id_curso,c.nombre_curso, m.id_matricula, m.id_alumno\n"
                + "FROM cursos c\n"
                + "INNER JOIN matriculas m ON m.id_curso = c.id_curso\n"
                + "WHERE m.id_alumno = ?";

        try (Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idAlumno);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Curso c = new Curso();

                    c.setIdCurso(rs.getInt("id_curso"));
                    c.setNombreCurso(rs.getString("nombre_curso"));

                    Matricula m = new Matricula();

                    m.setIdMatricula(rs.getInt("id_matricula"));
                    m.setIdAlumno(rs.getInt("id_alumno"));

                    lista.put(c, m);

                }
            }
        }
        return lista;
    }

}
