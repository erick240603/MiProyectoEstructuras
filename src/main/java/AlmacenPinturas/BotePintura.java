package AlmacenPinturas;

public class BotePintura {

    private String color;
    private String marca;

    public BotePintura(String color, String marca) {
        this.color = color;
        this.marca = marca;
    }

    public String getColor() {
        return color;
    }

    public String getMarca() {
        return marca;
    }

    @Override
    public String toString() {
        return "Bote " + color + " (Marca: " + marca + ")";
    }
}
