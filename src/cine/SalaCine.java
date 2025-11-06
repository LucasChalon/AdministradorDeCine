package cine;

import java.util.HashMap;
import java.util.Map;

public class SalaCine {

    private final int NUM_FILAS;
    private final int NUM_COLUMNAS;
    private final int CAPACIDAD_MAXIMA;

    private Map<String, Asiento> asientos; //clave ej: A1
    private int asientosVendidos;

    public SalaCine(int filas, int columnas) {
        this.NUM_FILAS = filas;
        this.NUM_COLUMNAS = columnas;
        this.CAPACIDAD_MAXIMA = filas * columnas;
        this.asientos = new HashMap<>();
        this.asientosVendidos = 0;
        inicializarAsientos();

    }

    private void inicializarAsientos() {
        //creo y recorro cada asiento
        for (int f = 1; f <= NUM_FILAS; f++) {
            for (int c = 1; c <= NUM_COLUMNAS; c++) {
                Asiento asiento = new Asiento(f, c);
                asientos.put(asiento.getNombre(), asiento);

            }
        }
        System.out.println("Sala inicializada: " + NUM_FILAS + " filas x " + NUM_COLUMNAS + " columnas. Capacidad: " + CAPACIDAD_MAXIMA);
    }

    public void mostrarMapaAsientos() {
        System.out.println("\n ===== MAPA DE ASIENTPS (O= Libre, X= Ocupado) =====");

        System.out.println("");

        for (int c = 1; c <= NUM_COLUMNAS; c++) {
            System.out.printf("%4d", c);
        }
        System.out.println();

        for (int f = 1; f <= NUM_FILAS; f++) {

            char letraFila = (char) ('A' + f - 1);
            System.out.print(letraFila + " |");

            for (int c = 1; c <= NUM_COLUMNAS; c++) {
                String nombreAsiento = String.valueOf(letraFila) + c;
                Asiento asiento = asientos.get(nombreAsiento);
                System.out.printf("%4s", asiento.getSimbolo());

            }
            System.out.println("|");
        }
        System.out.println(" =========================================");
    }


    public void reservarAsiento(String nombreAsiento)
        throws AsientoOcupadoException, IllegalArgumentException, IllegalStateException {

            Asiento asiento = asientos.get(nombreAsiento);
            //ASIENTO VALIDO
            if (asiento == null){
                String rangoValido = (char) ('A' + NUM_FILAS - 1) + "" + NUM_COLUMNAS;
                throw new IllegalArgumentException("El asiento  " + nombreAsiento + " no es valido " + rangoValido + ")");
            }
            // CAPACIDAD
            if (asientosVendidos >= CAPACIDAD_MAXIMA){
                throw new IllegalStateException("La sala ya se encuentra llena. Capacidad total: " + CAPACIDAD_MAXIMA);

            }
            //ASIENTO OCUPADOS
            if (asiento.estaOcupado()){
                throw new AsientoOcupadoException("El asiento " + nombreAsiento + " ya se encuentra ocupado, elija otro");

            }

            asiento.reservar();
            asientosVendidos++;
            System.out.println(" Asiento " + nombreAsiento + " reservado exitosamente");
            System.out.println(" VENDIDOS: " + asientosVendidos);

        }


}
