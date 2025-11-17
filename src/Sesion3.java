// IRENE LOMBARDO CABRERA, BW0038, IWSIM12

import java.util.Scanner;

public class Sesion3 {
    public static void main(String[] args) {
        int opcion = 0;
        do {
            opcion = menu(opcion);
            switch (opcion) {
                case 1:
                    ejecutarOpcion1();
                    break;
                case 2:
                    ejecutarOpcion2();
                    break;
                case 3:
                    ejecutarOpcion3();
                    break;
                case 4:
                    ejecutarOpcion4();
                    break;
                case 5:
                    ejecutarOpcion5();
                    break;
            }
        } while (opcion != 0);
    }


    private static void ejecutarOpcion1() {
        int mes;
        System.out.println("Introduzca el mes. ");
        mes = leerNumero(1, 12);
        int resultado = Sesion4.getDiasTranscurridosHastaRecursivo(mes);
        System.out.println("Han transcurrido " + resultado + " días.\n\n");
    }

    private static void ejecutarOpcion2() {
        int numeroDia = 0;
        String diaSemana = "";
        System.out.println("Introduzca el dia. ");
        int dia = leerNumero(1, 31);
        System.out.println("Introduzca el mes. ");
        int mes = leerNumero(1, 12);
        System.out.println("Introduzca el año. ");
        int anio = leerNumero(1900, 2100);
        if (esFechaCorrecta(dia, mes, anio)) {
            numeroDia = getDiaDeLaSemana(dia, mes, anio);
            switch (numeroDia) {
                case 0:
                    diaSemana = "Domingo";
                    break;
                case 1:
                    diaSemana = "Lunes";
                    break;
                case 2:
                    diaSemana = "Martes";
                    break;
                case 3:
                    diaSemana = "Miercoles";
                    break;
                case 4:
                    diaSemana = "Jueves";
                    break;
                case 5:
                    diaSemana = "Viernes";
                    break;
                case 6:
                    diaSemana = "Sabado";
                    break;
            }
            System.out.printf("\nEl día de la semana de %02d-%02d-%02d", dia, mes, anio);
            System.out.print(" es un " + diaSemana+"\n\n");        } else {
            System.out.println("Introduce un día de la semana válido.");
        }
    }

    public static void ejecutarOpcion3() {
        Sesion4.domingosDelMes();
    }

    public static void ejecutarOpcion4() {
        Sesion4.siguienteFechaConMismoDia();
    }

    public static void ejecutarOpcion5() {
        Sesion4.mostrarDiasEntre();
    }

    public static int menu(int resultado) {
        System.out.println("MENU");
        System.out.println("1. Calcular el número de días transcurridos en un anio hasta el comienzo de un mes determinado");
        System.out.println("2. Calcular el día de la semana asociado a una fecha");
        System.out.println("3. Mostrar todos los domingos de un mes determinado");
        System.out.println("4. Calcular la siguiente fecha a partir de 2025 que coincida en día de la semana a una fecha dada");
        System.out.println("5. Calcular la distancia en días entre dos fechas de un año no bisiesto.");
        System.out.println("0. Salir");
        resultado = leerNumero(0, 5);
        return resultado;
    }

    public static int leerNumero(int n1, int n2) {
        int opcion;
        Scanner teclado = new Scanner(System.in);
        do {
            System.out.print("Introduzca un número entre " + n1 + " y " + n2 + ": ");
            opcion = teclado.nextInt();
        } while (opcion < n1 || opcion > n2);
        return opcion;
    }

    public static boolean esFechaCorrecta(int dia, int mes, int anio) {
        boolean esCorrecta = false;
        if ((anio == 1900 && mes <= 3) || (anio == 2100 && mes >= 2)) {
            System.out.println("Fecha incorrecta");
        } else {
            switch (mes) {
                case 1, 3, 5, 7, 8, 10, 12:
                    esCorrecta = (dia <= 31);
                    break;
                case 4, 6, 9, 11:
                    esCorrecta = (dia <= 30);
                    break;
                case 2:
                    esCorrecta = ((anio % 4 == 0 && dia <= 29) || (anio % 4 != 0 && dia <= 28));
                    break;
            }
        }
        return esCorrecta;
    }

    public static int getDiasDeMes(int mes) {
        int numeroDias = 0;
        switch (mes) {
            case 1:
                numeroDias = 31;
                break;
            case 2:
                numeroDias = 28;
                break;
            case 3:
                numeroDias = 31;
                break;
            case 4:
                numeroDias = 30;
                break;
            case 5:
                numeroDias = 31;
                break;
            case 6:
                numeroDias = 30;
                break;
            case 7:
                numeroDias = 31;
                break;
            case 8:
                numeroDias = 31;
                break;
            case 9:
                numeroDias = 30;
                break;
            case 10:
                numeroDias = 31;
                break;
            case 11:
                numeroDias = 30;
                break;
            case 12:
                numeroDias = 31;
                break;
        }
        return numeroDias;
    }

    public static int getDiasTranscurridosHasta(int mes) {
        int resultado = 0;
        for (int i = 0; i < mes; i++) {
            resultado += getDiasDeMes(i);
        }
        return resultado;
    }

    public static int getDiaDeLaSemana(int dia, int mes, int anio) {
        int resultado = 0;
        int diaTotal = (anio - 1900) * 365;
        diaTotal += ((anio - 1900) / 4);
        if (anio % 4 == 0 || mes == 1 || mes == 2) {
            diaTotal -= 1;
        }
        diaTotal += dia + getDiasTranscurridosHasta(mes);
        resultado = diaTotal % 7;
        return resultado;
    }
}
