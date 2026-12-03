
public class Departamento extends Inmueble {

    private double expensasMensuales;
    private int pisoUbicacion;

    public Departamento(String direccion, double superficieMetros2,
                        double precioBase, double expensasMensuales,
                        int pisoUbicacion) {

        super(direccion, superficieMetros2, precioBase);
        this.expensasMensuales = expensasMensuales;
        this.pisoUbicacion = pisoUbicacion;
    }

    @Override
    public double calcularTasacion() {
        double tasacionBase = super.calcularTasacion();

        double factorPiso = 1 + (pisoUbicacion * 0.02);
        double ajusteExpensas = expensasMensuales * 12 * 0.5;

        return (tasacionBase * factorPiso) - ajusteExpensas;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("\n--- DEPARTAMENTO ---");
        super.mostrarInformacion();
        System.out.println("Expensas mensuales: $" + expensasMensuales);
        System.out.println("Piso de ubicacion: " + pisoUbicacion);
    }
}
