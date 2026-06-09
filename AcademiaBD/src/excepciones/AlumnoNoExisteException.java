/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package excepciones;

/**
 *
 * @author jorge.bertri
 */
public class AlumnoNoExisteException extends Exception {

    public AlumnoNoExisteException() {
    }

    public AlumnoNoExisteException(String message) {
        super(message);
    }

    public AlumnoNoExisteException(String message, Throwable cause) {
        super(message, cause);
    }

}
