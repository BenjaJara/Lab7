public class Main {
    public static void main(String[] args) {
        Sismos gestor = new Sismos();

        System.out.println("--- PRUEBA 1: Ingreso de datos correctos ---");
        try {
            gestor.registrarSismo("Biobio", "Concepcion", 6.8f);
            gestor.registrarSismo("Ñuble", "Chillan", 5.5f);
        } catch (SismoInvalidoException e) {
            System.out.println(" Error: " + e.getMessage());
        }

        System.out.println("\n--- PRUEBA 2: Ingreso erroneo (Magnitud no es Float) ---");
        try {
            gestor.registrarSismo("Valparaiso", "Quintero", "Siete");
        } catch (SismoInvalidoException e) {
            System.out.println(" Excepcion capturada: " + e.getMessage());
        }

        System.out.println("\n--- PRUEBA 3: Ingreso erroneo (Región no es String) ---");
        try {
            gestor.registrarSismo(10, "Puerto Montt", 4.2f);
        } catch (SismoInvalidoException e) {
            System.out.println(" Excepcion capturada: " + e.getMessage());
        }

        gestor.mostrarSismos();
    }
}