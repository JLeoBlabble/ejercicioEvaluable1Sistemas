package coleccion.clases;
import coleccion.clases.enums.EstadoConservacionSello;

public class Sello extends ElementoColeccionable {

    // Atributos propios
    private double altura;
    private double anchura;
    private String imagen; // URL o descripción de la imagen
    private EstadoConservacionSello estadoConservacion;

    // Constructor
    public Sello(String pais, String autoridadGobernante, int annus, double valor,
                 String unidadMonetaria, int rareza, double precio,
                 double altura, double anchura, String imagen,
                 EstadoConservacionSello estadoConservacion) {

        // Llama al constructor de la superclase
        super(pais, autoridadGobernante, annus, valor, unidadMonetaria, rareza, precio);

        // Inicializa sus propios atributos
        this.altura = altura;
        this.anchura = anchura;
        this.imagen = imagen;
        this.estadoConservacion = estadoConservacion;
    }

    // Override para añadir su info
    @Override
    public String toString() {
        return "SELLO:\n" +
                super.toString() +
                "\n" +
                "  Dimensiones: " + altura + "mm x " + anchura + "mm\n" +
                "  Imagen: " + imagen + "\n" +
                "  Estado: " + estadoConservacion;
    }
}