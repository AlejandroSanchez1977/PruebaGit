import java.util.ArrayList;
import java.util.List;

public class TP1 {
    public static void main(String[] args) {
        List<String> apellidos = new ArrayList<String>();
        apellidos.add("Sanchez");
        apellidos.add("Sciurano");
        apellidos.add("Miguel");
        apellidos.add("Mesa");
        apellidos.add("Collado");
        String Ape2 = "Sciurano";
        int pos = ImprimirApellidos(apellidos, Ape2);
        System.out.println("El Apellido: " + Ape2 + " Se encuentra en la posicion: " + pos);
    }

    private static int ImprimirApellidos(List<String> apellidos, String Ape2) {
        int pos = -1;
        System.out.println("***************  Apellidos   *******************");
        for (int posicion = 0; posicion < apellidos.size(); posicion++) {
            String Ape = apellidos.get(posicion);
            System.out.println("Apellido: " + Ape);
            if (Ape.equals(Ape2)) {
                pos = posicion;
            }
        }
        return pos;
    }
}