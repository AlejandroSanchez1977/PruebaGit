package Productos;

public class CuentaCorriente extends ProductosBancarios{
    private String numeroProducto;
    private String ClienteID;
    private Double saldo;
    private Double Limite;
    public CuentaCorriente(String numeroProducto, String clienteID, Double saldo, Double Limite) {
        super(numeroProducto, clienteID, saldo);
        this.numeroProducto = numeroProducto;
        this.ClienteID = clienteID;
        this.saldo = saldo;
        this.Limite = Limite * -1;
    }
    public void RetirarCC(double monto){
        double Total = this.saldo - monto;
        if(Limite > Total){
            System.out.println("Superaste el Sobregiro");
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

    public Double getLimite() {
        return Limite;
    }

    public void setLimite(Double limite) {
        Limite = limite;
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
    public String getClienteID() {
        return ClienteID;
    }

    @Override
    public void setClienteID(String clienteID) {
        ClienteID = clienteID;
    }

    @Override
    public String toString() {
        return "CuentaCorriente{" +
                "numeroProducto='" + numeroProducto + '\'' +
                ", ClienteID='" + ClienteID + '\'' +
                ", saldo=" + saldo +
                ", Limite=" + Limite +
                '}';
    }
}



