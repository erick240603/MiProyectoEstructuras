package PeajeAutopista;

public class Vehiculo {

    private String placa;
    private String modelo;

    public Vehiculo(String placa, String modelo) {
        this.placa = placa;
        this.modelo = modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public String getModelo() {
        return modelo;
    }

    @Override
    public String toString() {
        return "Vehículo (Placa: " + placa + ", Modelo: " + modelo + ")";
    }
}
