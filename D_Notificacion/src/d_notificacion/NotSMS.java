
package d_notificacion;

public class NotSMS extends Notificacion{

    public NotSMS() {
    }

    public NotSMS(String empresa) {
        super(empresa);
    }

    @Override
    public void enviarMensaje(Mensaje mensaje) {
        
        System.out.println("ENVIANDO SMS A " + mensaje.getDestinatario());
        System.out.println("MENSAJE: " + mensaje.getContenido());
        
    }

}
