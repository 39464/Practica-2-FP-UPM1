// IRENE LOMBARDO CABRERA, BW0038, IWSIM12

public class Sesion4 {

    public static void domingosDelMes() {
        System.out.println("Introduzca el mes. ");
        int mes = Sesion3.leerNumero(1, 12);
        System.out.println("Introduzca el año. ");
        int anio = Sesion3.leerNumero(1900, 2100);
        System.out.printf("\nLos dias del mes %d del año %d que caen en domingo son: ", mes, anio);
        for (int i = 1; i <= Sesion3.getDiasDeMes(mes); i++) {
            int diaSemana = Sesion3.getDiaDeLaSemana(i, mes, anio);
            if (diaSemana == 0) {
                System.out.print(i + ", ");
            }
        }
        System.out.println("\n\n");
    }


    public static void siguienteFechaConMismoDia() {
        int resultado = 0;
        System.out.println("Introduzca el dia. ");
        int dia = Sesion3.leerNumero(1, 31);
        System.out.println("Introduzca el mes. ");
        int mes = Sesion3.leerNumero(1, 12);

        if (Sesion3.esFechaCorrecta(dia, mes, 2025)) {
            int anioNuevo = 2025;
            int diaInicial = Sesion3.getDiaDeLaSemana(dia, mes, 2025);
            int diaPrueba = 0;
            do {
                anioNuevo++;
                diaPrueba = Sesion3.getDiaDeLaSemana(dia, mes, anioNuevo);
            } while (diaInicial != diaPrueba);
            String diaSemana = "";
            switch (Sesion3.getDiaDeLaSemana(dia, mes, anioNuevo)) {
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
            System.out.printf("\nEl día %02d/%02d es " + diaSemana + " y vuelve a pasar en el año %d\n\n", dia, mes, anioNuevo);
        }
    }



    public static int getDiasTranscurridosHastaRecursivo(int mes) {
        int resultado = 0;
        if (mes > 0) {
            resultado = Sesion3.getDiasDeMes(mes - 1) + getDiasTranscurridosHastaRecursivo(mes - 1);
        }
        return resultado;
    }


    public static void mostrarDiasEntre() { // pedir de nuevo hasta ser correctos, que la primera sea menor que la segunda
        int dia1 = 0; int mes1 = 0;
        int dia2 = 0; int mes2 = 0;
        do {
            System.out.println("Introduzca el primer dia. ");
            dia1 = Sesion3.leerNumero(1, 31);
            System.out.println("Introduzca el primer mes. ");
            mes1 = Sesion3.leerNumero(1, 12);
            System.out.println("Introduzca el segundo dia. ");
            dia2 = Sesion3.leerNumero(1, 31);
            System.out.println("Introduzca el segundo mes. ");
            mes2 = Sesion3.leerNumero(1, 12);
        } while ((mes1 > mes2) || (mes2 == mes1 && dia1 > dia2));

        if (Sesion3.esFechaCorrecta(dia2, mes2, 2025) && Sesion3.esFechaCorrecta(dia1, mes1, 2025)) {
            int diasTotales = diasEntre(dia1, mes1, dia2, mes2);
            System.out.printf("\nHan transcurrido %d dias entre el %d/%d y el %d/%d\n\n", diasTotales, dia1, mes1, dia2, mes2);
        }
    }

    private static int diasEntre(int dia1, int mes1, int dia2, int mes2) {
        int resultado = 0;
        if (mes1==mes2){
            resultado = dia2 - dia1;
        } else {
            resultado = diasEntre(dia1, mes1, (dia2 + Sesion3.getDiasDeMes(mes2-1)), (mes2-1));
        } return resultado;
    }


}