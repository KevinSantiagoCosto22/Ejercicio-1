import java.util.Scanner;

public class EjercicioNotas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final int NUM_ESTUDIANTES = 5;
        final int NUM_EVALUACIONES = 4;

        //se crea la matriz y el arreglo de nombres

        String[] estudiantes = new String[NUM_ESTUDIANTES];
        double[][] notas = new double[NUM_ESTUDIANTES][NUM_EVALUACIONES];

        //Ingreso de nombres 

        System.out.println("=== INGRESO DE NOMBRES ===");
        for (int i = 0; i < NUM_ESTUDIANTES; i++) {
            System.out.print("Ingrese el nombre del estudiante " + (i + 1) + ": ");
            estudiantes[i] = sc.nextLine();
        }

        // Ingreso de notas

        System.out.println("\n=== INGRESO DE NOTAS ===");
        for (int i = 0; i < NUM_ESTUDIANTES; i++) {
            for (int j = 0; j < NUM_EVALUACIONES; j++) {
                System.out.print("Ingrese la nota del estudiante " + estudiantes[i] + " en evaluación " + (j + 1) + ": ");
                notas[i][j] = sc.nextDouble();
            }
        }

        // Cálculo de promedios por estudiante

        double[] promedioEst = new double[NUM_ESTUDIANTES];
        for (int i = 0; i < NUM_ESTUDIANTES; i++) {
            double suma = 0;
            for (int j = 0; j < NUM_EVALUACIONES; j++) {
                suma += notas[i][j];
            }
            promedioEst[i] = suma / NUM_EVALUACIONES;
        }

        // Cálculo de promedios por evaluación

        double[] promedioEval = new double[NUM_EVALUACIONES];
        for (int j = 0; j < NUM_EVALUACIONES; j++) {
            double suma = 0;
            for (int i = 0; i < NUM_ESTUDIANTES; i++) {
                suma += notas[i][j];
            }
            promedioEval[j] = suma / NUM_ESTUDIANTES;
        }

        // Mejor promedio
        
        double mejorProm = promedioEst[0];
        String mejorEst = estudiantes[0];
        for (int i = 1; i < NUM_ESTUDIANTES; i++) {
            if (promedioEst[i] > mejorProm) {
                mejorProm = promedioEst[i];
                mejorEst = estudiantes[i];
            }
        }

        // RESULTADOS

        System.out.println("\n=== PROMEDIO POR ESTUDIANTE ===");
        for (int i = 0; i < NUM_ESTUDIANTES; i++) {
            System.out.printf("%s → %.2f%n", estudiantes[i], promedioEst[i]);
        }

        System.out.println("\n=== PROMEDIO POR EVALUACIÓN ===");
        for (int j = 0; j < NUM_EVALUACIONES; j++) {
            System.out.printf("Evaluación %d → %.2f%n", (j + 1), promedioEval[j]);
        }

        System.out.println("\n=== MEJOR PROMEDIO ===");
        System.out.printf("El estudiante con mejor promedio es: %s (%.2f)%n", mejorEst, mejorProm);

        System.out.println("\n=== RESULTADOS FINALES ===");
        System.out.println("--------------------------------------------------------------");
        System.out.println("| Estudiante       | Eval1 | Eval2 | Eval3 | Eval4 | Estado |");
        System.out.println("--------------------------------------------------------------");

        for (int i = 0; i < NUM_ESTUDIANTES; i++) {
            String estado = promedioEst[i] >= 3.0 ? "Aprobado" : "Reprobado";
            System.out.printf("| %-16s | %.1f  | %.1f  | %.1f  | %.1f  | %-8s |%n",
                    estudiantes[i],
                    notas[i][0], notas[i][1], notas[i][2], notas[i][3],
                    estado
            );
        }

        System.out.println("--------------------------------------------------------------");

        sc.close();
    }
}
