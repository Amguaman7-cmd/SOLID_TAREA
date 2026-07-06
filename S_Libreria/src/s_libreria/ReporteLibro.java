
package s_libreria;

public class ReporteLibro {
    
    public void mostrarLibro(Libro libro)
    {
        //System.out.println("DATOS DEL LIBRO");
        
        PrecioLibro precio = new PrecioLibro();
        
        System.out.println("TITULO: " + libro.getTitulo());
        System.out.println("AUTOR: " + libro.getAutor());
        System.out.println("PRECIO CON DESCUENTO: " + precio.conDescuento(libro));
   
    }

}
