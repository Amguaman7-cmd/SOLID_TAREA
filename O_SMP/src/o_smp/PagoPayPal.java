
package o_smp;

public class PagoPayPal implements iMetodoPago{

    @Override
    public double procesarPago(Compra compra) {
        return compra.getMonto() + (compra.getMonto()*0.12);
    }

}
