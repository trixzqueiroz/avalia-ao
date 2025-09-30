import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] notas = new double[8];

        System.out.println("Digite as 8 notas anuais do aluno:");

        // Entrada das notas
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
        }

        // Cálculo das médias bimestrais
        double b1 = (notas[0] + notas[1]) / 2;
        double b2 = (notas[2] + notas[3]) / 2;
        double b3 = (notas[4] + notas[5]) / 2;
        double b4 = (notas[6] + notas[7]) / 2;

        // Cálculo das médias semestrais
        double s1 = (b1 + b2) / 2;
        double s2 = (b3 + b4) / 2;

        // Cálculo da média final
        double mediaFinal = (s1 + s2) / 2;

        // Saída formatada
        System.out.println("\nResultados:");
        System.out.println("1º Bimestre: " + String.format("%.1f", b1));
        System.out.println("2º Bimestre: " + String.format("%.1f", b2));
        System.out.println("1º Semestre: " + String.format("%.1f", s1));
        System.out.println("----------------------");
        System.out.println("3º Bimestre: " + String.format("%.1f", b3));
        System.out.println("4º Bimestre: " + String.format("%.1f", b4));
        System.out.println("2º Semestre: " + String.format("%.1f", s2));
        System.out.println("----------------------");
        System.out.println("Média Final: " + String.format("%.1f", mediaFinal));

        sc.close();
    }
}
