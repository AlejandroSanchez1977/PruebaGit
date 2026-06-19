package Productos;

public class PlazoFijo extends ProductosBancarios{
    private String numeroProducto;
    private String ClienteID;
    private Double saldo;
    private int PlazoDia;
    private Double TasaInteres;
    private Double Importe;

    public PlazoFijo(String numeroProducto, String clienteID, Double saldo, int PlazoDia, Double TasaIntereses, Double Importe) {
        super(numeroProducto, clienteID, saldo);
        this.numeroProducto = numeroProducto;
        this.ClienteID = clienteID;
        this.saldo = saldo;
        this.PlazoDia=PlazoDia;
        this.TasaInteres=TasaIntereses;
        this.Importe=Importe;
    }
    public void SimularVencimiento(int PlazoDia, Double TasaIntereses, Double Importe){
        this.TasaInteres=TasaIntereses;
        this.PlazoDia=PlazoDia;
        this.Importe=Importe;
        Double Interes = Importe*TasaIntereses/100.0;
        Double Total = Importe+Interes;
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

    public int getPlazoDia() {
        return PlazoDia;
    }

    public void setPlazoDia(int plazoDia) {
        PlazoDia = plazoDia;
    }

    public Double getTasaInteres() {
        return TasaInteres;
    }

    public void setTasaInteres(Double tasaInteres) {
        TasaInteres = tasaInteres;
    }

    public Double getImporte() {
        return Importe;
    }

    public void setImporte(Double importe) {
        Importe = importe;
    }

    @Override
    public String toString() {
        return "PlazoFijo{" +
                "numeroProducto='" + numeroProducto + '\'' +
                ", ClienteID='" + ClienteID + '\'' +
                ", saldo=" + saldo +
                ", PlazoDia=" + PlazoDia +
                ", TasaInteres=" + TasaInteres +
                ", Importe=" + Importe +
                '}';
    }
}
