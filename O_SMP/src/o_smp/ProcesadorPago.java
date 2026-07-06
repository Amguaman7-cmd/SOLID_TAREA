
package o_smp;

public class ProcesadorPago 
{
    public double procesar(Compra compra, iMetodoPago metodoPago)
    {
        return metodoPago.procesarPago(compra);
    }

}
