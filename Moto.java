// Clase hija: Moto
public class Moto extends Vehiculo {
    // Atributo adicional
    private int cilindraje;

    // Constructor
    public Moto(String marca, String modelo, int cilindraje) {
        super(marca, modelo);
        this.cilindraje = cilindraje;
    }

    // Método adicional: hacerCaballito
    public void hacerCaballito() {
        System.out.println(" La moto " + marca + " está haciendo un caballito.");
    }
    public int getCilindraje() {
        return cilindraje;
    }
    public void setCilindraje(int cilindraje) {
        this.cilindraje = cilindraje;
    }

    public String toString() {
        return "Moto [marca=" + marca + ", modelo=" + modelo + ", cilindraje=" + cilindraje + "]";
    }
}
