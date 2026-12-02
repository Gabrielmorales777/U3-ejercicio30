import java.util.Locale;

public class TarjetaCredito {

    private static final double COMISION_INTERNACIONAL_BASE = 0.05;

    private final String numero;
    private final String titular;
    private final double limiteCredito;
    private double saldoUtilizado;
    private int millasAcumuladas;

    public TarjetaCredito(String numero, String titular, double limiteCredito) {
        if (numero == null || numero.trim().isEmpty()) {
            throw new IllegalArgumentException("El número de tarjeta no puede estar vacío.");
        }
        if (titular == null || titular.trim().isEmpty()) {
            throw new IllegalArgumentException("El titular no puede estar vacío.");
        }
        if (Double.isNaN(limiteCredito) || Double.isInfinite(limiteCredito) || limiteCredito <= 0) {
            throw new IllegalArgumentException("El límite de crédito debe ser un número mayor a 0.");
        }
        this.numero = numero;
        this.titular = titular;
        this.limiteCredito = limiteCredito;
        this.saldoUtilizado = 0.0;
        this.millasAcumuladas = 0;
    }

    public String getNumero() {
        return numero;
    }

    public String getTitular() {
        return titular;
    }

    public double getLimiteCredito() {
        return limiteCredito;
    }

    public double getSaldoUtilizado() {
        return saldoUtilizado;
    }

    public double getCreditoDisponible() {
        return Math.max(0, limiteCredito - saldoUtilizado);
    }

    public int getMillasAcumuladas() {
        return millasAcumuladas;
    }

    public boolean tieneSeguroViaje() {
        return false;
    }

    public boolean realizarCompra(double monto) {
        return realizarCompra(monto, false);
    }

    public boolean realizarCompra(double monto, boolean internacional) {
        if (Double.isNaN(monto) || Double.isInfinite(monto) || monto <= 0) {
            System.out.println(prefijo() + "Compra rechazada: el monto debe ser un número mayor a 0 (se ingresó "
                    + monto + ").");
            return false;
        }
        double comision = calcularComision(monto, internacional);
        double total = monto + comision;
        if (!validarCompra(total)) {
            System.out.println(prefijo() + "Compra rechazada: el total de $" + formato(total)
                    + " supera el crédito permitido.");
            return false;
        }
        saldoUtilizado += total;
        System.out.println(prefijo() + "Compra aprobada: $" + formato(monto) + " + comisión $" + formato(comision)
                + " = $" + formato(total) + ". Saldo utilizado: $" + formato(saldoUtilizado) + ".");
        otorgarBeneficios(monto);
        return true;
    }

    protected boolean validarCompra(double totalConComision) {
        return totalConComision <= limiteCredito - saldoUtilizado;
    }

    protected double calcularComision(double monto, boolean internacional) {
        return internacional ? monto * COMISION_INTERNACIONAL_BASE : 0;
    }

    protected void otorgarBeneficios(double monto) {
    }

    protected void sumarMillas(int millas) {
        millasAcumuladas += millas;
    }

    public String obtenerEstadoCuenta() {
        return "=== Estado de cuenta: " + getClass().getSimpleName() + " ===\n"
                + "Número:           " + numero + "\n"
                + "Titular:          " + titular + "\n"
                + "Límite:           $" + formato(limiteCredito) + "\n"
                + "Saldo utilizado:  $" + formato(saldoUtilizado) + "\n"
                + "Disponible:       $" + formato(getCreditoDisponible()) + "\n"
                + "Millas:           " + millasAcumuladas + "\n"
                + "Seguro de viaje:  " + (tieneSeguroViaje() ? "Incluido" : "No incluido");
    }

    private String prefijo() {
        return "[" + getClass().getSimpleName() + "] ";
    }

    private static String formato(double valor) {
        return String.format(Locale.US, "%.2f", valor);
    }
}