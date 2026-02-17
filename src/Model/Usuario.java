package Model;

public class Usuario {
    private String pin;
    private String nombre;
    private double saldo;

    public Usuario(String pin, String nombre, double saldo) {
        this.pin = pin;
        this.nombre = nombre;
        this.saldo = saldo;
    }

    public String obtenerPin() {
        return pin;
    }

    public String obtenerNombre() {
        return nombre;
    }

    public double obtenerSaldo() {
        return saldo;
    }

    public boolean retirar(double cantidad) {
        if (cantidad <= saldo) {
            saldo -= cantidad;
            return true;
        }
        return false;
    }

    public void depositar(double cantidad) {
        saldo += cantidad;
    }
}
