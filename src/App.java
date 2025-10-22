public class App {
    public static void main(String[] args) throws Exception {
        int base = 0;
        int exponenteMax = 0;
        boolean correcto = false;
        while (!correcto) {
            try {
                base = Integer.parseInt(System.console().readLine("Introduzca la base: "));
                exponenteMax = Integer.parseInt(System.console().readLine("Introduzca el exponente máximo: "));
                correcto = true;
            } catch (NumberFormatException ex) {
                System.out.println("Introduzca un número válido");
            } catch (Exception e) {
                System.out.println("Ha ocurrido un error inesperado");
            }
        }
        int exponente = 1;
        int baseOrig = base;
        do {
            if (exponente == 1) {
                base = 1;
            }
            System.out.printf("%d" + "^" + "%d = %d\n", baseOrig, exponente, (base *= baseOrig));
            exponente++;
        } while (exponente <= exponenteMax);

    }
}
