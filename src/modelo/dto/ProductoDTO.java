package modelo.dto;

public class ProductoDTO {

	
	private String nombreProducto;
    private double valorUnitario;
    private int    cantidad;
    private double descuentoPorcentaje;
    private double totalSinDescuento;
    private double totalConDescuento;
    private String mensajeDescuento;

    public ProductoDTO() {}
    
    public ProductoDTO(String nombreProducto, double precioUnitario, int cantidad, double descuentoPorcentaje, double totalSinDescuento, double totalConDescuento, String mensajeDescuento) {

        this.nombreProducto = nombreProducto;
        this.valorUnitario = precioUnitario;
        this.cantidad = cantidad;
        this.descuentoPorcentaje = descuentoPorcentaje;
        this.totalSinDescuento = totalSinDescuento;
        this.totalConDescuento = totalConDescuento;
        this.mensajeDescuento = mensajeDescuento;
        

    }

    public String getNombreProducto()         
    { return nombreProducto; }
    
    public void   setNombreProducto(String v)   
    { this.nombreProducto = v; }

    public double getValorUnitario()       
    { return valorUnitario; }
    
    public void   setValorUnitario(double v)  
    { this.valorUnitario = v; }

    public int    getCantidad()               
    { return cantidad; }
    
    public void   setCantidad(int v)           
    { this.cantidad = v; }

    public double getDescuentoPorcentaje()     
    { return descuentoPorcentaje; }
    
    public void   setDescuentoPorcentaje(double v)
    { this.descuentoPorcentaje = v; }

    public double getTotalSinDescuento()        
    { return totalSinDescuento; }
    
    public void   setTotalSinDescuento(double v) 
    { this.totalSinDescuento = v; }

    public double getTotalConDescuento()        
    { return totalConDescuento; }
    
    public void   setTotalConDescuento(double v) 
    { this.totalConDescuento = v; }

    public String getMensajeDescuento()        
    { return mensajeDescuento; }
    
    public void   setMensajeDescuento(String v) 
    { this.mensajeDescuento = v; }
}
