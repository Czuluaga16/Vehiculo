// Clase hija: Coche
public class Coche extends Vehiculo {
    // Atributo adicional
    private int puertas;

    // Constructor
    public Coche(String marca, String modelo, int puertas) {
        super(marca, modelo);
        this.puertas = puertas;
    }

    // Método adicional: tocarBocina
    public void tocarBocina() {
        System.out.println("PIIII, El coche " + marca + " está tocando la bocina.");
    }

    // Getters
    public int getPuertas() {
        return puertas;
    }

    // Setters
    public void setPuertas(int puertas) {
        this.puertas = puertas;
    }

    public String toString() {
        return "Coche [marca=" + marca + ", modelo=" + modelo + ", puertas=" + puertas + "]";
    }
}
