package Productos;

public class CajaAhorro extends CuentaBancaria{

    public CajaAhorro(String numeroProducto, String clienteID, Double saldo) {
        super(numeroProducto, clienteID, saldo);
    }

    @Override
    public String toString() {
        return "CajaAhorro{" +
                "numeroProducto='" + getNumeroProducto() + '\'' +
                ", clienteID='" + getClienteID() + '\'' +
                ", saldo=" + getSaldo() +
                '}';
    }
}
