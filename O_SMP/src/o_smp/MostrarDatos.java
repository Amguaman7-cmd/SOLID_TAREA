
package o_smp;

public class MostrarDatos {
    
    private iMetodoPago metodoPago;

    public MostrarDatos() {
    }

    public MostrarDatos(iMetodoPago metodoPago) {
        this.metodoPago = metodoPago;
    }
    
    public void reporte(Compra compra, iMetodoPago metodoPago)
    {
        ProcesadorPago procesar = new ProcesadorPago();
        
        System.out.println("CLIENTE" + compra.getCliente());
        System.out.println("PRODUCTO" + compra.getProducto());
        System.out.println("MONTO SIN RECARGO" + compra.getMonto());
        System.out.println("MONTO TOTAL" + procesar.procesar(compra, metodoPago));
    }

}
