
package s_libreria;

public class VentaLibro {
    
    public void vender(Libro libro)
    {
        if (libro.getStock() > 0)
        {
            libro.setStock(libro.getStock()-1);
            System.out.println("LIBRO VENDIDO CORRECTAMENTE");
            
            System.out.println("LIBROS EN STOCK: " + libro.getStock());
        }
        else
        {
            System.out.println("STOCK TERMINADO PARA: " + libro.getTitulo());
        }
    }    
    

}
