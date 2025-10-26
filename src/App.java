public class App {
    public static void main(String[] args) throws Exception {
        int numEntero = 0;
        int numBase = 1;
        boolean correcto = false;
        while (!correcto) {
            try {
                numEntero = Integer.parseInt(System.console().readLine("Introduzca un número entero mayor que 1: "));
                if (numEntero < 0) {
                    System.out.println("Introduze un número positivo.");
                } else if (numEntero <= 1) {
                    System.out.println("Introduce un número mayor que 1.");
                } else
                    correcto = true;
            } catch (NumberFormatException ex) {
                System.out.println("Introduzcaun número.");
            } catch (Exception e) {
                System.out.println("Ha ocurrido un error inesperado.");
            }
        }
        int n = 3;
        int suma = 0;
        int contador = 0;
        while (n < numEntero) {
            System.out.print(n + " ");
            suma += n;
            n += 3;
            contador++;
        }
        System.out.println(
                "Desde " + numBase + " hasta " + numEntero + " hay " + contador + " múltiplos de 3 y suman " + suma);

    }
}
