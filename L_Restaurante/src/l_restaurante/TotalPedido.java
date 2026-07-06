
package l_restaurante;

public class TotalPedido extends Pedido implements iGuardarDB{

    @Override
    public void mostrarDatos() {
        
        System.out.println("REPORTE");
        
        System.out.println("NUMERO DE PEDIDO " + numPedido);
        System.out.println("CLIENTE " + nombreCliente);
        //System.out.println("TOTAL PEDIDOS " + numPedido);
    }

    @Override
    public void guardarDB() {
        System.out.println("PEDIDO TOTALES");
    }

}
