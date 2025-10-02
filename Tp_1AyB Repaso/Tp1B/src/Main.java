import java.util.Scanner;

public class Main {
    private static final Scanner sc=new Scanner(System.in);
    public static void main(String[] args) {
        Factura factura=new Factura();
        CalculoFactura calculoFactura = new CalculoFactura();
        System.out.println("Ingrese la fecha de la factura:");
        String fecha = sc.nextLine();
        factura.setFecha(fecha);
        System.out.println("Ingrese el nro de la factura:");
        long nroFactura = Long.parseLong(sc.nextLine());
        factura.setNroFactura(nroFactura);
        System.out.println("Ingrese la razón social:");
        String razonSocial = sc.nextLine();
        factura.setRazonSocial(razonSocial);
        System.out.println("Ingrese el cuit:");
        long cuit = Long.parseLong(sc.nextLine());
        factura.setCuitCliente(cuit);
        String tipoPago;
        while (true){
            System.out.println("Ingrese el tipo de pago: C - TC - TD");
            tipoPago = sc.nextLine().toUpperCase();
            if(tipoPago.equals("C") || tipoPago.equals("TC") || tipoPago.equals("TD")){
                factura.setTipoPago(tipoPago);
                break;
            }else {
                System.out.println("Opción incorrecta. Intente de nuevo...");
            }
        }
        int cantidad;
        while (true) {
            System.out.println("Ingrese la cantidad de articulos a facturar:");
            cantidad = Integer.parseInt(sc.nextLine());
            if(cantidad<1) {
                System.out.println("La cantidad debe ser mayor a 0. Intente de nuevo...");
            }else {
                break;
            }
        }
        factura.asignarTamanio(cantidad);
        facturar(calculoFactura, factura);
    }

    public static void facturar(CalculoFactura calculoFactura, Factura factura){
        System.out.println("---- Artículos a facturar ----");
        System.out.println("Ingrese el código del artículo:");
        String codigoArt = sc.nextLine();
        String[] item=calculoFactura.buscarArticulo(codigoArt);
        if(item[0].isEmpty())){
            factura.addItemFactura(item);
        }


    }
}