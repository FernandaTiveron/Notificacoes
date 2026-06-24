public class Main {

    public static void main(String[] args) {

        UsuarioService usuario1 =
                new UsuarioService(new EmailNotificador());

        usuario1.registrar("João");

        System.out.println();

        UsuarioService usuario2 =
                new UsuarioService(new WhatsappNotificador());

        usuario2.registrar("Maria");

        System.out.println();

        UsuarioService usuario3 =
                new UsuarioService(new SmsNotificador());

        usuario3.registrar("Carlos");
    }
}