package Model;
import java.util.*;

public class cajeroModel {
    private List<Usuario> usuarios;

    public cajeroModel() {
        usuarios = new ArrayList<Usuario>();
        usuarios.add(new Usuario("1234", "Juan", 1000));
        usuarios.add(new Usuario("5678", "Maria", 2500));
    }

    public Usuario autenticar(String pin) {
        for (Usuario usuario : usuarios) {
            if (usuario.obtenerPin().equals(pin)) {
                return usuario;
            }
        }
        return null;
    }
}
