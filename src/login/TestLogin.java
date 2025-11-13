package login;

public class TestLogin {

    public static void main(String[] args) {
        UserFixed user = new UserFixed();

        boolean ok = user.verificarUsuario("usuario1", "senha1");

        System.out.println("Resultado da autenticação: " + ok);
        System.out.println("Nome retornado: " + user.nome);
    }
}
