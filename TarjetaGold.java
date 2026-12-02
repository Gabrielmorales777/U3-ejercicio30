public class TarjetaGold extends TarjetaCredito {

    private static final double COMISION_INTERNACIONAL = 0.03;
    private static final double MARGEN_TOLERANCIA = 0.10;
    private static final int MILLAS_POR_CADA_MIL = 1;

    public TarjetaGold(String numero, String titular, double limiteCredito) {
        super(numero, titular, limiteCredito);
    }

    @Override
    protected boolean validarCompra(double totalConComision) {
        double maximoPermitido = getLimiteCredito() * (1 + MARGEN_TOLERANCIA);
        return totalConComision <= maximoPermitido - getSaldoUtilizado();
    }

    @Override
    protected double calcularComision(double monto, boolean internacional) {
        return internacional ? monto * COMISION_INTERNACIONAL : 0;
    }

    @Override
    protected void otorgarBeneficios(double monto) {
        int millas = (int) (monto / 1000) * MILLAS_POR_CADA_MIL;
        if (millas > 0) {
            sumarMillas(millas);
            System.out.println("  Millas ganadas: +" + millas + ".");
        }
    }
}