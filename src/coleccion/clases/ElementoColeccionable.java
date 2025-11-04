package coleccion.clases;

// Clase abstracta que sirve como base para todos los elementos de la colección.
public abstract class ElementoColeccionable {

    // Atributos
    private String pais;
    private String autoridadGobernante;
    private int annus;
    private double valor;
    private String unidadMonetaria;
    private int rareza;
    private double precio;

    // Constructor para la superclase. Será llamado por las subclases (Moneda, Sello) usando super().
    public ElementoColeccionable(String pais, String autoridadGobernante, int annus,
                                 double valor, String unidadMonetaria, int rareza, double precio) {

        this.pais = pais;
        this.autoridadGobernante = autoridadGobernante;
        this.annus = annus;
        this.valor = valor;
        this.unidadMonetaria = unidadMonetaria;

        // Manejo de Excepción
        if (rareza < 1 || rareza > 100) {
            throw new IllegalArgumentException("El índice de rareza debe estar entre 1 y 100");
        }
        this.rareza = rareza;
        this.precio = precio;
    }

    // Getters (para que la clase Coleccion pueda calcular totales)
    public double getPrecio() {
        return precio;
    }
    public int getRareza() {
        return rareza;
    }

    //Override del metodo toString() (heredado de Object) para mostrar la info.
    @Override
    public String toString() {
        return  "  País: " + pais + "\n" +
                "  Autoridad: " + autoridadGobernante + "\n" +
                "  Año: " + annus + "\n" +
                "  Valor: " + valor + " " + unidadMonetaria + "\n" +
                "  Rareza: " + rareza + "/100\n" +
                "  Precio: " + precio + "€";
    }
}