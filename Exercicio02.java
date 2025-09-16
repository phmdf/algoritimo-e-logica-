import java.util.Random;
import java.util.Scanner;

public class ListaExercicios {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int opcao;

        do {
            System.out.println("\n=== MENU DE EXERCÍCIOS ===");
            System.out.println("1 - Contagem simples (while)");
            System.out.println("2 - Soma até zero (while)");
            System.out.println("3 - Tabuada (do while)");
            System.out.println("4 - Adivinhação (do while)");
            System.out.println("5 - Fatorial (while)");
            System.out.println("6 - Contagem regressiva (for)");
            System.out.println("7 - Números pares (for)");
            System.out.println("8 - Soma múltiplos de 3 (for)");
            System.out.println("9 - Média de notas (for)");
            System.out.println("10 - Números primos (for)");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1: // Contagem simples
                    System.out.print("Digite um número: ");
                    int n1 = sc.nextInt();
                    int i = 1;
                    while (i <= n1) {
                        System.out.println(i);
                        i++;
                    }
                    break;

                case 2: // Soma até zero
                    int soma = 0, num;
                    System.out.println("Digite números (0 para parar): ");
                    num = sc.nextInt();
                    while (num != 0) {
                        soma += num;
                        num = sc.nextInt();
                    }
                    System.out.println("Soma = " + soma);
                    break;

                case 3: // Tabuada
                    char resp;
                    do {
                        System.out.print("Digite um número para ver a tabuada: ");
                        int tab = sc.nextInt();
                        for (int j = 1; j <= 10; j++) {
                            System.out.println(tab + " x " + j + " = " + (tab * j));
                        }
                        System.out.print("Deseja outra tabuada? (S/N): ");
                        resp = sc.next().toUpperCase().charAt(0);
                    } while (resp == 'S');
                    break;

                case 4: // Adivinhação
                    int sorteado = rand.nextInt(100) + 1;
                    int chute;
                    do {
                        System.out.print("Adivinhe o número (1-100): ");
                        chute = sc.nextInt();
                        if (chute > sorteado) {
                            System.out.println("Tente um número menor");
                        } else if (chute < sorteado) {
                            System.out.println("Tente um número maior");
                        }
                    } while (chute != sorteado);
                    System.out.println("Parabéns! Você acertou.");
                    break;

                case 5: // Fatorial
                    System.out.print("Digite um número para calcular o fatorial: ");
                    int n5 = sc.nextInt();
                    int fat = 1;
                    int k = n5;
                    while (k > 0) {
                        fat *= k;
                        k--;
                    }
                    System.out.println(n5 + "! = " + fat);
                    break;

                case 6: // Contagem regressiva
                    System.out.print("Digite um número para a contagem regressiva: ");
                    int n6 = sc.nextInt();
                    for (int j = n6; j >= 0; j--) {
                        System.out.println(j);
                    }
                    break;

                case 7: // Números pares
                    System.out.println("Números pares de 1 a 50:");
                    for (int j = 1; j <= 50; j++) {
                        if (j % 2 == 0) {
                            System.out.print(j + " ");
                        }
                    }
                    System.out.println();
                    break;

                case 8: // Soma múltiplos de 3
                    System.out.print("Digite um número: ");
                    int n8 = sc.nextInt();
                    int soma3 = 0;
                    for (int j = 1; j <= n8; j++) {
                        if (j % 3 == 0) {
                            soma3 += j;
                        }
                    }
                    System.out.println("Soma dos múltiplos de 3 = " + soma3);
                    break;

                case 9: // Média de notas
                    System.out.print("Quantos alunos na turma? ");
                    int qtd = sc.nextInt();
                    double total = 0;
                    for (int j = 1; j <= qtd; j++) {
                        System.out.print("Nota do aluno " + j + ": ");
                        total += sc.nextDouble();
                    }
                    System.out.println("Média da turma = " + (total / qtd));
                    break;

                case 10: // Números primos
                    System.out.print("Digite um número: ");
                    int n10 = sc.nextInt();
                    boolean primo = true;
                    if (n10 <= 1) {
                        primo = false;
                    } else {
                        for (int j = 2; j <= Math.sqrt(n10); j++) {
                            if (n10 % j == 0) {
                                primo = false;
                                break;
                            }
                        }
                    }
                    if (primo) {
                        System.out.println(n10 + " é primo.");
                    } else {
                        System.out.println(n10 + " não é primo.");
                    }
                    break;

                case 0:
                    System.out.println("Encerrando programa...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}
