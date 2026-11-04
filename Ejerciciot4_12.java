import java.util.Scanner;
public class Ejerciciot4_12 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int puntuacion = 0;
        int respuesta;

        System.out.println("CUESTIONARIO:");
        System.out.println("Responde a las 10 preguntas.");
        System.out.println("Cada respuesta correcta suma 1 punto.");
        System.out.println("1. ¿Qué es Java?");
        System.out.println("1. Un sistema operativo");
        System.out.println("2. Un lenguaje de programación");
        System.out.println("3. Un navegador");
        System.out.print("Respuesta: ");
        respuesta = Integer.parseInt(sc.nextLine());
        if (respuesta == 2) puntuacion++;
        System.out.println("2. ¿Qué instrucción muestra texto por pantalla?");
        System.out.println("1. System.out.println()");
        System.out.println("2. Scanner()");
        System.out.println("3. int()");
        System.out.print("Respuesta: ");
        respuesta = Integer.parseInt(sc.nextLine());
        if (respuesta == 1) puntuacion++;
        System.out.println("3. ¿Qué tipo de dato almacena números enteros?");
        System.out.println("1. String");
        System.out.println("2. boolean");
        System.out.println("3. int");
        System.out.print("Respuesta: ");
        respuesta = Integer.parseInt(sc.nextLine());
        if (respuesta == 3) puntuacion++;
        System.out.println("4. ¿Qué símbolo se utiliza para comentarios de una línea?");
        System.out.println("1. //");
        System.out.println("2. **");
        System.out.println("3. ##");
        System.out.print("Respuesta: ");
        respuesta = Integer.parseInt(sc.nextLine());
        if (respuesta == 1) puntuacion++;
        System.out.println("5. ¿Qué estructura permite tomar decisiones?");
        System.out.println("1. for");
        System.out.println("2. if");
        System.out.println("3. Scanner");
        System.out.print("Respuesta: ");
        respuesta = Integer.parseInt(sc.nextLine());
        if (respuesta == 2) puntuacion++;
        System.out.println("6. ¿Qué tipo de dato almacena verdadero o falso?");
        System.out.println("1. int");
        System.out.println("2. double");
        System.out.println("3. boolean");
        System.out.print("Respuesta: ");
        respuesta = Integer.parseInt(sc.nextLine());
        if (respuesta == 3) puntuacion++;
        System.out.println("7. ¿Para qué sirve un bucle for?");
        System.out.println("1. Repetir instrucciones");
        System.out.println("2. Crear una clase");
        System.out.println("3. Mostrar imágenes");
        System.out.print("Respuesta: ");
        respuesta = Integer.parseInt(sc.nextLine());
        if (respuesta == 1) puntuacion++;
        System.out.println("8. ¿Qué palabra se utiliza para crear una clase?");
        System.out.println("1. public");
        System.out.println("2. class");
        System.out.println("3. static");
        System.out.print("Respuesta: ");
        respuesta = Integer.parseInt(sc.nextLine());
        if (respuesta == 2) puntuacion++;
        System.out.println("9. ¿Qué clase permite leer datos introducidos por teclado?");
        System.out.println("1. Scanner");
        System.out.println("2. Math");
        System.out.println("3. String");
        System.out.print("Respuesta: ");
        respuesta = Integer.parseInt(sc.nextLine());
        if (respuesta == 1) puntuacion++;
        System.out.println("10. ¿Qué método es el punto de entrada de un programa Java?");
        System.out.println("1. start()");
        System.out.println("2. run()");
        System.out.println("3. main()");
        System.out.print("Respuesta: ");
        respuesta = Integer.parseInt(sc.nextLine());
        if (respuesta == 3) puntuacion++;
        System.out.println("Has obtenido: " + puntuacion + " puntos sobre 10.");
        System.out.println("Calificación: " + puntuacion + "/10");

        if (puntuacion >= 5) {
            System.out.println("Has aprobado.");
        } else {
            System.out.println("Necesitas seguir practicando.");
        }

        sc.close();
    }
}

