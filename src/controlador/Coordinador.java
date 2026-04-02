package controlador;

import java.util.ArrayList;
import modelo.Procesos;
import dao.ClienteDAO;
import dao.ProductoDAO;
import modelo.dto.ClienteDTO;
import modelo.dto.ProductoDTO;
import vista.VentanaConsultarLista;
import vista.VentanaPrincipal;
import vista.VentanaRegistrar;

public class Coordinador {

    private VentanaPrincipal miVentanaPrincipal;
    private VentanaRegistrar miVentanaRegistrar;
    private VentanaConsultarLista miVentanaConsultarLista;
    private ClienteDAO miClienteDAO;
    private ProductoDAO miProductoDAO;
    private Procesos misProcesos;

    public void setVentanaPrincipal(VentanaPrincipal miVentana) { this.miVentanaPrincipal = miVentana; }
    public void setVentanaRegistrar(VentanaRegistrar vReg) { this.miVentanaRegistrar = vReg; }
    public void setVentanaConsultarLista(VentanaConsultarLista vLista) { this.miVentanaConsultarLista = vLista; }
    public void setProcesos(Procesos procesos) { this.misProcesos = procesos; }
    public void setClienteDAO(ClienteDAO cDAO) { this.miClienteDAO = cDAO; }
    public void setProductoDAO(ProductoDAO pDAO) { this.miProductoDAO = pDAO; }

    public void mostrarVentanaPrincipal() { miVentanaPrincipal.setVisible(true); }

    public void mostrarVentanaRegistrar() {
        miVentanaRegistrar.limpiar();
        miVentanaRegistrar.setVisible(true);
    }

    public void mostrarVentanaConsultarLista() {
        miVentanaConsultarLista.cargarLista();
        miVentanaConsultarLista.setVisible(true);
    }

    public void realizarCompra(ClienteDTO cliente, ProductoDTO producto) {
        // 1. Calculamos los descuentos
        misProcesos.calcularCompra(cliente, producto);
        
        // 2. Intentamos buscar si el cliente ya existe para no repetir registro
        ClienteDTO clienteExistente = miClienteDAO.consultarPorDocumento(cliente.getDocumento());
        
        if (clienteExistente == null) {
            // Si no existe, lo registramos primero (Evita el error de Foreign Key)
            miClienteDAO.registrarCliente(cliente);
        }
        
        // 3. REGISTRAMOS LA COMPRA usando el DOCUMENTO (No el teléfono)
        // Cambiamos cliente.getTelefono() por cliente.getDocumento()
        miProductoDAO.registrarCompra(cliente.getDocumento(), producto);
        
        // 4. Mostramos el resultado en la ventana
        miVentanaPrincipal.mostrarResultadoCompra(cliente, producto);
    }

    public void buscarCliente(String documento) {
        ClienteDTO c = miClienteDAO.consultarPorDocumento(documento);
        if (c != null) {
            // Le pedimos a la ventana que se rellene ella misma
            miVentanaPrincipal.rellenarCamposCliente(c);
        } else {
            miVentanaPrincipal.mostrarErrorClienteNoEncontrado(documento);
        }
    }

    public void mostrarDatosUsuario(ClienteDTO cliente) {
        if (cliente.getNombre().isEmpty() || cliente.getApellido().isEmpty() || cliente.getTelefono().isEmpty()) {
            miVentanaPrincipal.mostrarErrorCamposVacios();
        } else {
            miVentanaPrincipal.mostrarDatosUsuario(cliente);
        }
    }

    public ArrayList<ClienteDTO> consultarClientes() { return miClienteDAO.consultarLista(); }

    public ProductoDTO consultarCompraPorCliente(String tel) {
        return miProductoDAO.consultarCompraPorCliente(tel);
    }
    
    public void consultarCompraCompleta(String documento) {
        // Buscamos el cliente
        ClienteDTO cliente = miClienteDAO.consultarPorDocumento(documento);
        // Buscamos su última compra
        ProductoDTO producto = miProductoDAO.consultarPorDocumento(documento);
        
        if (cliente != null && producto != null) {
            // Si ambos existen, los pintamos en el cuadro de resultado
            miVentanaPrincipal.mostrarResultadoCompra(cliente, producto);
            miVentanaPrincipal.rellenarCamposCliente(cliente);
            miVentanaPrincipal.rellenarCamposProducto(producto);
            
            miVentanaPrincipal.mostrarDatosUsuario(cliente);
        } else {
            miVentanaPrincipal.mostrarErrorClienteNoEncontrado(documento);
        }
    }
}// <--- ESTA CIERRA LA CLASE