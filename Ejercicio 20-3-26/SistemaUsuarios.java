import java.util.HashMap;

public class SistemaUsuarios {
    private HashMap<String, Usuario> usuarios;

    public SistemaUsuarios() {
        this.usuarios = new HashMap<>();
    }

    public void agregarUsuario(Usuario usuario) {
        usuarios.put(usuario.getDni(), usuario);
    }

    public Usuario buscarPorDni(String dni) {
        return usuarios.get(dni);
    }

    public static void main(String[] args) {
        SistemaUsuarios sistema = new SistemaUsuarios();
        sistema.agregarUsuario(new Usuario("12345678A", "Juan Pérez", "juan@email.com", "600123456"));
        sistema.agregarUsuario(new Usuario("87654321B", "Maria Garcia", "maria@email.com", "600987654"));

        Usuario encontrado = sistema.buscarPorDni("12345678A");
        if (encontrado != null) {
            System.out.println("Usuario encontrado: " + encontrado);
        } else {
            System.out.println("Usuario no encontrado");
        }
    }
}