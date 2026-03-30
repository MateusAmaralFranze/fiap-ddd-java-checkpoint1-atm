import java.util.Scanner;

public class FiapBankAtm {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Fase A – Cadastro e Autenticação

        // A.1 – Solicitar nome completo e extrair primeiro nome
        System.out.println("============================================");
        System.out.println("       Bem-vindo ao FIAP Bank ATM           ");
        System.out.println("============================================");
        System.out.print("Digite seu nome completo: ");
        String nomeCompleto = scanner.nextLine().trim();

        String primeiroNome = nomeCompleto.split(" ")[0];
        System.out.println("\nOlá, " + primeiroNome + "! Vamos configurar seu acesso.");

        // TODO: A.2 - Cadastro de senha forte
        // TODO: A.3 - Autenticação
        // TODO: Fase B - Menu Principal
        // TODO: Fase C - Operações Bancárias

        scanner.close();
    }
}