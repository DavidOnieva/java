
import java.util.Scanner;

public class Ejerciciot4_22 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String dia;
        int horas, minutos;
        int minutosActuales;
        int minutosFinSemana;
        int minutosRestantes;
        System.out.println("Introduce el día de la semana:");
        dia= sc.nextLine();
        System.out.println("Introduce la hora:");
        horas = Integer.parseInt(sc.nextLine());
        System.out.println("Introduce los minutos:");
        minutos = Integer.parseInt(sc.nextLine());
        switch (dia) {
            case "lunes":
                minutosActuales = 0;
                break;
            case "martes":
                minutosActuales = 24 * 60;
                break;
            case "miercoles":
            case "miércoles":
                minutosActuales = 2 * 24 * 60;
                break;
            case "jueves":
                minutosActuales = 3 * 24 * 60;
                break;
            case "viernes":
                minutosActuales = 4 * 24 * 60;
                break;
            default:
                minutosActuales = 0;
        }
        minutosActuales += horas * 60 + minutos;
        minutosFinSemana = 4 * 24 * 60 + 15 * 60;
        minutosRestantes = minutosFinSemana - minutosActuales;
        System.out.println("Faltan " + minutosRestantes + " minutos");
        System.out.println("para el fin de semana.");

        sc.close();
    }
}
