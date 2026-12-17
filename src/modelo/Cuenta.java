package modelo;

public abstract class Cuenta implements Transferible {
    private final int numero;
    private final Cliente titular;
    protected double saldo;
    private double comisionesCobradas;
    private int cantidadExtracciones;

    public Cuenta(int numero, Cliente titular) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = 0;
        this.comisionesCobradas = 0;
        this.cantidadExtracciones = 0;
    }

    public int getNumero() {
        return numero;
    }

    public Cliente getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public double getComisionesCobradas() {
        return comisionesCobradas;
    }

    public int getCantidadExtracciones() {
        return cantidadExtracciones;
    }

    public boolean depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            return true;
        } else {
            System.out.println("Operación rechazada: el monto debe ser mayor a 0");
            return false;
        }
    }

    public boolean extraccion(double valor) {
        if (valor > 0) {
            double comision = calcularComisiones(valor);
            double total = valor + comision;
            if (!puedeExtraer(total)) {
                System.out.println(mensajeRechazo());
                return false;
            } else {
                saldo -= total;
                comisionesCobradas += comision;
                cantidadExtracciones++;
                System.out.printf("OK. Comisión: %.2f. Saldo: %.2f%n", comision, saldo);
                return true;
            }
        } else {
            System.out.println("Operación rechazada: el monto debe ser mayor a 0");
            return false;
        }
    }

    protected abstract double calcularComisiones(double monto);

    protected abstract boolean puedeExtraer(double total);

    protected abstract String mensajeRechazo();

    public abstract String getTipo();

    @Override
    public String toString() {
        return String.format("%d | %s | %s %s | Saldo: %.2f",
                numero, getTipo(), titular.getNombre(), titular.getApellido(), saldo);
    }
}

