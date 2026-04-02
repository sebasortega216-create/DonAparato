package modelo;

import modelo.dto.ClienteDTO;
import modelo.dto.ProductoDTO;

public class Procesos {
	
	public Procesos() {
		System.out.println("Procesos instanciado.");
	}

	public void calcularCompra(ClienteDTO cliente, ProductoDTO producto) {
		
		double descuento;
		String mensaje;
        String tipo = cliente.getTipo().trim().toUpperCase();

        switch (tipo) {}
        if (tipo.equals("A")) {
            descuento = 0.40;
            mensaje   = "Descuento del 40% (Tipo A)";
        } else if (tipo.equals("B")) {
            descuento = 0.20;
            mensaje   = "Descuento del 20% (Tipo B)";
        } else if (tipo.equals("C")) {
            descuento = 0.10;
            mensaje   = "Descuento del 10% (Tipo C)";
        } else {
            descuento = 0.0;
            mensaje   = "No se le realiza descuento";
        }
        
        

        double totalSin = producto.getValorUnitario() * producto.getCantidad();
        double totalCon = totalSin * (1 - descuento);

        producto.setDescuentoPorcentaje(descuento);
        producto.setMensajeDescuento(mensaje);
        producto.setTotalSinDescuento(totalSin);
        producto.setTotalConDescuento(totalCon);
    }
}
	
