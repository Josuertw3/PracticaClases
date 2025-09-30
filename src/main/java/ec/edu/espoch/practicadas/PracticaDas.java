package ec.edu.espoch.practicadas;

import java.util.Scanner;


public class PracticaDas {

    public static void main(String[] args) {
        Scanner entrada = new Scanner (System.in);
        
        
        System.out.println("Ingrese una opcion");
        System.out.println("1 sumar");
        System.out.println("2 restar");
        System.out.println("3 multiplicar");
        System.out.println("4 Dividir ");
        System.out.println("5 salir");
        
        System.out.println("Ingrese la opcion que desees");
        int NumUno= entrada.nextInt();
        
        System.out.println("Ingrese los numeros ");
        int NumDos= entrada.nextInt();
        
        int opcion= entrada.nextInt();
        
        
        int resultado = 0;
        switch (opcion) {
            case 1:
                resultado=NumUno + NumDos;
                System.out.println("Resultado es :"+resultado);
                break;
            case 2:
                resultado=NumUno - NumDos;
                System.out.println("Resultado es :"+resultado);
                break;
            case 3:
                resultado=NumUno * NumDos;
                System.out.println("Resultado es :"+resultado);
                break;
            case 4:
                resultado=NumUno / NumDos;
                System.out.println("Resultado es :"+resultado);
                break;
            default:
                System.out.println("Opcion Incorrecta");
        }

     /*Scanner entrada = new Scanner (System.in);
     
     
     int multiplicando=0;
     int multiplicador;
     int producto;
        for (int i = 1; i <= 10; i++) {
            System.out.println(multiplicando+"x"+i+";"+(multiplicando*1));
            
        }*/
     /*int multiplicando=4;
     int cont=0;
     while (cont <=10){
         System.out.println("Hola Josue "+cont);
         cont = cont+1;
        }
     */
    }
}
