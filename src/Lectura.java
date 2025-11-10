import java.util.Scanner;

public class Lectura {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Escribe el nombre de tu pelicula favorita: ");
        String pelicula = teclado.nextLine();
        System.out.print("Escribe la fecha de lanzamiento de tu pelicula favorita: ");
        int fechaDeLanzamiento = teclado.nextInt();
        System.out.print("Que nota le das a tu pelicula favorita: ");
        double notaDeLaPelicula = teclado.nextDouble();

        System.out.println(pelicula);
        System.out.println(fechaDeLanzamiento);
        System.out.println(notaDeLaPelicula);

    }
}