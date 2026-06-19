package Productos;

public class CuentaBancaria extends ProductosBancarios{
    private String numeroProducto;
    private String ClienteID;
    private Double saldo;



    public CuentaBancaria(String numeroProducto, String clienteID, Double saldo) {
        super(numeroProducto, clienteID, saldo);
        this.numeroProducto = numeroProducto;
        this.ClienteID = clienteID;
        this.saldo = saldo;
    }
    public void Depositar(double monto){
        this.saldo += monto;
    }
    public void Retirar(double monto){

        if(monto > this.saldo){
            System.out.println("Saldo Insufuciente");
        }else {
            this.saldo -= monto;
        }
    }

    @Override
    public String getNumeroProducto() {
        return numeroProducto;
    }

    @Override
    public void setNumeroProducto(String numeroProducto) {
        this.numeroProducto = numeroProducto;
    }

    @Override
    public String getClienteID() {
        return ClienteID;
    }

    @Override
    public void setClienteID(String clienteID) {
        ClienteID = clienteID;
    }

    @Override
    public Double getSaldo() {
        return saldo;
    }

    @Override
    public void setSaldo(Double saldo) {
        this.saldo = saldo;
    }

    @Override
    public String toString() {
        return "CuentaBancaria{" +
                "numeroProducto='" + numeroProducto + '\'' +
                ", ClienteID='" + ClienteID + '\'' +
                ", saldo=" + saldo +
                '}';
    }
}
