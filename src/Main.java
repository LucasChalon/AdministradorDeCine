import cine.SalaCine;
import cine.AsientoOcupadoException;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        SalaCine sala = new SalaCine(6, 15);
        Scanner scanner = new Scanner(System.in);
        String entrada;

        System.out.println("\n === ADMINISTRADOR DE RESERVAS DE CINE ===");

        while (true) {
            sala.mostrarMapaAsientos();

            System.out.println("Ingrese el asiento que desea reservar (ej: A1, B5, C15) o 'SALIR': ");
            entrada = scanner.nextLine().toUpperCase();

            if (entrada.equals("SALIR")) {
                break;

            }

            try {
                sala.reservarAsiento(entrada);

            } catch (AsientoOcupadoException e) {
                System.err.println("❌ FALLO LA RESERVA (ocupado):" + e.getMessage());

            } catch (IllegalArgumentException e) {
                System.err.println("❌ FALLO LA RESERVA (asiento invalido): " + e.getMessage());

            } catch (IllegalStateException e) {
                System.err.println("❌ FALLO LA RESERVA (sala llena): " + e.getMessage());
                break;

            } catch (Exception e) {
                System.err.println("❌ ERROR DESCONOCIDO: " + e.getMessage());
            }

        }
        scanner.close();
        System.out.println("\n === RESERVA FINALIZADA. === ");
        sala.mostrarMapaAsientos();
    }
}