import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        System.out.println("Ingrese el nombre del empleado");
        String nombre = sc.nextLine();

        System.out.println("Ingrese las horas trabajadas");
        int horasTrabajadas = sc.nextInt();

        System.out.println("Ingrese cual es su pago por hora");
        float pagoPorHora = sc.nextFloat();

        double salarioBruto = pagoPorHora * horasTrabajadas;
        double isrSalario = salarioBruto * 0.10;
        double salarioFinal = salarioBruto - isrSalario;

        System.out.println("El nombre del empleado es: " + nombre);
        System.out.println("Salario antes de impuesto: " + salarioBruto);
        System.out.println("ISR descontado: " + isrSalario);
        System.out.println("Salario final: " + salarioFinal);

        if (salarioFinal > 1200) {
            System.out.println("Empleado con ingresos altos");
        }else{
            System.out.println("Empleado con ingresos bajos");
        }


    }
}