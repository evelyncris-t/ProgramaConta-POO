public class ProgramaConta {

    public static void main(String[] args) {

        Diretor diretor = new Diretor();
        diretor.setSenha(1234);

        Gerente gerente = new Gerente();
        gerente.setSenha(5678);

        Cliente cliente = new Cliente();
        cliente.setSenha(9999);

        System.out.println("Diretor autenticado: " + diretor.autenticar(1234));
        System.out.println("Gerente autenticado: " + gerente.autenticar(5678));
        System.out.println("Cliente autenticado: " + cliente.autenticar(9999));

        System.out.println("Diretor autenticado: " + diretor.autenticar(1111));
        System.out.println("Gerente autenticado: " + gerente.autenticar(2222));
        System.out.println("Cliente autenticado: " + cliente.autenticar(3333));
    }
}