// IRENE LOMBARDO CABRERA, BW0038, IWSIM12

import java.util.Scanner;

public class Sesion1 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int dia, mes, diasTotales;
        int anio;

        System.out.println("Ingrese el día del mes: ");
        dia = teclado.nextInt();
        if (dia >= 1 && dia <= 31) {

            System.out.println("Ingrese el mes: ");
            mes = teclado.nextInt();
            if (mes >= 1 && mes <= 12) {

                System.out.println("Ingrese el año: ");
                anio = teclado.nextInt();
                if (anio >= 1900 && anio <= 2100) {

                    diasTotales = (anio - 1900)*365;
                    diasTotales += (anio - 1900) / 4;
                    if (anio % 4 == 0 || mes == 1 || mes == 2) {
                        diasTotales -= 1;
                    }
                    switch (mes - 1) {
                        case 11:
                            diasTotales += 30;
                        case 10:
                            diasTotales += 31;
                        case 9:
                            diasTotales += 30;
                        case 8:
                            diasTotales += 31;
                        case 7:
                            diasTotales += 31;
                        case 6:
                            diasTotales += 30;
                        case 5:
                            diasTotales += 31;
                        case 4:
                            diasTotales += 30;
                        case 3:
                            diasTotales += 31;
                        case 2:
                            diasTotales += 28;
                        case 1:
                            diasTotales += 31;
                    }
                    diasTotales += dia;
                    int numSemana = diasTotales%7;
                    String nombreDia = "" ;
                    switch (numSemana) {
                        case 0:
                            nombreDia = "Domingo";
                            break;
                        case 1:
                            nombreDia = "Lunes";
                            break;
                        case 2:
                            nombreDia = "Martes";
                            break;
                        case 3:
                            nombreDia = "Miercoles";
                            break;
                        case 4:
                            nombreDia = "Jueves";
                            break;
                        case 5:
                            nombreDia = "Viernes";
                            break;
                        case 6:
                            nombreDia = "Sabado";
                            break;
                    }
                    System.out.printf("El día de la semana de la fecha %d/%d/%d es un " + nombreDia, dia, mes, anio);

                } else {
                    System.out.println("Ese año no es válido");
                }
            } else {
                System.out.println("Ese mes no es válido");
            }
        } else {
            System.out.println("Ese día no es válido!!");
        }
    }
}

