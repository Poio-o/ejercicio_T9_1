package interfaces;

import terminales.Tarifa;

public interface Tarifada {
    public double costoLlamada(int tiempo, Tarifa t);
}
