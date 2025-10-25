import java.util.Scanner;
public class PromedioL{
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        float fisica, algebra, calculo;
        double promedio;
        System.out.println("Ingrese la calificación de fisica:");
        algebra=s.nextFloat();
        System.out.println("Ingrese la calificación de algebra:");
        fisica=s.nextFloat();
        System.out.println("Ingrese la calificación de cálculo:");
        calculo=s.nextFloat();
        
        promedio=(algebra+fisica+calculo)/3.0;
        System.out.println("El promedio general es: " + promedio);
    }
}  