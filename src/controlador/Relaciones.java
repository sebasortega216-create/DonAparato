package controlador;

import modelo.Procesos;
import vista.VentanaPrincipal;
import conexion.ConexionBD;
import dao.ClienteDAO;
import dao.ProductoDAO;
import vista.VentanaConsultarLista;
import vista.VentanaRegistrar;

public class Relaciones {
	
	public Relaciones() {

        // 1. Crear instancias únicas
		VentanaPrincipal      ventanaPpal    = new VentanaPrincipal();
        VentanaRegistrar      ventanaReg     = new VentanaRegistrar(ventanaPpal, true);
        VentanaConsultarLista ventanaLista   = new VentanaConsultarLista(ventanaPpal, true);
        Procesos              procesos       = new Procesos();
        ConexionBD            conexion       = new ConexionBD();
        ClienteDAO            clienteDAO     = new ClienteDAO();
        ProductoDAO           productoDAO    = new ProductoDAO();
        Coordinador           coordinador    = new Coordinador();

        
        ventanaPpal.setCoordinador(coordinador);
        ventanaReg.setCoordinador(coordinador);
        ventanaLista.setCoordinador(coordinador);
        
        coordinador.setVentanaPrincipal(ventanaPpal); // Usa ventanaPpal
        coordinador.setProcesos(procesos);             // Usa procesos
        coordinador.setVentanaRegistrar(ventanaReg);
        coordinador.setVentanaConsultarLista(ventanaLista);
        coordinador.setClienteDAO(clienteDAO);
        coordinador.setProductoDAO(productoDAO);

        coordinador.mostrarVentanaPrincipal();
    }
}


