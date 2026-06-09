/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import modelo.Matricula;
import conexion.Conexion;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.logging.Level;

import modelo.Alumno;

import java.util.logging.Logger;

import log.LogManager;
import excepciones.AlumnoNoExisteException;
import excepciones.CursoNoExisteException;
import excepciones.ErrorTransaccionException;
import excepciones.MatriculaDuplicadaException;

/**
 * @author jorge.bertri
 */
public class AlumnoDao {

    private static Logger logger = LogManager.getLogger();

    public boolean anadirAlumno(Alumno a) throws SQLException, MatriculaDuplicadaException {

        String sql = "INSERT INTO alumnos (nombre,apellidos,email,fecha_nacimiento) VALUES (?,?,?,?)";
        try (Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, a.getNombre());
            ps.setString(2, a.getApellidos());
            ps.setString(3, a.getEmail());
            ps.setDate(4, a.getFechaNacimiento());

            int filas = ps.executeUpdate();

            if (filas > 0) {
                logger.log(Level.INFO, "Alumno añadido correctamente: " + a.getNombre());
                return true;
            }

            return false;

        } catch (SQLException e) {

            logger.log(Level.SEVERE, "Error al insertar en la base de datos: ", e);

            System.out.println(e.getMessage());


            if (e.getErrorCode() == 1062) {
                throw new MatriculaDuplicadaException("El alumno o su mail están duplicados", e);
            }

            throw e;

        }

    }

    public boolean eliminarAlumno(int idAlumno) throws SQLException, AlumnoNoExisteException {

        String sql = "DELETE FROM alumnos WHERE id_alumno =?";
        boolean esExitoso = false;
        try (Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idAlumno);
            int filasAfec = ps.executeUpdate();

            logger.log(Level.INFO, "ÉXITO. Alumno con id " + idAlumno + " elimniado.");


            return esExitoso;
        } catch (SQLException e) {

            logger.log(Level.SEVERE, "Error al eliminar alumno", e);

            System.out.println(e.getMessage());

            if (e.getErrorCode() == 1451) {
                throw new AlumnoNoExisteException("Error. Alumno con id no existente o violación de restricción de integridad referencial.");


            } else if (e.getErrorCode() == 1064) {
                throw new SQLException("Error. Consulta mal redactada en estructura o sintaxis.");

            }
            throw e;

        }

    }

    public boolean modificarAlumno(Alumno a) throws SQLException, AlumnoNoExisteException {

        String sql = "UPDATE alumnos SET nombre=?,apellidos=?,email=?,fecha_nacimiento=? WHERE id_alumno=? ";
        boolean esExitoso = false;
        try (Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, a.getApellidos());
            ps.setString(2, a.getApellidos());
            ps.setString(3, a.getEmail());
            ps.setInt(4, a.getIdAlumno());

            int filasAfec = ps.executeUpdate();

            if (filasAfec > 0) {
                esExitoso = true;
                logger.log(Level.INFO, "Alumno con id: " + a.getIdAlumno() + " modificado correctamente");

            }

            return esExitoso;


        } catch (SQLException e) {

            logger.log(Level.SEVERE, "Imposible modificar el alumno: " + a.getIdAlumno());

            if (e.getErrorCode() == 1062) {
                throw new AlumnoNoExisteException("ERROR. ALumno con id inexistente", e);

            }
            throw e;

        }

    }

    public List<Alumno> listarAlumnos() throws SQLException {

        List<Alumno> lista = new ArrayList<>();

        String sql = "SELECT id_alumno,nombre,apellidos,email,fecha_nacimiento FROM alumnos ";

        try (Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Alumno a = new Alumno();
                a.setIdAlumno(rs.getInt("id_alumno"));
                a.setNombre(rs.getString("nombre"));
                a.setApellidos(rs.getString("apellidos"));
                a.setEmail(rs.getString("email"));
                a.setFechaNacimiento(rs.getDate("fecha_nacimiento"));

                lista.add(a);

            }
            return lista;
        }

    }

    public HashMap<Alumno, Integer> listarAlumnosConMasCursos(int cantidad) throws SQLException {

        HashMap<Alumno, Integer> lista = new HashMap<>();
        String sql = "SELECT a.id_alumno , a.nombre ,COUNT(m.id_curso) as 'NUM CURSOS'\n"
                + "FROM alumnos a \n"
                + "INNER JOIN matriculas m ON m.id_alumno = a.id_alumno\n"
                + "GROUP BY a.id_alumno, a.nombre\n"
                + "HAVING COUNT(m.id_curso) > ?;";

        try (Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, cantidad);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Alumno a = new Alumno();

                    a.setIdAlumno(rs.getInt("id_alumno"));
                    a.setNombre(rs.getString("nombre"));

                    int numCursos = rs.getInt("NUM CURSOS");
                    lista.put(a, numCursos);
                }
                return lista;
            }
        }
    }

    public HashMap<Alumno, Matricula> alumnoMatriculadoEnCurso(int idCurso) throws SQLException {

        HashMap<Alumno, Matricula> lista = new HashMap<>();

        String sql = "SELECT a.id_alumno,a.nombre,m.id_matricula,m.id_curso\n"
                + "FROM alumnos a\n"
                + "INNER JOIN matriculas m ON m.id_alumno = a.id_alumno\n"
                + "INNER JOIN cursos c ON c.id_curso = m.id_curso\n"
                + "WHERE c.id_curso = ?";

        try (Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idCurso);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Alumno a = new Alumno();

                    a.setIdAlumno(rs.getInt("id_alumno"));
                    a.setNombre(rs.getString("nombre"));

                    Matricula m = new Matricula();
                    m.setIdMatricula(rs.getInt("id_matricula"));
                    m.setIdCurso(rs.getInt("id_curso"));
                    lista.put(a, m);

                }
            }
        }
        return lista;
    }

    public List<Alumno> alumnosSinCurso() throws SQLException {

        List<Alumno> lista = new ArrayList<>();

        String sql = "SELECT id_alumno, nombre, apellidos \n"
                + "FROM alumnos \n"
                + "WHERE id_alumno NOT IN (SELECT id_alumno FROM matriculas)";

        try (Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Alumno a = new Alumno();

                a.setIdAlumno(rs.getInt("id_alumno"));
                a.setNombre(rs.getString("nombre"));
                a.setApellidos(rs.getString("apellidos"));

                lista.add(a);

            }
            return lista;

        } catch (Exception e) {

        }
        return lista;
    }

}
