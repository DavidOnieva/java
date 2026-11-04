
import java.util.Scanner;

public class Ejerciciot4_24 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int cargo, diasViaje, estadoCivil;
        double sueldoBase = 0;
        double dietas, sueldoBruto;
        double irpf, porcentajeIRPF;
        double sueldoNeto;
        System.out.println("Nómina de un empleado:");
        System.out.println("Selecciona el cargo:");
        System.out.println("1. Programador junior");
        System.out.println("2. Programador senior");
        System.out.println("3. Jefe de proyecto");
        System.out.print("Opcion: ");
        cargo = Integer.parseInt(sc.nextLine());
        System.out.print("Introduce los dias de viaje: ");
        diasViaje = Integer.parseInt(sc.nextLine());
        System.out.println("Estado civil:");
        System.out.println("1. Soltero");
        System.out.println("2. Casado");
        System.out.print("Opcion: ");
        estadoCivil = Integer.parseInt(sc.nextLine());
        switch (cargo) {
            case 1:
                sueldoBase = 950;
                break;
            case 2:
                sueldoBase = 1200;
                break;
            case 3:
                sueldoBase = 1600;
                break;
        }
        dietas = diasViaje * 30;
        sueldoBruto = sueldoBase + dietas;
        if (estadoCivil == 1) {
            porcentajeIRPF = 0.25;
        } else {
            porcentajeIRPF = 0.20;
        }
        irpf = sueldoBruto * porcentajeIRPF;
        sueldoNeto = sueldoBruto - irpf;
        System.out.println("Nomina:");
        System.out.printf("Sueldo base:       %.2f euros%n", sueldoBase);
        System.out.printf("Dietas (" + diasViaje + " dias):     %.2f euros%n", dietas);
        System.out.printf("Sueldo bruto:      %.2f euros%n", sueldoBruto);
        System.out.printf("IRPF (%.0f%%):      -%.2f euros%n", porcentajeIRPF * 100, irpf);
        System.out.printf("SUELDO NETO:       %.2f euros%n", sueldoNeto);
        sc.close();
    }
}