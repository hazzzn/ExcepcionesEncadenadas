public class MainConfiguracion {
    public static void main(String[] args) {
        probar("8080");
        probar("abc");
        probar("70000");
    }

    public static void probar(String texto) {
        try {
            int puerto = Configuracion.leerPuerto(texto);
            System.out.println("Texto '" + texto + "' -> Devuelve " + puerto);
        } catch (ConfiguracionException e) {
            System.out.println("Texto '" + texto + "' -> Excepción: " + e.getMessage());
            System.out.println("  Causa con getCause(): " + e.getCause());
            if (e.getCause() != null) {
                System.out.println("  Tipo de la causa: " + e.getCause().getClass().getSimpleName());
            } else {
                System.out.println("  No tiene causa (es null)");
            }
        }
        System.out.println("---");
    }
}