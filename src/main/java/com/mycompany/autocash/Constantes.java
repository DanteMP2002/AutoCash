
package com.mycompany.autocash;

import java.util.Random;
import javax.swing.JOptionPane;

public class Constantes {
    public static String[] TITULOS = {"LOGIN", "MENU", "DEPOSITAR", "RETIRAR", "SALDO","PERU BANK"};
    public static String[] opcionLogin = {"Registrarse","Ingresar","Salir"};
    public static String[] opcionMenu = {"Depositar","Retirar","Ver Saldo","Salir"};
    
    public static void mensajeCancel(){
        JOptionPane.showMessageDialog(null, "Operación cancelada.",
                    TITULOS[0], JOptionPane.WARNING_MESSAGE);
    }
    
    public static void mensajeBloqueo(){
        JOptionPane.showMessageDialog(null, "Cuenta bloqueada.",
                            TITULOS[0], JOptionPane.ERROR_MESSAGE);
    }
    
    public static String cuentGenerada(){
        Random r = new Random();
        String num = null;
        num = String.valueOf(r.nextInt(1, 10));

        for (int i = 0; i < 7; i++) {
            num += r.nextInt(10);
        }
        
        return num;
    }
}
