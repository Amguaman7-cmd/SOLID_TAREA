
package s_libreria;

public class PrecioLibro {
    
    public double normal(Libro libro)
    {
        return libro.getPrecio();
    }
    
    public double conDescuento(Libro libro)
    {
        return libro.getPrecio() - (libro.getPrecio() * 0.20);
    }

}
