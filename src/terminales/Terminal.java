package terminales;

import interfaces.Llamada;

public class Terminal implements Llamada {
    protected String num;
    protected int tiempoLlamada = 0;

    public Terminal(String num) {
        this.num = num;
    }

    public String getNum() {
        return num;
    }

    public int getTiempoLlamada() {
        return tiempoLlamada;
    }

    @Override
    public void llama(Terminal t, int tiempo) {
        this.tiempoLlamada += tiempo;
        t.tiempoLlamada += tiempo;
    }

    @Override
    public String toString() {
        return String.format("Nº %s - %ds de conversación", num, tiempoLlamada);
    }

}
