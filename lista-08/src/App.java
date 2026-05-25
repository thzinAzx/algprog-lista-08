import java.util.Scanner;

public class App {
    static Scanner scanner = new Scanner(System.in);

    static void Atividade1(int numero) {
        for (int i = 1; i <= numero; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }

    static void Atividade2(int numero) {
        int contador = 1;

        while (contador <= numero) {
            for (int i = 1; i <= contador; i++) {
                System.out.print(i + " ");
            }
            System.out.println("");
            contador++;
        }
    }

    static int Atividade3(int a, int b, int c) {
        return a + b + c;
    }

    static char Atividade4(int n) {
        if (n > 0) {
            return 'P';
        } else {
            return 'N';
        }
    }

    public static double Atividade5(double taxaImposto, double custo) {

        double valorImposto = custo * (taxaImposto / 100);

        return custo + valorImposto;
    }

    static void Atividade6() {
        // TODO
    }

    static void menu() {
        int opcao = 0, numero = 0;

        while (opcao != 7) {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Atividade 1");
            System.out.println("2 - Atividade 2");
            System.out.println("3 - Atividade 3");
            System.out.println("4 - Atividade 4");
            System.out.println("5 - Atividade 5");
            System.out.println("6 - Atividade 6");
            System.out.println("7 - Sair");
            System.out.print("Escolha uma opcao: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Digite um número inteiro: ");
                    numero = scanner.nextInt();
                    Atividade1(numero);
                    break;
                case 2:
                    System.out.print("Digite um número inteiro: ");
                    numero = scanner.nextInt();
                    Atividade2(numero);
                    break;
                case 3:
                    System.out.print("Digite o primeiro número: ");
                    int n1 = scanner.nextInt();

                    System.out.print("Digite o segundo número: ");
                    int n2 = scanner.nextInt();

                    System.out.print("Digite o terceiro número: ");
                    int n3 = scanner.nextInt();

                    System.out.println("Soma = " + Atividade3(n1, n2, n3));
                    break;
                case 4:
                    System.out.print("Digite um número: ");
                    numero = scanner.nextInt();

                    System.out.println("Resultado: " + Atividade4(numero));
                    break;
                case 5:
                    System.out.print("Digite o custo do produto: ");
                    double custo = scanner.nextDouble();

                    System.out.print("Digite a taxa de imposto (%): ");
                    double taxa = scanner.nextDouble();

                    System.out.println("Valor com imposto: " + Atividade5(taxa, custo));

                    break;
                case 6:
                    Atividade6();
                    break;
                case 7:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }
        }
    }

    public static void main(String[] args) {
        menu();
    }
}