package modelo;

public class Conversor {

    // Sobrecarga 1: recibe double, para temperatura.
    public static double convertir(double celsius) {
        return celsius * 9.0 / 5 + 32;
    }

    // Sobrecarga 2: recibe int, para distancia.
    public static double convertir(int metros) {
        return metros / 1000.0;
    }
}