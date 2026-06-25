import jakarta.persistence.Persistence;
import org.hibernate.SessionFactory;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        System.out.println("Iniciando o sistema e conectando ao banco...");

        var emf = Persistence.createEntityManagerFactory("ods_integrador-pu");
        var session = emf.unwrap(SessionFactory.class).openStatelessSession();

        var scanner = new Scanner(System.in);
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n=== Sistema ODS Integrador ===");
            System.out.println("1. Testar sistema");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {
                case 1 -> System.out.println("✅ O sistema está rodando perfeitamente!");
                case 0 -> System.out.println("Encerrando...");
                default -> System.out.println("Opção inválida.");
            }
        }

        scanner.close();
        session.close();
        emf.close();
    }
}