package terminales;

import interfaces.Tarifada;

public class Movil extends Terminal implements Tarifada {

    protected int tiempoLlamadaTarifada;
    protected Tarifa tarifa;

    public Movil(String num, Tarifa tarifa) {
        super(num);
        this.tarifa = tarifa;
    }

    @Override
    public void llama(Terminal t, int tiempo) {
        this.tiempoLlamadaTarifada += tiempo;
        this.tiempoLlamada += tiempo;
        t.tiempoLlamada += tiempo;
    }

    @Override
    public String toString() {
        return String.format("Nº %s - %ds de conversación - tarificados %.2f euros", num, tiempoLlamada,
                costoLlamada(tiempoLlamadaTarifada, tarifa));
    }

    @Override
    public double costoLlamada(int tiempo, Tarifa t) {
        return tiempo / 60.0 * t.precio;
    }

}
