
public class Desiciones {
    public static void main(String args[]) {
        int fechaDeLancamento = 1999;
        boolean incluidoEnElPlan = true;
        double notaDeLaPelicula = 8.2;
        String TipoPlan = "Plus";

        if (fechaDeLancamento > 2022) {
            System.out.println("Peliculas mas populares");
        }else {
            System.out.println("Pelicula Retro que aun vale la pena ver");
        }



        if (incluidoEnElPlan || TipoPlan.equals("plus")) {
            System.out.println("Disfrute de su pelicula");
        }else {
            System.out.println("Pelicula no disponible para su plan actual");
        }
    }
}
