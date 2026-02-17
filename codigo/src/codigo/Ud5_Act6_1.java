package codigo;

public class Ud5_Act6_1 {

    public static void main(String[] args) {
        // TODO code application logic here
        
        Cliente cliente = new Cliente("Juan Perez", "Calle Mayor 10");
        Factura factura = new Factura("F-001", cliente);
        Producto p1 = new Producto("Teclado", 25.5, 2);
        Producto p2 = new Producto("Raton", 15.0);
        p2.setCantidad(3);

        Producto p3 = new Producto("Monitor", 200, 1);

        factura.agregaProducto(p1);
        factura.agregaProducto(p2);
        factura.agregaProducto(p3);
        
        factura.muestraInformacion();
        factura.eliminaProducto(1);
        System.out.println();
        factura.muestraInformacion();
    }
}