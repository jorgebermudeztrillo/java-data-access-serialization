/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package log;

import java.io.IOException;
import java.util.logging.ConsoleHandler;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class LogManager {
    private static final Logger logger = Logger.getLogger("global");

    static {
        try {
            // ---------------------------
            // ConsoleHandler 
            // ---------------------------
            ConsoleHandler ch = new ConsoleHandler();
            ch.setLevel(Level.ALL);
            logger.addHandler(ch);

            // ---------------------------
            // FileHandler 
            // ---------------------------
            FileHandler fh = new FileHandler("errores.log", true);
            fh.setLevel(Level.ALL);
            fh.setFormatter(new SimpleFormatter()); 
            logger.addHandler(fh);

            // Evita duplicar mensajes en consola
            logger.setUseParentHandlers(false);
            logger.setLevel(Level.ALL);

        } catch (IOException e) {
            System.out.println("No se pudo inicializar el logging central");
        }
    }

    public static Logger getLogger() {
        return logger;
    }
}
