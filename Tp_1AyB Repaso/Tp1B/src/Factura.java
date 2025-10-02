public class Factura {
    private String fecha;
    private long nroFactura;
    private String razonSocial; //(Cliente)
    private long cuitCliente; //(Cliente)
    private String tipoPago;
    private double montoTotalItems;
    private double recargo;
    private double montoFinal;
    private String [][] itemsFactura;

    public Factura() {
    }

    public Factura(String fecha, long nroFactura, String razonSocial, long cuitCliente, String tipoPago, double montoTotalItems, double recargo, double montoFinal) {
        this.fecha = fecha;
        this.nroFactura = nroFactura;
        this.razonSocial = razonSocial;
        this.cuitCliente = cuitCliente;
        this.tipoPago = tipoPago;
        this.montoTotalItems = montoTotalItems;
        this.recargo = recargo;
        this.montoFinal = montoFinal;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public long getNroFactura() {
        return nroFactura;
    }

    public void setNroFactura(long nroFactura) {
        this.nroFactura = nroFactura;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public long getCuitCliente() {
        return cuitCliente;
    }

    public void setCuitCliente(long cuitCliente) {
        this.cuitCliente = cuitCliente;
    }

    public String getTipoPago() {
        return tipoPago;
    }

    public void setTipoPago(String tipoPago) {
        this.tipoPago = tipoPago;
    }

    public double getMontoTotalItems() {
        return montoTotalItems;
    }

    public void setMontoTotalItems(double montoTotalItems) {
        this.montoTotalItems = montoTotalItems;
    }

    public double getRecargo() {
        return recargo;
    }

    public void setRecargo(double recargo) {
        this.recargo = recargo;
    }

    public double getMontoFinal() {
        return montoFinal;
    }

    public void setMontoFinal(double montoFinal) {
        this.montoFinal = montoFinal;
    }

    public void asignarTamanio(int cantidad){
        this.itemsFactura = new String[cantidad][5];
    }

    public void addItemFactura(String[] item){
        for(int i=0;i<this.itemsFactura.length;i++){
            this.itemsFactura[i]=item;
        }
    }
}
