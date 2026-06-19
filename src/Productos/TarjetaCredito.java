package Productos;

public class TarjetaCredito extends ProductosBancarios{

    public TarjetaCredito(String numeroProducto, String clienteID, Double saldo) {
        super(numeroProducto, clienteID, saldo);
    }
    private double LimiteCredito;

    public double getLimiteCredito() {
        return LimiteCredito;
    }

    public void setLimiteCredito(double limiteCredito) {
        LimiteCredito = limiteCredito;
    }

    @Override
    public String toString() {
        return "TarjetaCredito{" +
                "LimiteCredito=" + LimiteCredito +
                '}';
    }
}
