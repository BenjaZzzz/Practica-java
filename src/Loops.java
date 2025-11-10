import java.util.Scanner;

public class Loops {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double nota = 0;
        double mediaEvaluaciones = 0.0;

        for (int i = 0; i <= 3; i++) {
            System.out.println("Escribe la nota que le darias a la pelicula matrix");
            nota = input.nextDouble();
            mediaEvaluaciones =   mediaEvaluaciones + nota;
        }

        System.out.println("La media de evaluaciones para la pelicula matrix es: " + (int) (mediaEvaluaciones / 3) );

    }
}
