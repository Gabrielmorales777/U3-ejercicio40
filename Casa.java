
public class Casa extends Inmueble {

    private double superficiePatio;
    private int cantidadPlantas;

    public Casa(String direccion, double superficieMetros2,
                double precioBase, double superficiePatio,
                int cantidadPlantas) {

        super(direccion, superficieMetros2, precioBase);
        this.superficiePatio = superficiePatio;
        this.cantidadPlantas = cantidadPlantas;
    }

    @Override
    public double calcularTasacion() {
        double tasacionBase = super.calcularTasacion();
        double valorPatio = superficiePatio * precioBase * 0.30;

        double factorPlantas = 1 + (cantidadPlantas - 1) * 0.05;

        return (tasacionBase + valorPatio) * factorPlantas;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("\n--- CASA ---");
        super.mostrarInformacion();
        System.out.println("Superficie del patio: " + superficiePatio + " m2");
        System.out.println("Cantidad de plantas: " + cantidadPlantas);
    }
}
