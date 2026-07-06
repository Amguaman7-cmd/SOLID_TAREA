
package d_notificacion;

public class Mensaje {
    
    private String destinatario, contenido;

    public Mensaje() {
    }

    public Mensaje(String destinatario, String contenido) {
        this.destinatario = destinatario;
        this.contenido = contenido;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(String destinatario) {
        this.destinatario = destinatario;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }
}
