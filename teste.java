import java.util.List;

public class Teste {

    public static void main(String[] args) {

        UsuarioDAO dao = new UsuarioDAO();

        dao.insert(new Usuario(1, "nome", "nome@email.com", "11911111111"));
        dao.insert(new Usuario(2, "nome", "nome@email.com", "11922222222"));
        dao.insert(new Usuario(3, "nome", "nome@email.com", "11933333333"));
        dao.insert(new Usuario(4, "nome", "nome@email.com", "11944444444"));
        dao.insert(new Usuario(5, "nome", "nome@email.com", "11955555555"));

        List<Usuario> lista = dao.getAll();

        for (Usuario u : lista) {
            System.out.println(
                u.getIdUsuario() + " - " +
                u.getNome() + " - " +
                u.getEmail() + " - " +
                u.getTelefone()
            );
        }
    }
}