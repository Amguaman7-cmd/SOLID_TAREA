
package o_smp;

public class Compra {
    
    private String cliente, producto;
    private double monto;

    public Compra() {
    }

    public Compra(String cliente, String producto, double monto) {
        this.cliente = cliente;
        this.producto = producto;
        this.monto = monto;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }
    
    

}
