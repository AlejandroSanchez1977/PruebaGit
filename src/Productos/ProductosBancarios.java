package Productos;

public class ProductosBancarios {
    private String numeroProducto;
    private String ClienteID;
    private Double Saldo;

    public ProductosBancarios(String numeroProducto, String clienteID, Double saldo) {
        this.numeroProducto = numeroProducto;
        ClienteID = clienteID;
        Saldo = saldo;
    }

    public String getNumeroProducto() {
        return numeroProducto;
    }

    public void setNumeroProducto(String numeroProducto) {
        this.numeroProducto = numeroProducto;
    }

    public String getClienteID() {
        return ClienteID;
    }

    public void setClienteID(String clienteID) {
        ClienteID = clienteID;
    }

    public Double getSaldo() {
        return Saldo;
    }

    public void setSaldo(Double saldo) {
        Saldo = saldo;
    }

    @Override
    public String toString() {
        return "ProductosBancarios{" +
                "numeroProducto='" + numeroProducto + '\'' +
                ", ClienteID='" + ClienteID + '\'' +
                ", Saldo=" + Saldo +
                '}';
    }
}
