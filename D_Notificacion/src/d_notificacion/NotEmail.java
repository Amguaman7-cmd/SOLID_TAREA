
package d_notificacion;

public class NotEmail extends Notificacion{

    public NotEmail() {
    }

    public NotEmail(String empresa) {
        super(empresa);
    }
    
    @Override
    public void enviarMensaje(Mensaje mensaje) {
        
        mostrarEmpresa();
        
        System.out.println("ENVIANDO CORREO ELECTRONICO A " + mensaje.getDestinatario());
        System.out.println("MENSAJE: " + mensaje.getContenido());
    }

  
}
