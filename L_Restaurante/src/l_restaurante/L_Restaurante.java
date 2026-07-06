
package l_restaurante;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author ABRAHAM
 */
public class L_Restaurante {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        ArrayList<Pedido> pedidos = new ArrayList<>();
        
        Pedido pedido = null;
        
        int op;
        
        do
        {
            System.out.println("OPCIONES");
            
            System.out.println("1. INGRESAR PEDIDO PARA MESA");
            System.out.println("2. INGRESAR PEDIDO PARA LLEVAR");
            System.out.println("3. INGRESAR PEDIDO ADOMICILIO");
            System.out.println("4. RESERVAR PEDIDO");
            System.out.println("5. MOSTRAR PEDIDOS");
            System.out.println("6. SALIR");
            
            System.out.println("INGREAR OPCION");
            
            op = sc.nextInt();
            sc.nextLine();
            
            switch(op)
            {
                case 1:
                    
                    pedido = new PedidoMesa() {};
                    
                    System.out.println("INGRESE NUMERO DE PEDIDO: ");
                    pedido.setNumPedido(sc.nextInt());
                    sc.nextLine();
                    
                    System.out.println("INGRESE CLIENTE: ");
                    pedido.setNombreCliente(sc.nextLine());
                    
                    System.out.println("INGRESAR PEDIDOS");
                    pedido.setSubTotal(sc.nextDouble());
                    sc.nextLine();
                    
                    pedidos.add(pedido);
                    
                    break;
                    
                case 2:
                    
                    pedido = new PedidoLlevar() {};
                    
                    System.out.println("INGRESE NUMERO DE PEDIDO: ");
                    pedido.setNumPedido(sc.nextInt());
                    sc.nextLine();
                    
                    System.out.println("INGRESE CLIENTE: ");
                    pedido.setNombreCliente(sc.nextLine());
                    
                    System.out.println("INGRESAR PEDIDOS");
                    pedido.setSubTotal(sc.nextDouble());
                    sc.nextLine();
                    
                    pedidos.add(pedido);
                    
                    break;
                    
                case 3:
                    
                    pedido = new PedidoDomicilio() {};
                    
                    System.out.println("INGRESE NUMERO DE PEDIDO: ");
                    pedido.setNumPedido(sc.nextInt());
                    sc.nextLine();
                    
                    System.out.println("INGRESE CLIENTE: ");
                    pedido.setNombreCliente(sc.nextLine());
                    
                    System.out.println("INGRESAR PEDIDOS");
                    pedido.setSubTotal(sc.nextDouble());
                    sc.nextLine();
                    
                    pedidos.add(pedido);
                    
                    break;
                    
                case 4:
                    
                    pedido = new TotalPedido() {};
                    
                    System.out.println("INGRESE NUMERO DE PEDIDO: ");
                    pedido.setNumPedido(sc.nextInt());
                    sc.nextLine();
                    
                    System.out.println("INGRESE CLIENTE: ");
                    pedido.setNombreCliente(sc.nextLine());
                    
                    System.out.println("INGRESAR PEDIDOS");
                    pedido.setSubTotal(sc.nextDouble());
                    sc.nextLine();
                    
                    pedidos.add(pedido);
                    
                    break;
                    
                case 5:
                    
                    for (Pedido p: pedidos)
                    {
                        p.mostrarDatos();
                    }
                    
                    break;
                    
                case 6:
                    
                    break;
                    
                default:
                    
                    System.out.println("OPCION INCORRECTA");
                    
            }
        
        }
        while(op!=6);
        
        
    }
    
}
