

package s_libreria;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author ABRAHAM
 */
public class S_Libreria {

  
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        
        Libro libro = null;
        
        int op;
        
        ReporteLibro reporte = new ReporteLibro();
        
        ArrayList<Libro> libros = new ArrayList<>();
        
        
        do
        {
            System.out.println("OPCIONES DE LIBRERIA");
            
            System.out.println("1. REGISTAR LIBRO");
            System.out.println("2. MOSTRAR LIBROS");
            System.out.println("3. SALIR");
            
            System.out.println("INGRESAR OPCION");
            op= sc.nextInt();
            sc.nextLine();
            
            switch(op)
            {
                case 1:
                    
                    System.out.println("CUANTOS LIBROS DEASEA REGISTRAR");
                    System.out.println(" ");
                    
                    int cant = sc.nextInt();
                    sc.nextLine();
                    
                    for (int i=0; i<cant ;i++)
                    {
                        int contad = 1;
                        
                        libro = new Libro();
                    
                        System.out.println("INGRESE TITULO");
                        libro.setTitulo(sc.nextLine());
                        
                        System.out.println(" ");

                        System.out.println("INGRESE NOMBRE DEL AUTOR");
                        libro.setAutor(sc.nextLine());
                        
                        System.out.println(" ");

                        System.out.println("LIBROS EN STOCK");
                        libro.setStock(sc.nextInt());
                        sc.nextLine();
                        
                        System.out.println(" ");

                        System.out.println("PRECIO DE LIBRO");
                        libro.setPrecio(sc.nextDouble());
                        sc.nextLine();
                        
                        System.out.println(" ");
                        
                        contad++;
                        

                        libros.add(libro);
                    }
                    
                    System.out.println("LIBROS REGICTRADOS CORRECTAMENTE");
                    System.out.println(" ");
                   
                    break;
                    
                case 2:
                    
                    int cont = 1;
                    
                    for(Libro L: libros)
                    {
                        System.out.println(" ");
                        System.out.println("DATOS DEL LIBRO " + cont);
                        reporte.mostrarLibro(L);
                        cont++;
                    }
                    
                    break;
                    
                case 3:
                    
                    break;
                    
                default:
                    
                    System.out.println("OPCION INCORRECTA");
            }
        
        }
        while(op!=3);
        
        
    }
    
}
