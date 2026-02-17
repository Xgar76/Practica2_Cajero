package Controller;
import Model.*;
import View.*;

public class cajeroController {
    private cajeroModel modelo;

    public cajeroController() {
        modelo = new cajeroModel();
    }

    public Usuario iniciarSesion(String pin) {
        return modelo.autenticar(pin);
    }
}
