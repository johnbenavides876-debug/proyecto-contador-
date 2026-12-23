package vista;

import modelo.Contador;
import modelo.Conversor;
import modelo.Pedido;

public class Main {

    public static void main(String[] args) {

        // Crea 3 objetos de Contador. Cada constructor suma 1 al contador compartido.
        new Contador();
        new Contador();
        new Contador();
        System.out.println("Instancias creadas: " + Contador.obtenerTotalInstancias());   // 3

        // Métodos estáticos: se llaman con el nombre de la clase, sin crear objetos.
        System.out.println(Conversor.convertir(100.0) + " °F");   // 212.0 °F
        System.out.println(Conversor.convertir(2500) + " km");    // 2.5 km

        // Clase anidada estática: se llama con Pedido.CalculadoraImpuestos.
        System.out.println(Pedido.CalculadoraImpuestos.calcularTotal(100));        // 115.0 (IVA 15 %)
        System.out.println(Pedido.CalculadoraImpuestos.calcularTotal(100, 0.12));  // 112.0 (IVA 12 %)
    }
}
