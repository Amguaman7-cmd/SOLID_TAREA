
package l_restaurante;

public class PedidoMesa extends Pedido implements iGuardarDB, iCalcularTotal{

    @Override
    public void mostrarDatos() {
        
        System.out.println("REPORTE");
        
        System.out.println("NUMERO DE PEDIDO " + numPedido);
        System.out.println("CLIENTE " + nombreCliente);
        System.out.println("VALOR TOTAL " + calcularTotal());
    }

    @Override
    public void guardarDB() {
        System.out.println("PEDIDO DE MESA ASIGANADO");
    }

    @Override
    public double calcularTotal() {
        return subTotal + (subTotal * 0.10);
    }

}
