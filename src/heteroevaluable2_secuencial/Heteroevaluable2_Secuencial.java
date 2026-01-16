package heteroevaluable2_secuencial;

import java.util.Random;

public class Heteroevaluable2_Secuencial {

    public static final int N = 10;

    public static void main(String[] args) {

        float nota_media;
        int[][][] notas = new int[5][N][2];

        rellenar(notas);

        imprimir(notas);
        
        System.out.println("");
                
        for(int i=0; i<5; i++) {
            nota_media = calcularNotaMedia(notas[i]);
            System.out.println("La nota media para el modulo " + i + " es " + nota_media);
        }
    }

    public static void rellenar(int[][][] notas) {
        Random random = new Random();
        for (int modulo = 0; modulo < 5; modulo++) {
            for (int alumno = 0; alumno < N; alumno++) {
                for (int año = 0; año < 2; año++) {
                    notas[modulo][alumno][año] = random.nextInt(11);
                }
            }
        }
    }

    public static int calcularNotaMedia(int[][] notas) {
        int suma = 0;
        for (int alumno = 0; alumno < N; alumno++) {
            suma += notas[alumno][1];
        }
        return suma / N;
    }

    public static void imprimir(int [][][] notas) {
        for (int modulo = 0; modulo < 5; modulo++) {
            for (int alumno = 0; alumno < N; alumno++) {
                System.out.print(" "+notas[modulo][alumno][1]);
            }
            System.out.println("");
        }
    }    
}
