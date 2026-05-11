import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("ingresa tu nombre");
        String nombre = sc.nextLine();
        System.out.println("Horas trabajadas");
        int horas = sc.nextInt();
        System.out.println("Pago por hora");
        int pagoporhora = sc.nextInt();

        int pago =horas*pagoporhora;
        double isr = pago*.1;
        double pagototal = pago-isr;
        System.out.println("salario bluto: "+pago);
        System.out.println("descuento del isr del 10% :"+isr );
        System.out.println("pago total despuel del descuento:"+pagototal );
        if(pagototal > 1200){
            System.out.println("Empleado con ingresos altos");
        }




    }
    }
