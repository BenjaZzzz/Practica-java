import java.util.Scanner;

public class Desafio {
    public static void main(String[] args) {
        /*
        * Es una aplicacion bancaria para practicar todo lo aprendido
        * */
        Scanner input = new Scanner(System.in);
        String nombreCliente = "Tony Stark";
        String tipoCuenta = "Corriente";
        float saldoDisponible = 0;



    }

    public static int menuOpciones(Scanner input, String nombreCliente, String tipoCuenta, float saldoDisponible) {
        System.out.printf("""
                *************************************
                
                Nombre del cliente: %s
                Tipo del cuenta: %s
                Saldo disponible: %s
                
                ***************************************""", nombreCliente, tipoCuenta, saldoDisponible);


    }
}
