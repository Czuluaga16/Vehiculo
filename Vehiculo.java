// Clase padre: Vehiculo
public class Vehiculo {
    // Atributos
    protected String marca;
    protected String modelo;
    
    // Constructor
    public Vehiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }
    
    // Método arrancar
    public void arrancar() {
        System.out.println("El vehículo " + marca + " " + modelo + " está arrancando.");
    }
    
    // Método detener
    public void detener() {
        System.out.println("El vehículo " + marca + " " + modelo + " se ha detenido.");
    }
    
    public String getMarca() {
        return marca;
    }
    
    public String getModelo() {
        return modelo;
    }
    
    public void setMarca(String marca) {
        this.marca = marca;
    }
    
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
}
