
package o_smp;

public class PagoTarjetaCredito implements iMetodoPago{

    @Override
    public double procesarPago(Compra compra) {
        return compra.getMonto() + (compra.getMonto()*0.17);
    }

}
