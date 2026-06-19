import Productos.CajaAhorro;
import Productos.CuentaBancaria;
import Productos.CuentaCorriente;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    CajaAhorro CA = new CajaAhorro("1","100",5000.0 );
    System.out.println(CA.toString());
    CA.Retirar(1000.0);
    System.out.println(CA.toString());
    CA.Retirar(6000.0);
    System.out.println(CA.toString());
    CuentaCorriente Sobregiro = new CuentaCorriente("2","100",1000.0,2000.0);
    System.out.println(Sobregiro.toString());
    Sobregiro.RetirarCC(2600.);
    System.out.println(Sobregiro.toString());
    Sobregiro.RetirarCC(1000.0);
    System.out.println(Sobregiro.toString());
}
