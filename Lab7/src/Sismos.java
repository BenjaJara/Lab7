import java.util.ArrayList;

public class Sismos {
    private ArrayList<Sismo> listaSismos;

    public Sismos() {
        this.listaSismos = new ArrayList<>();
    }

    public void registrarSismo(Object region, Object epicentro, Object magnitud) throws SismoInvalidoException {

        if (!(region instanceof String)) {
            throw new SismoInvalidoException("La Region ingresada no es valida. Debe ser de tipo String.");
        }
        if (!(epicentro instanceof String)) {
            throw new SismoInvalidoException("El Epicentro ingresado no es valido. Debe ser de tipo String.");
        }

        if (!(magnitud instanceof Float)) {
            throw new SismoInvalidoException("La Magnitud ingresada no es valida. Debe ser de tipo Float.");
        }

        Sismo nuevoSismo = new Sismo((String) region, (String) epicentro, (Float) magnitud);
        listaSismos.add(nuevoSismo);
        System.out.println("Sismo registrado exitosamente: " + nuevoSismo);
    }

    public void mostrarSismos() {
        System.out.println("\n--- Lista de Sismos Registrados ---");
        for (Sismo s : listaSismos) {
            System.out.println(s);
        }
    }
}