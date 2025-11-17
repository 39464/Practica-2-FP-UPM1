// IRENE LOMBARDO CABRERA, BW0038, IWSIM12

import java.util.Scanner;

public class Sesion2 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int anio, diaPos;

        System.out.print("Introduzca el año que desea: ");
        anio = teclado.nextInt();
        while (anio < 1901 || anio > 2099) {
            System.out.println("Ese no es un año válido.");
            System.out.print("Introduzca el año que desea: ");
            anio = teclado.nextInt();
        }

        System.out.println("Introduzca el número (entre 0 y 6), que indique el día de la semana correspondiente al 1 de enero de " + anio);
        System.out.print("(Domingo = 0, lunes = 1 ... sábado = 6): ");
        diaPos = teclado.nextInt();
        while (diaPos < 1 || diaPos > 6) {
            System.out.println("Ese no es un día válido.");
            System.out.print("Introduzca el día correcto: ");
            diaPos = teclado.nextInt();
        }

        System.out.println();
        System.out.println("Calendario de " + anio);
        System.out.println("Enero");
        System.out.println("L\tM\tX\tJ\tV\tS\tD");
        if (diaPos == 0) {
            diaPos = 7;
        }

        for (int i = 1; i < diaPos; i++) {
            System.out.print("\t");
        }

        for (int i = 1; i <= 31; i++) {
            System.out.print(i + "\t");
            diaPos++;
            if (diaPos == 8) {
                System.out.println();
                diaPos = 1;
            }
        }

        System.out.println();
        System.out.println("\nFebrero");
        System.out.println("L\tM\tX\tJ\tV\tS\tD");

        for (int i = 1; i < diaPos; i++) {
            System.out.print("\t");
        }

        if (anio % 4 == 0) {
            for (int i = 1; i <= 29; i++) {
                System.out.print(i + "\t");
                diaPos++;
                if (diaPos == 8) {
                    System.out.println();
                    diaPos = 1;
                }
            }
        } else {
            for (int i = 1; i <= 28; i++) {
                System.out.print(i + "\t");
                diaPos++;
                if (diaPos == 8) {
                    System.out.println();
                    diaPos = 1;
                }
            }
        }
    }
}

