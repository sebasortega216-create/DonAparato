package vista;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import controlador.Coordinador;
import modelo.dto.ClienteDTO;
import modelo.dto.ProductoDTO;

public class VentanaConsultarLista extends JDialog implements ActionListener {

    private static final long serialVersionUID = 1L;

    // ── Atributos ─────────────────────────────────────────────────────────────
    private JTextArea txtAreaLista;
    private JButton   btnCerrar;
    private Coordinador miCoordinador;

    // ── Constructor ───────────────────────────────────────────────────────────
    public VentanaConsultarLista(VentanaPrincipal padre, boolean modal) {
        super(padre, modal);
        setTitle("Listado de Compras");
        setBounds(100, 100, 560, 420);
        setLocationRelativeTo(null);

        JPanel contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        // ── Título ────────────────────────────────────────────────────────────
        JLabel lblTitulo = new JLabel("Todas las compras registradas");
        lblTitulo.setBounds(170, 10, 250, 25);
        contentPane.add(lblTitulo);

        // ── Área de texto con scroll ──────────────────────────────────────────
        txtAreaLista = new JTextArea();
        txtAreaLista.setEditable(false);
        txtAreaLista.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 12));

        JScrollPane scrollPane = new JScrollPane(txtAreaLista);
        scrollPane.setBounds(10, 45, 520, 280);
        scrollPane.setVerticalScrollBarPolicy(
            JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        contentPane.add(scrollPane);

        // ── Botón cerrar ──────────────────────────────────────────────────────
        btnCerrar = new JButton("Cerrar");
        btnCerrar.setBounds(210, 340, 120, 32);
        contentPane.add(btnCerrar);

        btnCerrar.addActionListener(this);
    }

    // ── ActionPerformed ───────────────────────────────────────────────────────
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnCerrar)
            setVisible(false);
    }

    // ── Método público que llama el Coordinador ANTES de setVisible ───────────
    public void cargarLista() {
        ArrayList<ClienteDTO> clientes = miCoordinador.consultarClientes();
        txtAreaLista.setText("");

        if (clientes.isEmpty()) {
            txtAreaLista.setText("No hay compras registradas.");
            return;
        }

        for (ClienteDTO c : clientes) {
            ProductoDTO p = miCoordinador
                .consultarCompraPorCliente(c.getDocumento());

            txtAreaLista.append(
                "Doc: "      + c.getDocumento()                        + "\n" +
                "Cliente: "  + c.getNombre() + " " + c.getApellido()   + "\n" +
                "Tipo: "     + (c.getTipo().isBlank() ? "Sin tipo"
                                                      : c.getTipo())   + "\n"
            );

            if (p != null) {
                txtAreaLista.append(
                    "Producto: " + p.getNombreProducto()                + "\n" +
                    "Cantidad: " + p.getCantidad()                      + "\n" +
                    "Descuento: "+ p.getMensajeDescuento()              + "\n" +
                    "Total:    $"+ String.format("%,.2f",
                                    p.getTotalConDescuento())           + "\n"
                );
            }
            txtAreaLista.append(
                "─────────────────────────────────────\n"
            );
        }
    }

    // ── Setter Coordinador ────────────────────────────────────────────────────
    public void setCoordinador(Coordinador c) {
        this.miCoordinador = c;
    }
}