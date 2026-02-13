package TrenLogistico;

public class Vagon {

    private String tipoCarga;
    private double peso;

    public Vagon(String tipoCarga, double peso) {
        this.tipoCarga = tipoCarga;
        this.peso = peso;
    }

    @Override
    public String toString() {
        return "[Carga: " + tipoCarga + " | Peso: " + peso + "t]";
    }
}
