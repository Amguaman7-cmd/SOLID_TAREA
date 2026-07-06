
package d_notificacion;

public class Pedido {
    
    private String codigoPedido;
    private Cliente cliente;
    private double total;

    public Pedido() {
    }

    public Pedido(String codigoPedido, Cliente cliente, double total) {
        this.codigoPedido = codigoPedido;
        this.cliente = cliente;
        this.total = total;
    }

    public String getCodigoPedido() {
        return codigoPedido;
    }

    public void setCodigoPedido(String codigoPedido) {
        this.codigoPedido = codigoPedido;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(int total) {
        if(total<=0)
        {
            throw new IllegalArgumentException("EL PEDIDO DEBE SER MAYOR A 0.");
        }
        this.total = total;
    }
    
    public void mostrarDatos() {
        System.out.println("Codigo: " + codigoPedido);

        if (cliente != null) {
            System.out.println("Cliente: " + cliente.getNombre());
        }

        System.out.println("Total: $" + total);
    }
    
}
