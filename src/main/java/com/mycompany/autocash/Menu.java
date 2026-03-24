package com.mycompany.autocash;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Menu {
    private String numCuenta, password;

    Persona p;

    public String getUser() { return p != null ? p.getNombre() : null; }
    
    public void menuStart(ArrayList<Persona> users) {
        String nombre,cuenta,pass;
        int opcion;

        do {
            opcion = JOptionPane.showOptionDialog(null,
                    "Bienvenido\n"
                  + "Elige una opcion:",
                    Constantes.TITULOS[5],
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    Constantes.opcionLogin,
                    Constantes.opcionLogin[0]);

            switch (opcion) {
                case 0 -> registrar(users);
                case 1 ->{if (menuIngresar(users)) menuOpcion();}
                case -1 -> opcion = 0;
            }

        } while (opcion != 2);
    }
    
    public void registrar(ArrayList<Persona> users) {
        String nombre = JOptionPane.showInputDialog(null,
                "Ingrese su nombre:",
                Constantes.TITULOS[5], JOptionPane.QUESTION_MESSAGE);
        if (nombre == null || nombre.trim().isEmpty()){
            Constantes.mensajeCancel();
            return;
        }
        String pass = JOptionPane.showInputDialog(null,
                "Crea tu contraseña:",
                Constantes.TITULOS[5], JOptionPane.QUESTION_MESSAGE);
        if (pass == null || pass.trim().isEmpty()){
            Constantes.mensajeCancel();
            return;
        }

        String cuenta = Constantes.cuentGenerada();
        double s = 0;
        users.add(new Persona(nombre, cuenta, pass, s));

        JOptionPane.showMessageDialog(null,
                "Registro exitoso!\nTu número de cuenta es: " + cuenta
                +"\nTu saldo actual es: S/" + s,
                Constantes.TITULOS[5], JOptionPane.INFORMATION_MESSAGE);
    }
    
    public boolean menuIngresar(ArrayList<Persona> users) {
        // 1. Pedir número de cuenta
        numCuenta = JOptionPane.showInputDialog(null,
                "Ingresa tu numero de cuenta:",
                Constantes.TITULOS[0],
                JOptionPane.QUESTION_MESSAGE);
        //Si cancela antes
        if (numCuenta == null || numCuenta.trim().isEmpty()) {
            Constantes.mensajeCancel();
            return false;
        }
        // 2. Validar que la cuenta existe
        if (!validarCuenta(users)) {
            JOptionPane.showMessageDialog(null, "Número de cuenta no encontrado.",
                    Constantes.TITULOS[0], JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // 3. Pedir contraseña y validar
        return validarPassword();
    }

    public boolean validarCuenta(ArrayList<Persona> users) {
        for (Persona u : users) {
            if (u.getNumCuenta().equals(numCuenta)) {
                p = u;  // encontró la cuenta
                return true;
            }
        }
        return false;
    }

    public boolean validarPassword() {
        do {
            if (p.intentos < 0) {
                Constantes.mensajeBloqueo();
                return false;
            }
            password = JOptionPane.showInputDialog(null,
                    "Ingresa tu contraseña:"
                  + showTry(),
                    Constantes.TITULOS[0],
                    JOptionPane.QUESTION_MESSAGE);
            if (password == null){
                Constantes.mensajeCancel();
                return false;
            }
            
            if (p.validarPassword(password)) {
                JOptionPane.showMessageDialog(null, "Bienvenido " + p.getNombre(),
                        Constantes.TITULOS[1], JOptionPane.INFORMATION_MESSAGE);
                p.intentos=3;//reiniciar intentos
                return true; // login exitoso, salir
            } else {
                p.intentos--;
                
                if (p.intentos == 0) {
                    p.intentos--;
                    Constantes.mensajeBloqueo();
                    return false;
                }
                int opcion = JOptionPane.showConfirmDialog(null,
                        "Contraseña incorrecta.\n¿Desea intentar de nuevo?\n"
                      + showTry(),
                        Constantes.TITULOS[0],
                        JOptionPane.YES_NO_OPTION);

                if (opcion == JOptionPane.NO_OPTION) return false; // salir si dice NO
            }

        } while (p.intentos > 0);
        
        return false;
    }
    
    public String showTry(){
        if (p.intentos<0) {
            return "Esta cuenta esta bloqueada";
        }
        if(p.intentos == 3){
            return "";
        }else{
            return "\nIntentos restantes: " + p.intentos;
        }
    }
    
    public void menuOpcion() {
        int opcion;

        do {
            opcion = JOptionPane.showOptionDialog(null,
                    "Bienvenido " + p.getNombre() + "\n"
                  + "Elige una opcion:",
                    Constantes.TITULOS[1],
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    Constantes.opcionMenu,
                    Constantes.opcionMenu[0]);

            switch (opcion) {
                case 0 -> p.depositar();
                case 1 -> p.retirar();
                case 2 -> p.verSaldo();
                case 3 -> cerrarSesion();
                case -1 -> opcion = 0;
            }

        } while (opcion != 3);
    }
    
    //borrar al usuario activo
    public void cerrarSesion() {
    p = null;           
    numCuenta = null;
    password  = null;
    JOptionPane.showMessageDialog(null, "Sesión cerrada.", Constantes.TITULOS[0],
            JOptionPane.INFORMATION_MESSAGE);
    }
}