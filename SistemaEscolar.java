import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] notas = new double[8];
        double[] mediasBimestrais = new double[4];
        double[] mediasSemestrais = new double[2];
        double mediaFinal;

        // Receber as 8 notas
        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a nota " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
        }

        // Calcular médias bimestrais (2 notas por bimestre)
        for (int i = 0; i < 4; i++) {
            mediasBimestrais[i] = (notas[i * 2] + notas[i * 2 + 1]) / 2;
        }

        // Calcular médias semestrais (2 bimestres por semestre)
        for (int i = 0; i < 2; i++) {
            mediasSemestrais[i] = (mediasBimestrais[i * 2] + mediasBimestrais[i * 2 + 1]) / 2;
        }

        // Calcular média final (média das médias semestrais)
        mediaFinal = (mediasSemestrais[0] + mediasSemestrais[1]) / 2;

        // Exibir resultados
        System.out.println("\n--- Resultados ---");
        for (int i = 0; i < 4; i++) {
            System.out.printf("Média do %dº bimestre: %.2f%n", (i + 1), mediasBimestrais[i]);
        }

        for (int i = 0; i < 2; i++) {
            System.out.printf("Média do %dº semestre: %.2f%n", (i + 1), mediasSemestrais[i]);
        }

        System.out.printf("Média final anual: %.2f%n", mediaFinal);

        sc.close();
    }
}
