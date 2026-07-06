
package d_notificacion;

public abstract class Notificacion implements iNotification{
    
    protected String empresa;
    

    public Notificacion() {
    }

    public Notificacion(String empresa) {
        this.empresa = empresa;
    }

    /**
     *
     */
    public void mostrarEmpresa()
    {
        System.out.println("EMPRESA: " + empresa);
    }

    @Override
    public abstract void enviarMensaje(Mensaje mensaje);
    
}
