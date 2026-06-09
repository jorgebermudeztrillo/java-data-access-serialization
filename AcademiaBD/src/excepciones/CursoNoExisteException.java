/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package excepciones;

/**
 *
 * @author jorge.bertri
 */
public class CursoNoExisteException extends Exception{

    public CursoNoExisteException() {
    }

    public CursoNoExisteException(String message) {
        super(message);
    }

    public CursoNoExisteException(String message, Throwable cause) {
        super(message, cause);
    }
    
}
