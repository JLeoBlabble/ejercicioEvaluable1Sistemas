package coleccion.clases;
import java.util.ArrayList;

// Clase que gestiona la colección.
public class Coleccion {

    // Un solo ArrayList para todos los elementos
    private ArrayList<ElementoColeccionable> items;

    // Constructor
    public Coleccion() {
        this.items = new ArrayList<>();
    }

    // Métodos
    public void anadirMoneda(Moneda moneda) {
        this.items.add(moneda);
    }
    public void anadirSello(Sello sello) {
        this.items.add(sello);
    }

    public void mostrarMonedas() {
        System.out.println("Mostrando todas las monedas: ");
        int contador = 0;
        for (ElementoColeccionable item : this.items) {
            // Usar 'instanceof' para diferenciar los objetos en la lista
            if (item instanceof Moneda) {
                System.out.println(item); // Llama al toString() de Moneda
                System.out.println("--------------------");
                contador++;
            }
        }
        if (contador == 0) {
            System.out.println("No hay monedas en la colección.");
        }
    }

    public void mostrarSellos() {
        System.out.println("Mostrando todos los sellos: ");
        int contador = 0;
        for (ElementoColeccionable item : this.items) {
            if (item instanceof Sello) {
                System.out.println(item); // Llama al toString() de Sello
                System.out.println("--------------------");
                contador++;
            }
        }
        if (contador == 0) {
            System.out.println("No hay sellos en la colección.");
        }
    }

    public double obtenerPrecioTotal() {
        double total = 0.0;
        for (ElementoColeccionable item : this.items) {
            // Llama al getPrecio() en ElementoColeccionable
            total += item.getPrecio();
        }
        return total;
    }

    public double obtenerRarezaMedia() {
        if (this.items.isEmpty()) {
            return 0.0;
        }

        double sumaRareza = 0;
        for (ElementoColeccionable item : this.items) {
            sumaRareza += item.getRareza();
        }

        return sumaRareza / this.items.size();
    }
}