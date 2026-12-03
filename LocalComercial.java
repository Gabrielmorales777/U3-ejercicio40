
public class LocalComercial extends Inmueble {

    private boolean vidrieraCalle;
    private String zonificacionMunicipal;

    public LocalComercial(String direccion, double superficieMetros2,
                          double precioBase, boolean vidrieraCalle,
                          String zonificacionMunicipal) {

        super(direccion, superficieMetros2, precioBase);
        this.vidrieraCalle = vidrieraCalle;
        this.zonificacionMunicipal = zonificacionMunicipal;
    }

    @Override
    public double calcularTasacion() {
        double tasacion = super.calcularTasacion();

        if (vidrieraCalle) {
            tasacion *= 1.20;
        }

        if (zonificacionMunicipal.equalsIgnoreCase("Comercial")) {
            tasacion *= 1.30;
        } else if (zonificacionMunicipal.equalsIgnoreCase("Mixta")) {
            tasacion *= 1.10;
        }

        return tasacion;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("\n--- LOCAL COMERCIAL ---");
        super.mostrarInformacion();
        System.out.println("Vidriera a la calle: " + vidrieraCalle);
        System.out.println("Zonificacion municipal: " + zonificacionMunicipal);
    }
}
