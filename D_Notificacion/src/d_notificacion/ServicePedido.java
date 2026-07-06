
package d_notificacion;

public class ServicePedido{
    
    private iNotification notificacion;

    public ServicePedido() {
    }
    
    public ServicePedido(iNotification notificacion) {
        this.notificacion = notificacion;
    }

    public void procesarPedido(Pedido pedido) {
        System.out.println("--------------------------------");
        System.out.println("PROCESANDO PEDIDO");
        pedido.mostrarDatos();

        String destinatario = obtenerDestinatario(pedido);
        String contenido = "Su pedido " + pedido.getCodigoPedido()
                + " fue procesado correctamente.";

        Mensaje mensaje = new Mensaje(destinatario, contenido);

        notificacion.enviarMensaje(mensaje);
    }

    private String obtenerDestinatario(Pedido pedido) 
    {
        if (notificacion instanceof NotEmail) 
        {
            return pedido.getCliente().getCorreo();
        } 
        else 
        {
            return "NOT";
        }
    }
}