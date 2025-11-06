package cine;

public class Asiento {
    private final int fila;
    private final int columna;
    private boolean ocupado;
    private final String nombreAsiento;

    public Asiento(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
        this.ocupado = false;

        char letraFila = (char) ('A' + fila - 1);
        this.nombreAsiento = String.valueOf(letraFila) + columna;
    }

    public String getNombre() {
        return nombreAsiento;

    }

    public boolean estaOcupado() {
        return ocupado;

    }

    public void reservar() {
        this.ocupado = true;

    }

    public String getSimbolo() {
        return ocupado ? " X " : " O ";

    }
}
