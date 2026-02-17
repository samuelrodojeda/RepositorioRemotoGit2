
package codigo;

public class Producto {
    
    private String nombre;
    private double precioUnitario;
    private double cantidad;

    public Producto(String nombre, double precioUnitario, double cantidad) {
        this.nombre = nombre;
        this.precioUnitario = precioUnitario;
        this.cantidad = cantidad;
    }

    public Producto(String nombre, double precioUnitario) {
        this.nombre = nombre;
        this.precioUnitario = precioUnitario;
    }
    
    public boolean setCantidad(double cantidad){
        if(cantidad >= 0){
            return true;
        }
        return false;
    }
       
    public double calculaPrecioTotal(){
        return precioUnitario * cantidad;
    }
    
    public String muestraInformacion(){
        return "Nombre: "+this.nombre+" | Precio unitario: "+precioUnitario+" | Cantidad: "+this.cantidad+" | Total: "+calculaPrecioTotal();
    }
    
}
