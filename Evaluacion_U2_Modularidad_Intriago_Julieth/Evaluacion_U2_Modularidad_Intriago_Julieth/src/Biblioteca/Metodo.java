package Biblioteca;

import java.util.Scanner;

public class Metodo {
    public static int leerMinutos(Scanner sc) {
        int minutos;

    }

    public static int horasCobradas(int minutos) {
        if (minutos < 1 || minutos > 1440) {
           
        return (minutos + 59) / 60;
    }

    public static double tarifa(int horas, char tipo) {
        if (horas < 1) {
          
        }

        double total = horas * precioPorHora;
        return horas > 8 ? total * 0.80 : total;
    }
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int minutos = leerMinutos(sc);
            int horas = horasCobradas(minutos);
        
        }
    }
}
