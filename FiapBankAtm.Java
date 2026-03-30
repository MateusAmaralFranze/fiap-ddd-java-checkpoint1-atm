import java.util.Scanner;

public class FiapBankAtm {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // =============================================
        // Fase A – Cadastro e Autenticação
        // =============================================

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

        // =============================================
        // Fase B – Menu Principal
        // =============================================

        double saldo = 0.0;
        boolean executando = true;

        System.out.println("\n============================================");
        System.out.println("   FIAP Bank - Painel do Cliente            ");
        System.out.println("   Bem-vindo(a), " + primeiroNome + "!");
        System.out.println("============================================");

        while (executando) {
            System.out.println("\n--- Menu Principal ---");
            System.out.println("[ 1 ] Consultar Saldo");
            System.out.println("[ 2 ] Fazer Depósito");
            System.out.println("[ 3 ] Fazer Saque");
            System.out.println("[ 4 ] Sair");
            System.out.print("Escolha uma opção: ");

            int opcaoMenu;

            try {
                opcaoMenu = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida! Por favor, digite um número entre 1 e 4.");
                continue;
            }

            // =============================================
            // Fase C – Operações Bancárias
            // =============================================

            switch (opcaoMenu) {

                // Opção 1 – Consultar Saldo
                case 1:
                    System.out.println("\n--- Consulta de Saldo ---");
                    System.out.printf("Seu saldo atual é: R$ %.2f%n", saldo);
                    break;

                // Opção 2 – Fazer Depósito
                case 2:
                    System.out.println("\n--- Depósito ---");
                    System.out.print("Informe o valor do depósito: R$ ");
                    double valorDeposito;

                    try {
                        valorDeposito = Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
                    } catch (NumberFormatException e) {
                        System.out.println("Valor inválido! Por favor, informe um número válido.");
                        break;
                    }

                    if (valorDeposito <= 0) {
                        System.out.println("Valor inválido! O valor do depósito deve ser maior que zero.");
                    } else {
                        saldo += valorDeposito;
                        System.out.printf("Depósito de R$ %.2f realizado com sucesso!%n", valorDeposito);
                        System.out.printf("Novo saldo: R$ %.2f%n", saldo);
                    }
                    break;

                // Opção 3 – Fazer Saque
                case 3:
                    System.out.println("\n--- Saque ---");
                    System.out.print("Informe o valor do saque: R$ ");
                    double valorSaque;

                    try {
                        valorSaque = Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
                    } catch (NumberFormatException e) {
                        System.out.println("Valor inválido! Por favor, informe um número válido.");
                        break;
                    }

                    if (valorSaque <= 0) {
                        System.out.println("Valor inválido! O valor do saque deve ser maior que zero.");
                    } else if (valorSaque > saldo) {
                        System.out.printf("Saldo insuficiente! Seu saldo atual é: R$ %.2f%n", saldo);
                    } else {
                        saldo -= valorSaque;
                        System.out.printf("Saque de R$ %.2f realizado com sucesso!%n", valorSaque);
                        System.out.printf("Novo saldo: R$ %.2f%n", saldo);
                    }
                    break;

                // Opção 4 – Sair
                case 4:
                    executando = false;
                    System.out.println("\nO FIAP Bank agradece sua preferência!");
                    System.out.println("============================================");
                    break;

                // Opção inválida
                default:
                    System.out.println("Opção inválida! Por favor, escolha uma opção entre 1 e 4.");
                    break;
            }
        }

        // Fechar o Scanner ao final
        scanner.close();
    }
}