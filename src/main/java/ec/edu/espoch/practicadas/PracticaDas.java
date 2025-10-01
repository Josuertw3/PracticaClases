package ec.edu.espoch.practicadas;

public class PracticaDas {
    public static void main(String[]args)
    {
        Estudiante estudianteUno=new Estudiante();
        estudianteUno.Nombre="Jose";
        estudianteUno.Identificacion=22500;
        estudianteUno.promedio= 12;
        
        System.out.println(" Nombre " +estudianteUno.Nombre);
        System.out.println(" Identificacion "+estudianteUno.Identificacion);
        System.out.println(" Promedio "+estudianteUno.promedio);
    }
    
}
