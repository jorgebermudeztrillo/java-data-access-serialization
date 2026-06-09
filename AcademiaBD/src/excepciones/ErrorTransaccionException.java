/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package excepciones;

/**
 *
 * @author jorge.bertri
 */
public class ErrorTransaccionException extends Exception {

    public ErrorTransaccionException() {
    }

    public ErrorTransaccionException(String message) {
        super(message);
    }

    public ErrorTransaccionException(String message, Throwable cause) {
        super(message, cause);
    }
    
}
