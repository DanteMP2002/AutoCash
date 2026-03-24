package com.mycompany.autocash;
import javax.swing.JOptionPane;

public class Persona {
    // Atributos        
    private String nombre, numCuenta, password;
    private double saldoFinal;
    public int intentos = 3;
    
    // Constructor
    public Persona(String nombre, String numCuenta, String password, double saldo) {
        this.nombre     = nombre;
        this.numCuenta  = numCuenta;
        this.password   = password;
        this.saldoFinal = saldo;
    }

    // Getters
    public String getNombre()    { return nombre; }
    public String getNumCuenta() { return numCuenta; }
    public double getSaldo()     { return saldoFinal; }
    public boolean validarPassword(String password) { return this.password.equals(password); }

    
    public void depositar() {
        String entrada = JOptionPane.showInputDialog(null,
                "Ingrese el monto a depositar: ",
                Constantes.TITULOS[2], JOptionPane.QUESTION_MESSAGE);
        if (entrada == null) return;
        try {
            double monto = Double.parseDouble(entrada);
            if (monto <= 0) {
                JOptionPane.showMessageDialog(null, "El monto debe ser mayor a 0",
                        Constantes.TITULOS[2], JOptionPane.ERROR_MESSAGE);
                return;
            }
            double saldoInicial = saldoFinal;
            saldoFinal += monto;
            
            JOptionPane.showMessageDialog(null,
                    "Depósito exitoso."
                  + "\nSaldo anterior: S/" + saldoInicial
                  + "\nMonto depositado: S/" + monto
                  + "\nNuevo saldo: S/" + saldoFinal,
                    Constantes.TITULOS[2], JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Ingrese un número válido.",
                    Constantes.TITULOS[2], JOptionPane.ERROR_MESSAGE);
        }
    }

    public void retirar() {
        String entrada = JOptionPane.showInputDialog(null,
                "Ingrese el monto a retirar: ",
                Constantes.TITULOS[3], JOptionPane.QUESTION_MESSAGE);
        if (entrada == null) return;
        try {
            double monto = Double.parseDouble(entrada);
            if (monto <= 0) {
                JOptionPane.showMessageDialog(null, "El monto a retirar no puede ser negativo",
                        Constantes.TITULOS[3], JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (monto > saldoFinal) {
                JOptionPane.showMessageDialog(null,
                        "Saldo insuficiente.\nSaldo disponible: S/" + saldoFinal,
                        Constantes.TITULOS[3], JOptionPane.ERROR_MESSAGE);
                return;
            }
            double saldoInicial = saldoFinal;
            saldoFinal -= monto;
            
            JOptionPane.showMessageDialog(null,
                    "Retiro exitoso."
                  + "\nSaldo anterior: S/"+saldoInicial
                  + "\nMonto retirado: S/"+ monto
                  + "\nNuevo saldo: S/" + saldoFinal,
                    Constantes.TITULOS[3], JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Ingrese un número válido.",
                    Constantes.TITULOS[3], JOptionPane.ERROR_MESSAGE);
        }
    }

    public void verSaldo() {
        JOptionPane.showMessageDialog(null,
                "Saldo actual es: S/" + saldoFinal,
                Constantes.TITULOS[4], JOptionPane.INFORMATION_MESSAGE);
    }
}