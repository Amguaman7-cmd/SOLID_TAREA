
package d_notificacion;

public class NotWhatsapp extends Notificacion{

    public NotWhatsapp() {
    }

    public NotWhatsapp(String empresa) {
        super(empresa);
    }

    @Override
    public void enviarMensaje(Mensaje mensaje) {
        
        System.out.println("ENVIANDO WHATSAPP A " + mensaje.getDestinatario());
        System.out.println("MENSAJE: " + mensaje.getContenido());
        
    }
}
