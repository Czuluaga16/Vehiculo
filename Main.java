// Clase Main para probar los objetos
public class Main {
    public static void main(String[] args) {
        // Crear un objeto Coche
        Coche miCoche = new Coche("Toyota", "TXL", 4);
        System.out.println("Coche creado: " + miCoche);
        miCoche.arrancar();
        miCoche.tocarBocina();
        miCoche.detener();

        System.out.println("\n" + "\n");

        // Crear un objeto Moto
        Moto miMoto = new Moto("koenigsegg", "Agera", 5032);
        System.out.println("Moto creada: " + miMoto);
        miMoto.arrancar();
        miMoto.hacerCaballito();
        miMoto.detener();

        System.out.println("\n" +   "\n");

        // Crear otro vehículo
        Vehiculo vehiculoGeneral = new Vehiculo("Ford", "Mustang");
        System.out.println("Vehículo general: " + vehiculoGeneral.getMarca() + " " + vehiculoGeneral.getModelo());
        vehiculoGeneral.arrancar();
        vehiculoGeneral.detener();
    }
}
