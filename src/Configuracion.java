public class Configuracion {

    public static int leerPuerto(String texto) throws ConfiguracionException {
        try {
            int puerto = Integer.parseInt(texto);

            if (puerto < 1 || puerto > 65535) {
                // Fuera de rango, sin causa
                throw new ConfiguracionException("Puerto no válido: " + puerto + ". Debe estar entre 1 y 65535");
            }

            return puerto;

        } catch (NumberFormatException e) {
            // No es un entero, conservamos la excepción original como causa
            throw new ConfiguracionException("Puerto no válido: " + texto, e);
        }
    }
}