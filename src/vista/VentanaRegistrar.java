package vista;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import controlador.Coordinador;
import modelo.dto.ClienteDTO;
import modelo.dto.ProductoDTO;

public class VentanaRegistrar extends JDialog implements ActionListener {

    private static final long serialVersionUID = 1L;

    // ── Atributos — campos de entrada ─────────────────────────────────────────
    private JTextField txtDocumento;
    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtEdad;
    private JTextField txtTelefono;
    private JTextField txtTipo;
    private JTextField txtProducto;
    private JTextField txtValorUnitario;
    private JTextField txtCantidad;

    // ── Atributos — botones ───────────────────────────────────────────────────
    private JButton btnComprar;
    private JButton btnMostrarDatos;
    private JButton btnLimpiar;
    private JButton btnBuscarCliente;

    // ── Atributos — etiquetas de resultado ────────────────────────────────────
    private JLabel lblCliente;
    private JLabel lblAfiliacion;
    private JLabel lblTotalSin;
    private JLabel lblDescuento;
    private JLabel lblPrecioReal;

    // ── Coordinador ───────────────────────────────────────────────────────────
    private Coordinador miCoordinador;

    // ── Constructor ───────────────────────────────────────────────────────────
    public VentanaRegistrar(VentanaPrincipal padre, boolean modal) {
        super(padre, modal);
        setTitle("Registrar Compra");
        setBounds(100, 100, 520, 600);
        setLocationRelativeTo(null);

        JPanel contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        // ── Sección: Datos del cliente ────────────────────────────────────────
        JPanel pnlCliente = new JPanel();
        pnlCliente.setBorder(new TitledBorder("Datos del cliente"));
        pnlCliente.setLayout(null);
        pnlCliente.setBounds(10, 10, 480, 180);
        contentPane.add(pnlCliente);

        // Documento
        JLabel lblDoc = new JLabel("Documento:");
        lblDoc.setBounds(10, 25, 90, 25);
        pnlCliente.add(lblDoc);
        txtDocumento = new JTextField();
        txtDocumento.setBounds(110, 25, 150, 25);
        pnlCliente.add(txtDocumento);

        // Nombre
        JLabel lblNom = new JLabel("Nombre:");
        lblNom.setBounds(10, 60, 90, 25);
        pnlCliente.add(lblNom);
        txtNombre = new JTextField();
        txtNombre.setBounds(110, 60, 150, 25);
        pnlCliente.add(txtNombre);

        // Apellido
        JLabel lblApe = new JLabel("Apellido:");
        lblApe.setBounds(270, 60, 80, 25);
        pnlCliente.add(lblApe);
        txtApellido = new JTextField();
        txtApellido.setBounds(355, 60, 110, 25);
        pnlCliente.add(txtApellido);

        // Edad
        JLabel lblEd = new JLabel("Edad:");
        lblEd.setBounds(10, 95, 90, 25);
        pnlCliente.add(lblEd);
        txtEdad = new JTextField();
        txtEdad.setBounds(110, 95, 60, 25);
        pnlCliente.add(txtEdad);

        // Telefono
        JLabel lblTel = new JLabel("Telefono:");
        lblTel.setBounds(200, 95, 80, 25);
        pnlCliente.add(lblTel);
        txtTelefono = new JTextField();
        txtTelefono.setBounds(285, 95, 120, 25);
        pnlCliente.add(txtTelefono);

        // Tipo
        JLabel lblTip = new JLabel("Tipo (A/B/C):");
        lblTip.setBounds(10, 135, 95, 25);
        pnlCliente.add(lblTip);
        txtTipo = new JTextField();
        txtTipo.setBounds(110, 135, 60, 25);
        pnlCliente.add(txtTipo);

        // ── Sección: Datos del producto ───────────────────────────────────────
        JPanel pnlProducto = new JPanel();
        pnlProducto.setBorder(new TitledBorder("Datos del producto"));
        pnlProducto.setLayout(null);
        pnlProducto.setBounds(10, 205, 480, 110);
        contentPane.add(pnlProducto);

        // Producto
        JLabel lblProd = new JLabel("Producto:");
        lblProd.setBounds(10, 25, 90, 25);
        pnlProducto.add(lblProd);
        txtProducto = new JTextField();
        txtProducto.setBounds(110, 25, 200, 25);
        pnlProducto.add(txtProducto);

        // Valor unitario
        JLabel lblVal = new JLabel("Valor unitario:");
        lblVal.setBounds(10, 65, 95, 25);
        pnlProducto.add(lblVal);
        txtValorUnitario = new JTextField();
        txtValorUnitario.setBounds(110, 65, 100, 25);
        pnlProducto.add(txtValorUnitario);

        // Cantidad
        JLabel lblCant = new JLabel("Cantidad:");
        lblCant.setBounds(240, 65, 80, 25);
        pnlProducto.add(lblCant);
        txtCantidad = new JTextField();
        txtCantidad.setBounds(325, 65, 60, 25);
        pnlProducto.add(txtCantidad);

        // ── Botones ───────────────────────────────────────────────────────────
        btnComprar = new JButton("Realizar Compra");
        btnComprar.setBounds(20, 330, 140, 32);
        contentPane.add(btnComprar);

        btnMostrarDatos = new JButton("Mostrar Datos");
        btnMostrarDatos.setBounds(175, 330, 140, 32);
        contentPane.add(btnMostrarDatos);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(330, 330, 140, 32);
        contentPane.add(btnLimpiar);
        
        btnBuscarCliente = new JButton("Buscar");
        btnBuscarCliente.setBounds(270, 25, 80, 25);
        pnlCliente.add(btnBuscarCliente);
       

        // ── Sección: Resultado ────────────────────────────────────────────────
        JPanel pnlResultado = new JPanel();
        pnlResultado.setBorder(new TitledBorder("Resultado"));
        pnlResultado.setLayout(null);
        pnlResultado.setBounds(10, 375, 480, 165);
        contentPane.add(pnlResultado);

        lblCliente = new JLabel("");
        lblCliente.setBounds(10, 25, 450, 25);
        pnlResultado.add(lblCliente);

        lblAfiliacion = new JLabel("");
        lblAfiliacion.setBounds(10, 55, 450, 25);
        pnlResultado.add(lblAfiliacion);

        lblTotalSin = new JLabel("");
        lblTotalSin.setBounds(10, 85, 450, 25);
        pnlResultado.add(lblTotalSin);

        lblDescuento = new JLabel("");
        lblDescuento.setBounds(10, 115, 450, 25);
        pnlResultado.add(lblDescuento);

        lblPrecioReal = new JLabel("");
        lblPrecioReal.setBounds(10, 140, 450, 25);
        pnlResultado.add(lblPrecioReal);

        // ── Listeners ─────────────────────────────────────────────────────────
        btnComprar.addActionListener(this);
        btnMostrarDatos.addActionListener(this);
        btnLimpiar.addActionListener(this);
        btnBuscarCliente.addActionListener(this);

    }

    // ── ActionPerformed ───────────────────────────────────────────────────────
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnComprar)
            enviarCompraAlCoordinador();
        else if (e.getSource() == btnMostrarDatos)
            enviarDatosAlCoordinador();
        else if (e.getSource() == btnLimpiar)
            limpiar();
        else if(e.getSource() == btnBuscarCliente)
        BuscarCliente();
    }

    private void BuscarCliente() {
		// TODO Auto-generated method stub
    	String documento = txtDocumento.getText().trim();
        if (documento.isBlank()) {
            lblCliente.setText("Ingresa el documento primero.");
            return;
        }
        miCoordinador.buscarCliente(documento);
	}

	// ── Métodos privados ──────────────────────────────────────────────────────
    private void enviarCompraAlCoordinador() {
        try {
            ClienteDTO c = new ClienteDTO();
            c.setDocumento(txtDocumento.getText().trim());
            c.setNombre(txtNombre.getText().trim());
            c.setApellido(txtApellido.getText().trim());
            c.setEdad(Integer.parseInt(txtEdad.getText().trim()));
            c.setTelefono(txtTelefono.getText().trim());
            c.setTipo(txtTipo.getText().trim());

            ProductoDTO p = new ProductoDTO();
            p.setNombreProducto(txtProducto.getText().trim());
            p.setValorUnitario(Double.parseDouble(txtValorUnitario.getText().trim()));
            p.setCantidad(Integer.parseInt(txtCantidad.getText().trim()));

            miCoordinador.realizarCompra(c, p);

        } catch (NumberFormatException ex) {
            lblCliente.setForeground(java.awt.Color.RED);
            lblCliente.setText("Edad, Valor y Cantidad deben ser numeros validos.");
        }
    }

    private void enviarDatosAlCoordinador() {
        ClienteDTO c = new ClienteDTO();
        c.setDocumento(txtDocumento.getText().trim());
        c.setNombre(txtNombre.getText().trim());
        c.setApellido(txtApellido.getText().trim());
        c.setTelefono(txtTelefono.getText().trim());
        c.setTipo(txtTipo.getText().trim());
        miCoordinador.mostrarDatosUsuario(c);
    }

    // ── Métodos públicos expuestos al Coordinador ─────────────────────────────
    public void mostrarResultadoCompra(ClienteDTO c, ProductoDTO p) {
        lblCliente.setForeground(java.awt.Color.BLACK);
        lblCliente.setText("Cliente: " + c.getNombre() + " " + c.getApellido());
        lblAfiliacion.setText("Afiliacion: " +
            (c.getTipo().isBlank() ? "Sin tipo" : "Tipo " + c.getTipo().toUpperCase()));
        lblTotalSin.setText("Total sin descuento: $" +
            String.format("%,.2f", p.getTotalSinDescuento()));
        lblDescuento.setText("Descuento: " + p.getMensajeDescuento());
        lblPrecioReal.setText("Total a pagar: $" +
            String.format("%,.2f", p.getTotalConDescuento()));
    }

    public void mostrarDatosUsuario(ClienteDTO c) {
        lblCliente.setForeground(java.awt.Color.BLACK);
        lblCliente.setText("Nombre: " + c.getNombre() + " " + c.getApellido()
            + "  |  Doc: " + c.getDocumento()
            + "  |  Tipo: " + (c.getTipo().isBlank() ? "Sin tipo" : c.getTipo().toUpperCase()));
    }

    public void mostrarErrorCamposVacios() {
        lblCliente.setForeground(java.awt.Color.RED);
        lblCliente.setText("Los campos se encuentran vacios.");
    }
    
    public void rellenarDatosCliente(ClienteDTO c) {
        txtNombre.setText(c.getNombre());
        txtApellido.setText(c.getApellido());
        txtEdad.setText(String.valueOf(c.getEdad()));
        txtTelefono.setText(c.getTelefono());
        txtTipo.setText(c.getTipo());
    }

    public void mostrarClienteNoEncontrado() {
        lblCliente.setForeground(java.awt.Color.RED);
        lblCliente.setText("Cliente no encontrado: "
            + txtDocumento.getText().trim());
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
        lblCliente.setText("");
        lblAfiliacion.setText("");
        lblTotalSin.setText("");
        lblDescuento.setText("");
        lblPrecioReal.setText("");
        txtDocumento.requestFocus();
    }

    // ── Setter Coordinador ────────────────────────────────────────────────────
    public void setCoordinador(Coordinador c) {
        this.miCoordinador = c;
    }
}