public class App {
    public static void main(String[] args) throws Exception {
        double base = 0;
        double exponenteMax = 0;
        boolean correcto = false;
        while (!correcto) {
            try {
                base = Double.parseDouble(System.console().readLine("Introduzca la base: "));
                exponenteMax = Double.parseDouble(System.console().readLine("Introduzca el exponente máximo: "));
                correcto = true;
            } catch (NumberFormatException ex) {
                System.out.println("Introduzca un número válido");
            } catch (Exception e) {
                System.out.println("Ha ocurrido un error inesperado");
            }
        }
        int exponente = 1;
        double baseOrig = base;
        do {
            if (exponente == 1) {
                base = 1;
            }
            System.out.printf("""
                              %.0f^%d = %.0f
                              """, baseOrig, exponente, (base *= baseOrig));
            exponente++;
        } while (exponente <= exponenteMax);

    }
}
