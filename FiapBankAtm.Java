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

        // A.2 – Cadastro de senha forte em loop
        String regexSenhaForte = "^(?=.*[0-9])(?=.*[A-Z])(?=.*[!@#$%^&*()\\-_+=?><]).{8,}$";
        String senhaForte = "";

        System.out.println("\n--- Cadastro de Senha ---");
        System.out.println("Sua senha deve conter:");
        System.out.println("  - Pelo menos 8 caracteres");
        System.out.println("  - Pelo menos 1 letra maiúscula");
        System.out.println("  - Pelo menos 1 número");
        System.out.println("  - Pelo menos 1 caractere especial: !@#$%^&*()-_+=?><");

        while (true) {
            System.out.print("\nCadastre sua senha: ");
            String senhaDigitada = scanner.nextLine();

            if (senhaDigitada.matches(regexSenhaForte)) {
                senhaForte = senhaDigitada;
                System.out.println("Senha cadastrada com sucesso!");
                break;
            } else {
                System.out.println("Senha inválida! Certifique-se de que ela possui:");
                System.out.println("  - Pelo menos 8 caracteres");
                System.out.println("  - Pelo menos 1 letra maiúscula (A-Z)");
                System.out.println("  - Pelo menos 1 número (0-9)");
                System.out.println("  - Pelo menos 1 caractere especial (!@#$%^&*()-_+=?><)");
            }
        }

        // A.3 – Autenticação com no máximo 3 tentativas
        System.out.println("\n--- Autenticação ---");
        int tentativasLogin = 0;
        int maximoTentativas = 3;
        boolean autenticado = false;

        while (tentativasLogin < maximoTentativas) {
            System.out.print("Digite sua senha: ");
            String senhaInformada = scanner.nextLine();
            tentativasLogin++;

            if (senhaInformada.equals(senhaForte)) {
                autenticado = true;
                System.out.println("Autenticação realizada com sucesso!");
                break;
            } else {
                int tentativasRestantes = maximoTentativas - tentativasLogin;
                if (tentativasRestantes > 0) {
                    System.out.println("Senha incorreta! Você tem mais " + tentativasRestantes + " tentativa(s).");
                }
            }
        }

        if (!autenticado) {
            System.out.println("\nACESSO BLOQUEADO");
            scanner.close();
            System.exit(0);
        }

        // TODO: Fase B - Menu Principal
        // TODO: Fase C - Operações Bancárias

        scanner.close();
    }
}