
import java.util.Scanner;

public class Ejerciciot4_16 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int puntos = 0;
        String respuesta;
        System.out.println(" TEST DE FIDELIDAD DE TU PAREJA");
        System.out.println("Responde V para verdadero o F para falso.");

        System.out.println("1. Tu pareja parece estar más inquieta de lo normal sin ningún motivo aparente.");
        respuesta = teclado.nextLine();
        if (respuesta.equalsIgnoreCase("V")) puntos += 3;

        System.out.println("2. Ha aumentado sus gastos de vestuario.");
        respuesta = teclado.nextLine();
        if (respuesta.equalsIgnoreCase("V")) puntos += 3;

        System.out.println("3. Ha perdido el interés que mostraba anteriormente por ti.");
        respuesta = teclado.nextLine();
        if (respuesta.equalsIgnoreCase("V")) puntos += 3;

        System.out.println("4. Ahora se arregla y se asea con más frecuencia.");
        respuesta = teclado.nextLine();
        if (respuesta.equalsIgnoreCase("V")) puntos += 3;

        System.out.println("5. No te deja que mires la agenda de su teléfono móvil.");
        respuesta = teclado.nextLine();
        if (respuesta.equalsIgnoreCase("V")) puntos += 3;

        System.out.println("6. A veces tiene llamadas que dice no querer contestar cuando estás delante.");
        respuesta = teclado.nextLine();
        if (respuesta.equalsIgnoreCase("V")) puntos += 3;

        System.out.println("7. Últimamente se preocupa más en cuidar la línea o estar bronceado/a.");
        respuesta = teclado.nextLine();
        if (respuesta.equalsIgnoreCase("V")) puntos += 3;

        System.out.println("8. Muchos días viene tarde después de trabajar porque dice tener más trabajo.");
        respuesta = teclado.nextLine();
        if (respuesta.equalsIgnoreCase("V")) puntos += 3;

        System.out.println("9. Has notado que últimamente se perfuma más.");
        respuesta = teclado.nextLine();
        if (respuesta.equalsIgnoreCase("V")) puntos += 3;

        System.out.println("10. Se confunde y te dice que ha estado en sitios donde no ha ido contigo.");
        respuesta = teclado.nextLine();
        if (respuesta.equalsIgnoreCase("V")) puntos += 3;
        System.out.println("RESULTADO:");

        System.out.println("Puntuación obtenida: " + puntos + " puntos.");

        if (puntos <= 10) {
            System.out.println("¡Enhorabuena! Tu pareja parece ser totalmente fiel.");
        } else if (puntos <= 22) {
            System.out.println("Quizás exista el peligro de otra persona en su vida o en su mente, aunque seguramente será algo sin importancia. No bajes la guardia.");
        } else {
            System.out.println("Tu pareja tiene todos los ingredientes para estar viviendo un romance con otra persona. Te aconsejamos que indagues un poco más y averigües qué está pasando por su cabeza.");
        }

        teclado.close();
    }
}