import br.model.Sistema;
import br.model.Usuario;

public class Main {
    public static void main(String[] args) {

        Sistema sistema = new Sistema();

        // Registrando usuários
        sistema.registrarSuporte(new Usuario("Alice"));
        sistema.registrarSuporte(new Usuario("Diego"));

        sistema.registrarLaboratorio(new Usuario("Bruno"));
        sistema.registrarLaboratorio(new Usuario("Érica"));

        sistema.registrarSecretaria(new Usuario("Carla", 1));
        sistema.registrarSecretaria(new Usuario("Fernando", 3));
        sistema.registrarSecretaria(new Usuario("Hugo", 2));

        // Exibir estado
        sistema.mostrarEstados();

        System.out.println("\nAtendimentos:");
        System.out.println("Suporte -> " + sistema.atender("suporte"));
        System.out.println("Laboratório -> " + sistema.atender("laboratorio"));
        System.out.println("Secretaria -> " + sistema.atender("secretaria"));

        // Depois do atendimento
        System.out.println("\nEstados atualizados:");
        sistema.mostrarEstados();

        System.out.println("\nHistórico:");
        sistema.mostrarHistorico();
    }
}

