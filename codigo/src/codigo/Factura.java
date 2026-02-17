
package codigo;

public class Factura {

    private final String numeroFactura;
    private Cliente cliente;
    private Producto[] productos;

    public Factura(String numeroFactura, Cliente cliente) {
        this.numeroFactura = numeroFactura;
        this.cliente = cliente;
        this.productos = new Producto[4];
    }

    public String getNumeroFactura() {
        return numeroFactura;
    }

    public boolean agregaProducto(Producto producto) {
        for (int i = 0; i < productos.length; i++) {
            if (productos[i] == null) {
                productos[i] = producto;
                return true;
            }
        }
        return false;
    }

    public boolean eliminaProducto(int posicion) {
        if (posicion >= 0 && posicion < productos.length) {
            productos[posicion] = null;
            return true;
        }
        return false;
    }

    public void muestraInformacion() {

        System.out.println("Numero factura: " + numeroFactura);
        System.out.println(cliente.muestraInformacion());

        double totalFactura = 0;

        for (Producto p : productos) {
            if (p != null) {
                System.out.println(p.muestraInformacion());
                totalFactura += p.calculaPrecioTotal();
            }
        }

        System.out.println("Total factura: " + totalFactura);
    }
}