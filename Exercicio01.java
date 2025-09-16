import java.util.Scanner;

public class ListaCondicionais {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n=== MENU DE EXERCÍCIOS CONDICIONAIS ===");
            System.out.println("1 - Positivo ou Negativo");
            System.out.println("2 - Par ou Ímpar");
            System.out.println("3 - Maior ou Menor de idade");
            System.out.println("4 - Produto caro ou barato");
            System.out.println("5 - Iguais ou diferentes");
            System.out.println("6 - Média de 3 notas (Aprovado/Reprovado)");
            System.out.println("7 - Pode votar e se é obrigatório");
            System.out.println("8 - Múltiplo");
            System.out.println("9 - Velocidade do carro");
            System.out.println("10 - Maior de 3 números");
            System.out.println("11 - Menor de 3 números");
            System.out.println("12 - Ordem crescente de 3 números");
            System.out.println("13 - Situação do aluno (Aprovado/Recuperação/Reprovado)");
            System.out.println("14 - Categoria esportiva");
            System.out.println("15 - Triângulo (Equilátero, Isósceles ou Escaleno)");
            System.out.println("16 - Votação e CNH");
            System.out.println("17 - Positivo, Negativo ou Zero");
            System.out.println("18 - Reajuste salarial");
            System.out.println("19 - Nota e frequência do aluno");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1: 
                    System.out.print("Digite um número: ");
                    int n1 = sc.nextInt();
                    if (n1 >= 0) System.out.println("Positivo");
                    else System.out.println("Negativo");
                    break;

                case 2:
                    System.out.print("Digite um número: ");
                    int n2 = sc.nextInt();
                    if (n2 % 2 == 0) System.out.println("Par");
                    else System.out.println("Ímpar");
                    break;

                case 3:
                    System.out.print("Digite sua idade: ");
                    int idade = sc.nextInt();
                    if (idade >= 18) System.out.println("Maior de idade");
                    else System.out.println("Menor de idade");
                    break;

                case 4:
                    System.out.print("Digite o preço do produto: R$ ");
                    double preco = sc.nextDouble();
                    if (preco > 100) System.out.println("Caro");
                    else System.out.println("Barato");
                    break;

                case 5:
                    System.out.print("Digite o primeiro número: ");
                    int a = sc.nextInt();
                    System.out.print("Digite o segundo número: ");
                    int b = sc.nextInt();
                    if (a == b) System.out.println("São iguais");
                    else System.out.println("São diferentes");
                    break;

                case 6:
                    double soma = 0;
                    for (int i = 1; i <= 3; i++) {
                        System.out.print("Digite a nota " + i + ": ");
                        soma += sc.nextDouble();
                    }
                    double media = soma / 3;
                    if (media >= 7) System.out.println("Aprovado");
                    else System.out.println("Reprovado");
                    break;

                case 7:
                    System.out.print("Digite sua idade: ");
                    int id = sc.nextInt();
                    if (id >= 18 && id <= 70) {
                        System.out.println("Pode votar - Voto obrigatório");
                    } else if (id >= 16) {
                        System.out.println("Pode votar - Voto facultativo");
                    } else {
                        System.out.println("Não pode votar");
                    }
                    break;

                case 8:
                    System.out.print("Digite o primeiro número: ");
                    int x = sc.nextInt();
                    System.out.print("Digite o segundo número: ");
                    int y = sc.nextInt();
                    if (x % y == 0) System.out.println(x + " é múltiplo de " + y);
                    else System.out.println(x + " não é múltiplo de " + y);
                    break;

                case 9:
                    System.out.print("Digite a velocidade do carro: ");
                    int vel = sc.nextInt();
                    if (vel > 80) System.out.println("Multado!");
                    else System.out.println("Dentro do limite");
                    break;

                case 10:
                    System.out.print("Digite três números: ");
                    int n10a = sc.nextInt(), n10b = sc.nextInt(), n10c = sc.nextInt();
                    int maior = Math.max(n10a, Math.max(n10b, n10c));
                    System.out.println("Maior: " + maior);
                    break;

                case 11:
                    System.out.print("Digite três números: ");
                    int n11a = sc.nextInt(), n11b = sc.nextInt(), n11c = sc.nextInt();
                    int menor = Math.min(n11a, Math.min(n11b, n11c));
                    System.out.println("Menor: " + menor);
                    break;

                case 12:
                    System.out.print("Digite três números: ");
                    int n12a = sc.nextInt(), n12b = sc.nextInt(), n12c = sc.nextInt();
                    int[] nums = {n12a, n12b, n12c};
                    java.util.Arrays.sort(nums);
                    System.out.println("Ordem crescente: " + nums[0] + ", " + nums[1] + ", " + nums[2]);
                    break;

                case 13:
                    double totalNotas = 0;
                    for (int i = 1; i <= 3; i++) {
                        System.out.print("Digite a nota " + i + ": ");
                        totalNotas += sc.nextDouble();
                    }
                    double media13 = totalNotas / 3;
                    if (media13 >= 7) System.out.println("Aprovado");
                    else if (media13 >= 5) System.out.println("Recuperação");
                    else System.out.println("Reprovado");
                    break;

                case 14:
                    System.out.print("Digite sua idade: ");
                    int idade14 = sc.nextInt();
                    if (idade14 <= 12) System.out.println("Infantil");
                    else if (idade14 <= 17) System.out.println("Juvenil");
                    else if (idade14 <= 59) System.out.println("Adulto");
                    else System.out.println("Sênior");
                    break;

                case 15:
                    System.out.print("Digite os três lados: ");
                    int l1 = sc.nextInt(), l2 = sc.nextInt(), l3 = sc.nextInt();
                    if (l1 + l2 > l3 && l1 + l3 > l2 && l2 + l3 > l1) {
                        if (l1 == l2 && l2 == l3) System.out.println("Equilátero");
                        else if (l1 == l2 || l1 == l3 || l2 == l3) System.out.println("Isósceles");
                        else System.out.println("Escaleno");
                    } else {
                        System.out.println("Não formam triângulo");
                    }
                    break;

                case 16:
                    System.out.print("Digite seu ano de nascimento: ");
                    int anoNasc = sc.nextInt();
                    System.out.print("Digite o ano atual: ");
                    int anoAtual = sc.nextInt();
                    int idade16 = anoAtual - anoNasc;
                    if (idade16 >= 16) System.out.println("Pode votar");
                    else System.out.println("Não pode votar");
                    if (idade16 >= 18) System.out.println("Pode tirar CNH");
                    break;

                case 17:
                    System.out.print("Digite um número: ");
                    int n17 = sc.nextInt();
                    if (n17 > 0) System.out.println("Positivo");
                    else if (n17 < 0) System.out.println("Negativo");
                    else System.out.println("Zero");
                    break;

                case 18:
                    System.out.print("Digite seu salário: R$ ");
                    double sal = sc.nextDouble();
                    double novoSal;
                    if (sal <= 2000) novoSal = sal * 1.10;
                    else if (sal <= 5000) novoSal = sal * 1.07;
                    else novoSal = sal * 1.05;
                    System.out.println("Novo salário: R$ " + novoSal);
                    break;

                case 19:
                    System.out.print("Digite a nota do aluno: ");
                    double nota = sc.nextDouble();
                    System.out.print("Digite a frequência (%): ");
                    int freq = sc.nextInt();
                    if (nota >= 7 && freq >= 75) System.out.println("Aprovado");
                    else System.out.println("Reprovado");
                    break;

                case 0:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        sc.close();
    }
}
