package modelo;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Audifono {

    private String marca;
    private String color;
    private double precio;
    private int bateria;
    private boolean conMic;
    private LocalDate fechaDeCompra;
    private BigDecimal peso;

    public Audifono() {
        this.marca = "Sin marca";
        this.color = "Negro";
        this.precio = 50.0;
        this.bateria = 100;
        this.conMic = true;
        this.fechaDeCompra = LocalDate.now();
        this.peso = new BigDecimal("0.2");
    }

    public Audifono(String marca, String color, double precio, int bateria, boolean conMic,
                    LocalDate fechaDeCompra, BigDecimal peso) {

        setMarca(marca);
        setColor(color);
        setPrecio(precio);
        setBateria(bateria);
        setConMic(conMic);
        setFechaDeCompra(fechaDeCompra);
        setPeso(peso);
    }

    public String getMarca() { return marca; }
    public void setMarca(String marca) {
        if (marca == null || marca.isBlank())
            throw new IllegalArgumentException("La marca no puede estar vacía.");
        this.marca = marca;
    }

    public String getColor() { return color; }
    public void setColor(String color) {
        if (color == null || color.isBlank())
            throw new IllegalArgumentException("El color no puede ser vacío.");
        this.color = color;
    }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) {
        if (precio <= 0 || precio > 10000)
            throw new IllegalArgumentException("El precio debe ser mayor que 0 y menor que 10000.");
        this.precio = precio;
    }

    public int getBateria() { return bateria; }
    public void setBateria(int bateria) {
        if (bateria < 0 || bateria > 100)
            throw new IllegalArgumentException("La batería debe estar entre 0 y 100.");
        this.bateria = bateria;
    }

    public boolean getConMic() { return conMic; }
    public void setConMic(boolean conMic) { this.conMic = conMic; }

    public LocalDate getFechaDeCompra() { return fechaDeCompra; }
    public void setFechaDeCompra(LocalDate fechaDeCompra) {
        if (fechaDeCompra.isAfter(LocalDate.now()))
            throw new IllegalArgumentException("La fecha no puede ser futura.");
        this.fechaDeCompra = fechaDeCompra;
    }

    public BigDecimal getPeso() { return peso; }
    public void setPeso(BigDecimal peso) {
        if (peso == null || peso.doubleValue() <= 0)
            throw new IllegalArgumentException("El peso debe ser mayor a 0.");
        this.peso = peso;
    }

    @Override
    public String toString() {
        return "Audifono{" +
                "marca='" + marca + '\'' +
                ", color='" + color + '\'' +
                ", precio=" + precio +
                ", bateria=" + bateria +
                ", conMic=" + conMic +
                ", fechaDeCompra=" + fechaDeCompra +
                ", peso=" + peso +
                '}';
    }
}
