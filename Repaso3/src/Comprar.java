public class Comprar {
    private int cedula;
    private String pelicula;
    private int entradas;
    private float total;

    public Comprar(String pelicula, int cedula, int entradas, float precio) {
        this.cedula = cedula;
        this.pelicula = pelicula;
        this.entradas = entradas;
        this.total = total * entradas;
    }

    public int getCedula() {
        return cedula;
    }

    public String getPelicula() {
        return pelicula;
    }

    public int getEntradas() {
        return entradas;
    }

    public float getTotal() {
        return total;
    }

    @Override
    public String toString() {
        return "Comprar{" +
                "cedula=" + cedula +
                ", pelicula='" + pelicula + '\'' +
                ", entradas=" + entradas +
                ", Valor $=" + String.format("%.2f", total) +
                '}';
    }
}
