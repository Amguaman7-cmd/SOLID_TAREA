
package d_notificacion;

import java.util.Scanner;

/**
 *
 * @author ABRAHAM
 */
public class D_Notificacion {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Cliente cliente = new Cliente();
        Pedido pedido = new Pedido();

        int op;

        do {
            System.out.println("OPCIONES");
            System.out.println("1. INGRESAR CLIENTE");
            System.out.println("2. INGRESAR PEDIDO");
            System.out.println("3. PROCESAR PEDIDO POR EMAIL");
            System.out.println("4. PROCESAR PEDIDO POR SMS");
            System.out.println("5. PROCESAR PEDIDO POR WHATSAPP");
            System.out.println("6. MOSTRAR DATOS");
            System.out.println("7. SALIR");

            System.out.println("Ingrese opcion:");
            op = sc.nextInt();
            sc.nextLine();

            switch (op) {

                case 1:
                    System.out.println("INGRESE DATOS DEL CLIENTE");

                    System.out.println("NOMBRE:");
                    cliente.setNombre(sc.nextLine());

                    System.out.println("CORREO:");
                    cliente.setCorreo(sc.nextLine());

                    System.out.println("TELEFONO:");
                    cliente.setTelefono(sc.nextInt());
                    sc.nextLine();

                    System.out.println("Cliente ingresado correctamente.");
                    break;

                case 2:
                    
                    System.out.println("INGRESE DATOS DEL PEDIDO");

                    System.out.println("CODIGO DEL PEDIDO:");
                    pedido.setCodigoPedido(sc.nextLine());

                    pedido.setCliente(cliente);

                    System.out.println("TOTAL:");
                    double total = sc.nextDouble();
                    sc.nextLine();

                    try {
                        
                        pedido.setTotal(sc.nextInt());
                        sc.nextLine();
                        System.out.println("Pedido ingresado correctamente.");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }

                    break;

                case 3:
                    iNotification notificacionEmail = new NotEmail("Tienda Online");

                    ServicePedido servicioEmail = new ServicePedido(notificacionEmail);

                    servicioEmail.procesarPedido(pedido);
                    break;

                case 4:
                    iNotification notificacionSMS = new NotSMS("Tienda Online");

                    ServicePedido servicioSMS = new ServicePedido(notificacionSMS);

                    servicioSMS.procesarPedido(pedido);
                    break;

                case 5:
                    iNotification notificacionWhatsApp = new NotWhatsapp("Tienda Online");

                    ServicePedido servicioWhatsApp = new ServicePedido(notificacionWhatsApp);

                    servicioWhatsApp.procesarPedido(pedido);
                    break;

                case 6:
                    System.out.println("DATOS DEL CLIENTE");
                    cliente.mostrarDatos();

                    System.out.println("DATOS DEL PEDIDO");
                    pedido.mostrarDatos();
                    break;

                case 7:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opcion incorrecta.");
            }

        } while (op != 7);

        sc.close();
        
        
    }
    
}
