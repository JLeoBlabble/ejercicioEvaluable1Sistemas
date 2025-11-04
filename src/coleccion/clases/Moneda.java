package coleccion.clases;
import coleccion.clases.enums.EstadoConservacionMoneda;

public class Moneda extends ElementoColeccionable {

    // Atributos propios de Moneda
    private String composicion;
    private double peso;
    private double diametro;
    private double grosor;
    private EstadoConservacionMoneda estadoConservacion;

    //Constructor de Moneda, parámetros suyos y los del padre
    public Moneda(String pais, String autoridadGobernante, int annus, double valor,
                  String unidadMonetaria, int rareza, double precio,
                  String composicion, double peso, double diametro,
                  double grosor, EstadoConservacionMoneda estadoConservacion) {

        // Llama al constructor de la superclase (1ª línea)
        super(pais, autoridadGobernante, annus, valor, unidadMonetaria, rareza, precio);

        // Inicializa sus propios atributos
        this.composicion = composicion;
        this.peso = peso;
        this.diametro = diametro;
        this.grosor = grosor;
        this.estadoConservacion = estadoConservacion;
    }

    // Override de toString() para añadir la info de Moneda
    @Override
    public String toString() {
        return "MONEDA:\n" +
                super.toString() + // Llama al toString() del padre
                "\n" +
                "  Composición: " + composicion + "\n" +
                "  Peso: " + peso + "g\n" +
                "  Diámetro: " + diametro + "mm\n" +
                "  Estado: " + estadoConservacion;
    }
}