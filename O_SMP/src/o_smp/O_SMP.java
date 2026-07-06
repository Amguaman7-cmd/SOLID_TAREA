
package o_smp;

import java.util.Scanner;

/**
 *
 * @author ABRAHAM
 
 * SPM -> SISTEMAS DE MEDOTOS DE PADO
 */
public class O_SMP {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        Compra compra = null;
        iMetodoPago metodoPago = null;
        
        int op, opTP;
        
        do
        {
            System.out.println("OPCIONES");
            
            System.out.println("1. INGRESAR CLIENTE");
            System.out.println("2. MOSTRAR DATOS");
            System.out.println("3. SALIR");
            
            System.out.println("ELEGIR OPCION");
            op = sc.nextInt();
            sc.nextLine();
            
            switch(op)
            {
                case 1:
                    
                    compra = new Compra();
                    
                    System.out.println("INGRESE CLIENTE");
                    compra.setCliente(sc.nextLine());
                    System.out.println("INGRESE PRODUCTO");
                    compra.setProducto(sc.nextLine());
                    System.out.println("INGRESE MONTO");
                    compra.setMonto(sc.nextDouble());
                    sc.nextLine();
                   
                    System.out.println("TIPO DE PAGO");
                    System.out.println("1. TARJETA DE CREDITO");
                    System.out.println("2. PAYPAL");
                    System.out.println("3. SALIR");
                    
                    System.out.println("ELIJA TIPO DE PAGO");
                    opTP = sc.nextInt();
                    sc.nextLine();
                    
                    switch(opTP)
                    {
                        case 1:
                            
                            metodoPago = new PagoTarjetaCredito();
                            
                            break;
                            
                        case 2:
                            
                            metodoPago = new PagoPayPal();
                            
                            break;
                            
                        case 3:
                            
                            break;
                            
                        default:
                            
                            System.out.println("TIPO DE PAGO INVALIDO");
                    }
                    
                    
                    break;
                    
                case 2:
                    
                    if(compra != null && metodoPago != null)
                    {
                        MostrarDatos mostrar = new MostrarDatos();
                        mostrar.reporte(compra, metodoPago);
                    }
                    else
                    {
                        System.out.println("NO EXISTE COMPRA");
                        System.out.println("COMPRE UN PRODUCTO");
                    }
                    
                    break;
                    
                case 3:
                    
                    System.out.println("SALIENDO...");
                    
                    break;
                    
                default:
                    
                    System.out.println("OPCION INCORRECTA");
            
            }
        
        }
        while(op!=3);
        
    }
    
}
