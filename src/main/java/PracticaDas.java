import java.util.Scanner;

public class PracticaDas {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("Ingrese una opcion");
            System.out.println("1 sumar");
            System.out.println("2 restar");
            System.out.println("3 multiplicar");
            System.out.println("4 dividir");
            System.out.println("5 salir");

            opcion = entrada.nextInt();  // primero lee la opción

            if (opcion >= 1 && opcion <= 4) {
                System.out.println("Ingrese primer numero");
                int NumUno = entrada.nextInt();

                System.out.println("Ingrese segundo numero");
                int NumDos = entrada.nextInt();

                int resultado = 0;
                switch (opcion) {
                    case 1:
                        resultado = NumUno + NumDos;
                        System.out.println("Resultado es: " + resultado);
                        break;
                    case 2:
                        resultado = NumUno - NumDos;
                        System.out.println("Resultado es: " + resultado);
                        break;
                    case 3:
                        resultado = NumUno * NumDos;
                        System.out.println("Resultado es: " + resultado);
                        break;
                    case 4:
                        if (NumDos != 0) {
                            resultado = NumUno / NumDos;
                            System.out.println("Resultado es: " + resultado);
                        } else {
                            System.out.println("Error: no se puede dividir entre 0");
                        }
                        break;
                }
            } else if (opcion != 5) {
                System.out.println("Opcion Incorrecta");
            }

            System.out.println(); // salto de línea para claridad

        } while (opcion != 5);

        System.out.println("Programa finalizado");
    }
}
