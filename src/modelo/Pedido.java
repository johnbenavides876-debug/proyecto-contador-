package modelo;

public class Pedido {

    private double subtotal;

    public Pedido(double subtotal) {
        this.subtotal = subtotal;
    }

    public double getSubtotal() {
        return subtotal;
    }

    // Clase estática anidada: se usa sin crear un objeto Pedido.
    public static class CalculadoraImpuestos {

        // IVA por defecto: 15 % en Ecuador.
        public static double calcularTotal(double subtotal) {
            return calcularTotal(subtotal, 0.15);
        }

        // Tasa personalizada.
        public static double calcularTotal(double subtotal, double tasaIva) {
            return subtotal + subtotal * tasaIva;
        }
    }
}
