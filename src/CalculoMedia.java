import java.util.Scanner;

/**
 * Classe para calcular a média de 4 notas lidas do teclado.
 *
 * @author SeuNome
 * @version 1.0
 */
public class CalculoMedia {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== CALCULADORA DE MÉDIA ===");
        System.out.println("Digite as 4 notas:");

        // Leitura das 4 notas
        System.out.print("Nota 1: ");
        double nota1 = scanner.nextDouble();

        System.out.print("Nota 2: ");
        double nota2 = scanner.nextDouble();

        System.out.print("Nota 3: ");
        double nota3 = scanner.nextDouble();

        System.out.print("Nota 4: ");
        double nota4 = scanner.nextDouble();

        // Cálculo da média
        double media = (nota1 + nota2 + nota3 + nota4) / 4;

        // Exibição do resultado
        System.out.println("\n=== RESULTADO ===");
        System.out.println("Notas: " + nota1 + ", " + nota2 + ", " + nota3 + ", " + nota4);
        System.out.println("Média: " + String.format("%.2f", media));

        // Mensagem adicional baseada na média
        if (media >= 7.0) {
            System.out.println("Aluno APROVADO!");
        } else if (media >= 5.0) {
            System.out.println("Aluno em RECUPERAÇÃO!");
        } else {
            System.out.println("Aluno REPROVADO!");
        }

        scanner.close();
    }
}