package com.mycompany.autocash;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        ArrayList<Persona> users = new ArrayList<>();
        users.add(new Persona("Dante",  "73046345", "3197", 5000.50));
        users.add(new Persona("Maria",  "63456789", "9012", 3200.00));
        users.add(new Persona("Carlos", "92345678", "5678", 1800.75));
        users.add(new Persona("Ana",    "81234567", "1234", 2500.00));

        Menu menu = new Menu();
        
        JOptionPane.showMessageDialog(null,"BIENVENIDO AL NUEVO CAJERO DE PERU BANK",
                            Constantes.TITULOS[5],JOptionPane.PLAIN_MESSAGE);
        while (true) {
            menu.menuStart(users);

            int opcion = JOptionPane.showConfirmDialog(null,
                    "¿Quiere salir del sistema?",
                    Constantes.TITULOS[5],
                    JOptionPane.YES_NO_OPTION);

            if (opcion == JOptionPane.YES_OPTION) break; // ← salir del programa
        }

        JOptionPane.showMessageDialog(null, "Gracias por usar Peru Bank.\n¡Hasta pronto!",
                Constantes.TITULOS[5],JOptionPane.PLAIN_MESSAGE);
    }
}
