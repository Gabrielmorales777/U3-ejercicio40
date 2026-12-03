
public class Inmueble {

    protected String direccion;
    protected double superficieMetros2;
    protected double precioBase;

    public Inmueble(String direccion, double superficieMetros2,
                    double precioBase) {
        this.direccion = direccion;
        this.superficieMetros2 = superficieMetros2;
        this.precioBase = precioBase;
    }

    public double calcularTasacion() {
        return precioBase * superficieMetros2;
    }

    public void mostrarInformacion() {
        System.out.println("Direccion: " + direccion);
        System.out.println("Superficie: " + superficieMetros2 + " m2");
        System.out.println("Precio base por m2: $" + precioBase);
        System.out.println("Tasacion comercial: $" + calcularTasacion());
    }
}
