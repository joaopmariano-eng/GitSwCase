package SWCASE;
import java.util.Scanner;

public class Swcase {
    public static void main(String[] args) {

        Scanner ler = new Scanner(System.in);

        double n1, n2, resultado;
        int opcao;

        System.out.print("Digite o primeiro valor: ");
        n1 = ler.nextDouble();

        System.out.print("Digite o segundo valor: ");
        n2 = ler.nextDouble();

        System.out.println("Escolha a operação:");
        System.out.println("1 Soma");
        System.out.println("2 Subtração");
        System.out.println("3 Multiplicação");
        System.out.println("4 Divisão");
        opcao = ler.nextInt();

        switch (opcao) {
            case 1:
                resultado = n1 + n2;
                System.out.println("Resultado = " + resultado);
                break;

            case 2:
                resultado = n1 - n2;
                System.out.println("Resultado = " + resultado);
                break;

            case 3:
                resultado = n1 * n2;
                System.out.println("Resultado = " + resultado);
                break;

            case 4:
                if (n2 != 0) {
                    resultado = n1 / n2;
                    System.out.println("Resultado = " + resultado);
                } else {
                    System.out.println("Não pode dividir por 0");
                }
                break;

            default:
                System.out.println("Opção inválida!");
        }

        ler.close();
    }
}