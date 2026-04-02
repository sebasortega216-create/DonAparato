package vista;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

import controlador.Coordinador;
import modelo.dto.ClienteDTO;
import modelo.dto.ProductoDTO;



public class VentanaPrincipal extends JFrame implements ActionListener  {
	
	private static final long serialVersionUID = 1L;
	
	private JPanel panel;
	private JTextField txtDocumento;
	private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtEdad;
    private JTextField txtTelefono;
    private JTextField txtTipo;
    private JTextField txtProducto;
    private JTextField txtValorUnitario;
    private JTextField txtCantidad;
    private JButton btnComprar;
    private JButton btnMostrarDatos;
    private JButton btnLimpiar;
    private JLabel lblNombreResultado;
    private JLabel lblTipoResultado;
    private JLabel lblPrecioTotal;
    private JLabel lblDescuento;
    private JLabel lblPrecioReal;
    
    private JLabel lblDatosUsuario;

    private Coordinador miCoordinador;

    public VentanaPrincipal() {
        setTitle("DON APARATO — Sistema de Compras");
        setSize(600, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        iniciarComponentes();
    }

    private void iniciarComponentes() {
        panel = new JPanel();
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));
        panel.setLayout(null);
        setContentPane(panel);

       
        JPanel pnlCliente = new JPanel();
        pnlCliente.setLayout(null);
        pnlCliente.setBorder(new TitledBorder("Datos del Cliente"));
        pnlCliente.setBounds(10, 10, 550, 175);
        panel.add(pnlCliente);

      
     // --- FILA 1: DOCUMENTO ---
     // --- FILA 1: DOCUMENTO (Arriba solo) ---
        JLabel lblDocumento = new JLabel("Documento:");
        lblDocumento.setBounds(20, 30, 80, 25);
        pnlCliente.add(lblDocumento);

        txtDocumento = new JTextField();
        txtDocumento.setBounds(110, 30, 140, 25);
        pnlCliente.add(txtDocumento);

        // --- FILA 2: NOMBRE Y APELLIDO ---
        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(20, 65, 80, 25);
        pnlCliente.add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(110, 65, 140, 25);
        pnlCliente.add(txtNombre);

        JLabel lblApellido = new JLabel("Apellido:");
        lblApellido.setBounds(270, 65, 70, 25);
        pnlCliente.add(lblApellido);

        txtApellido = new JTextField();
        txtApellido.setBounds(345, 65, 140, 25);
        pnlCliente.add(txtApellido);

        // --- FILA 3: EDAD Y TELÉFONO ---
        JLabel lblEdad = new JLabel("Edad:");
        lblEdad.setBounds(20, 100, 80, 25);
        pnlCliente.add(lblEdad);

        txtEdad = new JTextField();
        txtEdad.setBounds(110, 100, 60, 25);
        pnlCliente.add(txtEdad);

        JLabel lblTelefono = new JLabel("Teléfono:");
        lblTelefono.setBounds(240, 100, 70, 25);
        pnlCliente.add(lblTelefono);

        txtTelefono = new JTextField();
        txtTelefono.setBounds(315, 100, 140, 25);
        pnlCliente.add(txtTelefono);

        // --- FILA 4: TIPO (¡Aquí está!) ---
        JLabel lblTipo = new JLabel("Tipo (A/B/C):");
        lblTipo.setBounds(20, 130, 90, 25); // Posición Y = 135 para que no choque
        pnlCliente.add(lblTipo);

        txtTipo = new JTextField();
        txtTipo.setBounds(110, 135, 50, 25);
        pnlCliente.add(txtTipo);

        JLabel lblAyudaTipo = new JLabel("(deje vacío si no tiene tipo)");
        lblAyudaTipo.setFont(new Font("Tahoma", Font.ITALIC, 11));
        lblAyudaTipo.setBounds(170, 135, 200, 25);
        pnlCliente.add(lblAyudaTipo);
        
        JPanel pnlProducto = new JPanel();
        pnlProducto.setLayout(null);
        pnlProducto.setBorder(new TitledBorder("Datos del Producto"));
        pnlProducto.setBounds(10, 185, 550, 120);
        panel.add(pnlProducto);

        JLabel lblProducto = new JLabel("Producto:");
        lblProducto.setBounds(10, 25, 90, 25);
        pnlProducto.add(lblProducto);
        txtProducto = new JTextField();
        txtProducto.setBounds(105, 25, 200, 25);
        pnlProducto.add(txtProducto);

        JLabel lblValor = new JLabel("Valor unitario:");
        lblValor.setBounds(10, 65, 100, 25);
        pnlProducto.add(lblValor);
        txtValorUnitario = new JTextField();
        txtValorUnitario.setBounds(115, 65, 100, 25);
        pnlProducto.add(txtValorUnitario);

        JLabel lblCantidad = new JLabel("Cantidad:");
        lblCantidad.setBounds(260, 65, 80, 25);
        pnlProducto.add(lblCantidad);
        txtCantidad = new JTextField();
        txtCantidad.setBounds(345, 65, 80, 25);
        pnlProducto.add(txtCantidad);

       
        btnComprar = new JButton("Realizar Compra");
        btnComprar.setBounds(10, 315, 180, 40);
        btnComprar.setBackground(new Color(0, 102, 204));
        btnComprar.setForeground(Color.WHITE);
        btnComprar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnComprar.addActionListener(this);
        panel.add(btnComprar);

        btnMostrarDatos = new JButton("Mostrar Datos");
        btnMostrarDatos.setBounds(200, 315, 180, 40);
        btnMostrarDatos.setBackground(new Color(0, 153, 76));
        btnMostrarDatos.setForeground(Color.WHITE);
        btnMostrarDatos.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnMostrarDatos.addActionListener(this);
        panel.add(btnMostrarDatos);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(390, 315, 180, 40);
        btnLimpiar.setBackground(new Color(180, 60, 40));
        btnLimpiar.setForeground(Color.WHITE);
        btnLimpiar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnLimpiar.addActionListener(this);
        panel.add(btnLimpiar);

        
        JPanel pnlResultado = new JPanel();
        pnlResultado.setLayout(null);
        pnlResultado.setBorder(new TitledBorder("Resultado de la Compra"));
        pnlResultado.setBounds(10, 380, 560, 220);
        panel.add(pnlResultado);

        Font fuenteResultado = new Font("Segoe UI", Font.PLAIN, 13);

        lblNombreResultado = new JLabel("");
        lblNombreResultado.setBounds(10, 25, 525, 25);
        lblNombreResultado.setFont(fuenteResultado);
        pnlResultado.add(lblNombreResultado);

        lblTipoResultado = new JLabel("");
        lblTipoResultado.setBounds(10, 55, 525, 25);
        lblTipoResultado.setFont(fuenteResultado);
        pnlResultado.add(lblTipoResultado);

        lblPrecioTotal = new JLabel("");
        lblPrecioTotal.setBounds(10, 85, 525, 25);
        lblPrecioTotal.setFont(fuenteResultado);
        pnlResultado.add(lblPrecioTotal);

        lblDescuento = new JLabel("");
        lblDescuento.setBounds(10, 115, 525, 25);
        lblDescuento.setFont(fuenteResultado);
        pnlResultado.add(lblDescuento);

        lblPrecioReal = new JLabel("");
        lblPrecioReal.setBounds(10, 145, 525, 25);
        lblPrecioReal.setFont(new Font("Segoe UI", Font.BOLD, 14));
        pnlResultado.add(lblPrecioReal);

       
        
        lblDatosUsuario = new JLabel("");
        lblDatosUsuario.setBounds(20, 630, 550, 80);
        lblDatosUsuario.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblDatosUsuario.setVerticalAlignment(SwingConstants.TOP);
        panel.add(lblDatosUsuario);
    }

   

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnComprar)         enviarCompraAlCoordinador();
        else if (e.getSource() == btnMostrarDatos) enviarDatosAlCoordinador();
        else if (e.getSource() == btnLimpiar)      limpiar();
    }
    
    private void enviarCompraAlCoordinador() {
        try {
        	ClienteDTO cliente = new ClienteDTO();
        	
        	cliente.setDocumento(txtDocumento.getText().trim());
            cliente.setNombre(txtNombre.getText().trim());
            cliente.setApellido(txtApellido.getText().trim());
            cliente.setEdad(Integer.parseInt(txtEdad.getText().trim()));
            cliente.setTelefono(txtTelefono.getText().trim());
            cliente.setTipo(txtTipo.getText().trim());
            
            ProductoDTO producto = new ProductoDTO();
            producto.setNombreProducto(txtProducto.getText().trim());
            producto.setValorUnitario(Double.parseDouble(txtValorUnitario.getText().trim()));
            producto.setCantidad(Integer.parseInt(txtCantidad.getText().trim()));

            miCoordinador.realizarCompra(cliente, producto);


        } catch (NumberFormatException ex) {
            limpiarResultados();
            lblNombreResultado.setForeground(Color.RED);
            lblNombreResultado.setText(" Edad, Valor unitario y Cantidad deben ser números válidos.");
        }
    }
    
    

    	private void enviarDatosAlCoordinador() {
    	    String documento = txtDocumento.getText().trim();
    	    
    	    if (documento.isEmpty()) {
    	        lblDatosUsuario.setForeground(Color.RED);
    	        lblDatosUsuario.setText("Ingrese un documento para buscar.");
    	        return;
    	    }

    	    // Le pedimos al coordinador que busque
    	    miCoordinador.consultarCompraCompleta(documento);
    	}
    
    
    public void mostrarResultadoCompra(ClienteDTO cliente, ProductoDTO producto) {
        limpiarResultados();
        

        lblNombreResultado.setForeground(Color.BLACK);
        lblNombreResultado.setText("Cliente: " + cliente.getNombre() + " " + cliente.getApellido());
        lblTipoResultado.setText("Afiliación: " + (cliente.getTipo().isEmpty() ? "Sin tipo" : "Tipo " + cliente.getTipo().toUpperCase()));
        lblPrecioTotal.setText("Precio total: $" + String.format("%,.2f", producto.getTotalSinDescuento()));
        lblDescuento.setText("Descuento: " + producto.getMensajeDescuento());
        lblPrecioReal.setText("Precio real a pagar: $" + String.format("%,.2f", producto.getTotalConDescuento()));
    }

    
    public void mostrarDatosUsuario(ClienteDTO cliente) {
    	lblDatosUsuario.setForeground(Color.BLACK);
    	
    			String texto ="<html><b>Datos del usuario:</b><br>"
    	        + "Nombre: " + cliente.getNombre() + " " + cliente.getApellido()
    	        + " | Edad: " + cliente.getEdad()
    	        + " | Teléfono: " + cliente.getTelefono()
    	        + " | Tipo: " + (cliente.getTipo().isEmpty() ? "Sin tipo" : cliente.getTipo().toUpperCase())
    	        + "</html>";
    	        
    	    
    	    
    	
    	lblDatosUsuario.setText(texto);
    	lblDatosUsuario.repaint();
        panel.revalidate();
    }

    
    public void mostrarErrorCamposVacios() {
        lblDatosUsuario.setForeground(Color.RED);
        lblDatosUsuario.setText(" Los campos se encuentran vacíos. Por favor ingrese los datos del cliente.");
    }

    
    public void limpiar() {
        txtDocumento.setText("");
        txtNombre.setText("");    
        txtApellido.setText("");
        txtEdad.setText("");       
        txtTelefono.setText("");
        txtTipo.setText("");      
        txtProducto.setText("");
        txtValorUnitario.setText(""); 
        txtCantidad.setText("");
        limpiarResultados();
        lblDatosUsuario.setText("");
        txtNombre.requestFocus();
    }

    private void limpiarResultados() {
        lblNombreResultado.setText("");
        lblTipoResultado.setText("");
        lblPrecioTotal.setText("");
        lblDescuento.setText("");
        lblPrecioReal.setText("");
    }
    
    
 // Nuevo método para rellenar los campos cuando el coordinador encuentra un cliente
    public void rellenarCamposCliente(ClienteDTO c) {
        txtNombre.setText(c.getNombre());
        txtApellido.setText(c.getApellido());
        txtEdad.setText(String.valueOf(c.getEdad()));
        txtTelefono.setText(c.getTelefono());
        txtTipo.setText(c.getTipo());
        lblDatosUsuario.setForeground(Color.BLACK);
        lblDatosUsuario.setText("Cliente cargado correctamente.");
    }
    
 // Agrega este método después de rellenarCamposCliente
    public void rellenarCamposProducto(ProductoDTO p) {
        txtProducto.setText(p.getNombreProducto());
        txtValorUnitario.setText(String.valueOf(p.getValorUnitario()));
        txtCantidad.setText(String.valueOf(p.getCantidad()));
    }

    // Nuevo método para mostrar error de búsqueda
    public void mostrarErrorClienteNoEncontrado(String doc) {
        lblDatosUsuario.setForeground(Color.RED);
        lblDatosUsuario.setText("Cliente con documento " + doc + " no existe.");
    }

    public void setCoordinador(Coordinador c) { this.miCoordinador = c; }

}
