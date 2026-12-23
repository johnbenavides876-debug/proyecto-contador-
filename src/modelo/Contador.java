package modelo;

public class Contador {

    public static int totalInstancias = 0;            // Variable estática: pertenece a la clase, no a cada objeto.

    public Contador() {                               // Se ejecuta cada vez que hacemos new Contador().
        totalInstancias++;                            // Suma 1 al contador compartido.
    }

    public static int obtenerTotalInstancias() {      // Método estático: se llama con el nombre de la clase.
        return totalInstancias;
    }
}
