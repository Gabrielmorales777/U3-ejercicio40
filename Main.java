
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        Casa casa = new Casa(
                "Av. San Martin 1500, Mendoza",
                120,
                800000,
                80,
                2
        );

        Departamento departamento = new Departamento(
                "Las Heras 450, Mendoza",
                75,
                950000,
                80000,
                5
        );

        LocalComercial local = new LocalComercial(
                "Peatonal Sarmiento 200, Mendoza",
                90,
                1200000,
                true,
                "Comercial"
        );

        ArrayList<Inmueble> inmuebles = new ArrayList<>();

        inmuebles.add(casa);
        inmuebles.add(departamento);
        inmuebles.add(local);

        System.out.println("===== TASACION DE INMUEBLES =====");

        double tasacionTotal = 0;

        for (Inmueble inmueble : inmuebles) {

            inmueble.mostrarInformacion();

            double tasacion = inmueble.calcularTasacion();
            tasacionTotal += tasacion;

            System.out.println("Tasacion final: $" + tasacion);
        }

        System.out.println("\n===== RESUMEN GENERAL =====");
        System.out.println("Cantidad de inmuebles: " + inmuebles.size());
        System.out.println("Valor total de la cartera: $" + tasacionTotal);
    }
}
