
import java.sql.Connection;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.util.TreeSet;
import javax.swing.ImageIcon;
import javax.swing.RowFilter;
import javax.swing.table.TableRowSorter;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author LABORATORIOS
 */
public class VentanaPrincipal extends javax.swing.JFrame {

    /**
     * Creates new form VentanaPrincipal
     */
    public VentanaPrincipal() {
        setIconImage(new ImageIcon(getClass().getResource("/imagenes/logo_r_def.png")).getImage());
        this.setLocation(300, 150);
        this.setTitle("Gestion tienda Ryvo");
        initComponents();
        cargarCombos();
        verificarConexion();
        listarClientes();
        listarPedidos();
        listarSudaderas();
    }
    
    //Metodo para cargar los datos de la tabla desde mysql a el apache

    private void listarClientes() { 
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Apellido");
        modelo.addColumn("Email");
        modelo.addColumn("Teléfono");
        modelo.addColumn("Dirección");
        modelo.addColumn("Registro");

        String sql = "SELECT * FROM cliente";
        String[] datos = new String[7]; 

        try {
            Connection cn = Conexion.conectar(); 

            if (cn != null) {
                Statement st = cn.createStatement();
                ResultSet rs = st.executeQuery(sql);

                while (rs.next()) {
                    datos[0] = rs.getString(1); // id_cliente
                    datos[1] = rs.getString(2); // nombre
                    datos[2] = rs.getString(3); // apellido
                    datos[3] = rs.getString(4); // email
                    datos[4] = rs.getString(5); // telefono
                    datos[5] = rs.getString(6); // direccion
                    datos[6] = rs.getString(7); // fecha_registro
                    modelo.addRow(datos);
                }
                // 1. Vinculamos el modelo a la tabla después de llenarlo
                jTableCliente.setModel(modelo); 

                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Error al llenar la tabla: " + e.toString());
            }
        }
    
    private void listarPedidos() {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("ID Pedido");
        modelo.addColumn("ID Cliente");
        modelo.addColumn("Sudadera");
        modelo.addColumn("Cantidad");
        modelo.addColumn("Fecha");
        modelo.addColumn("Total");
        modelo.addColumn("Estado");

        jTablePedidos.setModel(modelo);

        String sql = "SELECT id_pedido, id_cliente, id_sudadera, cantidad, fecha_pedido, estado , total FROM pedido";
        String[] datos = new String[7];

        try {
            Connection cn = Conexion.conectar();
            if (cn != null) {
                Statement st = cn.createStatement();
                ResultSet rs = st.executeQuery(sql);

                while (rs.next()) {
                    datos[0] = rs.getString(1); // id_pedido
                    datos[1] = rs.getString(2); // id_cliente
                    datos[2] = rs.getString(3); // id_sudadera
                    datos[3] = rs.getString(4); // cantidad
                    datos[4] = rs.getString(5); // fecha_pedido
                    datos[5] = rs.getString(6); // estado
                    datos[6] = rs.getString(7); // total
                    modelo.addRow(datos);
                }
                cn.close();
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error en tabla Pedidos: " + e.toString());
        }
    }
    
    private void listarSudaderas() {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Marca");
        modelo.addColumn("Talla");
        modelo.addColumn("Color");
        modelo.addColumn("Precio");
        modelo.addColumn("Stock");

        jTableSudaderas.setModel(modelo); // Vinculamos a la tabla de sudaderas

        String sql = "SELECT * FROM sudadera"; // Verifica si en tu BD es 'sudadera' o 'sudaderas'
        String[] datos = new String[7];

        try {
            Connection cn = Conexion.conectar();
            if (cn != null) {
                Statement st = cn.createStatement();
                ResultSet rs = st.executeQuery(sql);

                while (rs.next()) {
                    datos[0] = rs.getString(1);
                    datos[1] = rs.getString(2);
                    datos[2] = rs.getString(3);
                    datos[3] = rs.getString(4);
                    datos[4] = rs.getString(5);
                    datos[5] = rs.getString(6);
                    datos[6] = rs.getString(7);
                    modelo.addRow(datos);
                }
                cn.close();
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error en tabla Sudaderas: " + e.toString());
        }
    }
    
    private void verificarConexion() {
        // 1. Llamamos al método estático de tu otra clase
        java.sql.Connection cn = Conexion.conectar(); 
        
        // 2. Comprobamos si la conexión fue exitosa
        if (cn != null) {
            jTextFieldEstado.setText("Conectado correctamente ✅");
            jTextFieldEstado.setForeground(java.awt.Color.GREEN); // Opcional: poner el texto en verde
        } else {
            jTextFieldEstado.setText("Error al conectar ❌");
            jTextFieldEstado.setForeground(java.awt.Color.RED);
        }
    }
    
    private void limpiarCampos () {
            jTextFieldId.setText("");
            jTextFieldNombreCL.setText("");
            jTextFieldApellido.setText("");
            jTextFieldEmail.setText("");
            jTextFieldTelefono.setText("");
            jTextFieldDireccion.setText("");
            jTextFieldIdSudadera.setText("");
            jTextFieldNombreSudadera.setText("");
            jTextFieldMarca.setText("");
            jComboBoxTalla.setSelectedIndex(0);
            jTextFieldColor.setText("");
            jTextFieldPrecio.setText("");
            jTextFieldStock.setText("");
            jTextFieldIdPedido.setText("");
            jComboBoxCliente.setSelectedIndex(0);
            jTextFieldCantidad.setText("");
            jComboBoxEstado.setSelectedIndex(0);
            jTextFieldTotal.setText("");
        }
    
    private void cargarCombos() {
        jComboBoxCliente.removeAllItems();
        jComboBoxSudadera.removeAllItems();
        try (Connection con = Conexion.conectar()) {
            ResultSet rs1 = con.createStatement().executeQuery("SELECT id_cliente, nombre, apellido FROM cliente");
            while (rs1.next())
                jComboBoxCliente.addItem(rs1.getInt("id_cliente") + " - " + rs1.getString("nombre") + " " + rs1.getString("apellido"));

            ResultSet rs2 = con.createStatement().executeQuery("SELECT id_sudadera, nombre, marca FROM sudadera");
            while (rs2.next())
                jComboBoxSudadera.addItem(rs2.getInt("id_sudadera") + " - " + rs2.getString("nombre") + " " + rs2.getString("marca"));

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar combos: " + e.getMessage());
        }
}
    
    private JTable obtenerTablaActiva() {
        int index = jTabbedPane1.getSelectedIndex();
        
        switch (index) {
            case 0:
                return jTableCliente;
            case 1:
                return jTablePedidos;
            case 2:
                return jTableSudaderas;
            default:
                return jTableCliente;
        }
    }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jTextFieldEstado = new javax.swing.JTextField();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanelCliente = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTableCliente = new javax.swing.JTable();
        jTextFieldId = new javax.swing.JTextField();
        jLabelIDCliente = new javax.swing.JLabel();
        jLabelNombreCL = new javax.swing.JLabel();
        jTextFieldNombreCL = new javax.swing.JTextField();
        jLabelApellido = new javax.swing.JLabel();
        jTextFieldApellido = new javax.swing.JTextField();
        jLabelEmail = new javax.swing.JLabel();
        jTextFieldEmail = new javax.swing.JTextField();
        jLabelTelefono = new javax.swing.JLabel();
        jTextFieldTelefono = new javax.swing.JTextField();
        jLabelDireccion = new javax.swing.JLabel();
        jTextFieldDireccion = new javax.swing.JTextField();
        jPanelPedido = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTablePedidos = new javax.swing.JTable();
        jLabelID_Pedido = new javax.swing.JLabel();
        jTextFieldIdPedido = new javax.swing.JTextField();
        jLabelID_Cliente = new javax.swing.JLabel();
        jLabelCantidad = new javax.swing.JLabel();
        jTextFieldCantidad = new javax.swing.JTextField();
        jLabelEstado = new javax.swing.JLabel();
        jComboBoxEstado = new javax.swing.JComboBox<>();
        jLabelTotal = new javax.swing.JLabel();
        jTextFieldTotal = new javax.swing.JTextField();
        jComboBoxCliente = new javax.swing.JComboBox<>();
        jLabelSudadera = new javax.swing.JLabel();
        jComboBoxSudadera = new javax.swing.JComboBox<>();
        jPanelSudaderas = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableSudaderas = new javax.swing.JTable();
        jLabelIdSudadera = new javax.swing.JLabel();
        jTextFieldIdSudadera = new javax.swing.JTextField();
        jLabelNombreSudadera = new javax.swing.JLabel();
        jTextFieldNombreSudadera = new javax.swing.JTextField();
        jLabelMarca = new javax.swing.JLabel();
        jTextFieldMarca = new javax.swing.JTextField();
        jLabelTalla = new javax.swing.JLabel();
        jComboBoxTalla = new javax.swing.JComboBox<>();
        jLabelColor = new javax.swing.JLabel();
        jTextFieldColor = new javax.swing.JTextField();
        jLabelPrecio = new javax.swing.JLabel();
        jTextFieldPrecio = new javax.swing.JTextField();
        jLabelStock = new javax.swing.JLabel();
        jTextFieldStock = new javax.swing.JTextField();
        jButtonAgregar = new javax.swing.JButton();
        jButtonModificar = new javax.swing.JButton();
        jButtonFinalizar = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jComboBoxCampo = new javax.swing.JComboBox<>();
        jComboBoxValor = new javax.swing.JComboBox<>();
        jButtonFiltrar = new javax.swing.JButton();
        jButtonEliminar = new javax.swing.JButton();

        jLabel1.setText("jLabel1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jTextFieldEstado.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextFieldEstado.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));

        jTabbedPane1.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jTabbedPane1.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                jTabbedPane1StateChanged(evt);
            }
        });

        jTableCliente.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID_Cliente", "Nombre", "Apellido", "Email", "Telefono", "Direccion"
            }
        ));
        jTableCliente.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableClienteMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(jTableCliente);

        jTextFieldId.setEditable(false);

        jLabelIDCliente.setText("ID_Cliente");

        jLabelNombreCL.setText("Nombre:");

        jLabelApellido.setText("Apellido:");

        jLabelEmail.setText("Email:");

        jLabelTelefono.setText("Telefono:");

        jLabelDireccion.setText("Direccion:");

        javax.swing.GroupLayout jPanelClienteLayout = new javax.swing.GroupLayout(jPanelCliente);
        jPanelCliente.setLayout(jPanelClienteLayout);
        jPanelClienteLayout.setHorizontalGroup(
            jPanelClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelClienteLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3)
                    .addGroup(jPanelClienteLayout.createSequentialGroup()
                        .addGroup(jPanelClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(jPanelClienteLayout.createSequentialGroup()
                                .addComponent(jLabelIDCliente)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jTextFieldId, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabelNombreCL))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanelClienteLayout.createSequentialGroup()
                                .addComponent(jLabelEmail)
                                .addGap(18, 18, 18)
                                .addComponent(jTextFieldEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 216, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanelClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanelClienteLayout.createSequentialGroup()
                                .addComponent(jTextFieldNombreCL, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabelApellido)
                                .addGap(18, 18, 18)
                                .addComponent(jTextFieldApellido, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanelClienteLayout.createSequentialGroup()
                                .addComponent(jLabelTelefono)
                                .addGap(18, 18, 18)
                                .addComponent(jTextFieldTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabelDireccion)
                                .addGap(18, 18, 18)
                                .addComponent(jTextFieldDireccion, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 105, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanelClienteLayout.setVerticalGroup(
            jPanelClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelClienteLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 366, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addGroup(jPanelClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanelClienteLayout.createSequentialGroup()
                        .addGroup(jPanelClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabelIDCliente)
                            .addComponent(jTextFieldId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabelNombreCL)
                            .addComponent(jTextFieldNombreCL, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabelApellido)
                            .addComponent(jTextFieldApellido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanelClienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextFieldEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabelTelefono)
                            .addComponent(jTextFieldTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabelDireccion)
                            .addComponent(jTextFieldDireccion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jLabelEmail))
                .addGap(21, 21, 21))
        );

        jTabbedPane1.addTab("Cliente", jPanelCliente);

        jTablePedidos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "ID_Pedido", "ID_Cliente", "Sudadera", "Cantidad", "Fecha Pedido", "Estado", "Total"
            }
        ));
        jTablePedidos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTablePedidosMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(jTablePedidos);

        jLabelID_Pedido.setText("ID_Pedido:");

        jTextFieldIdPedido.setEditable(false);

        jLabelID_Cliente.setText("ID_Cliente:");

        jLabelCantidad.setText("Cantidad:");

        jLabelEstado.setText("Estado:");

        jComboBoxEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "----", "pendiente", "procesando", "enviado", "entregado", "cancelado" }));

        jLabelTotal.setText("Total:");

        jLabelSudadera.setText("Sudadera");

        javax.swing.GroupLayout jPanelPedidoLayout = new javax.swing.GroupLayout(jPanelPedido);
        jPanelPedido.setLayout(jPanelPedidoLayout);
        jPanelPedidoLayout.setHorizontalGroup(
            jPanelPedidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelPedidoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelPedidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2)
                    .addGroup(jPanelPedidoLayout.createSequentialGroup()
                        .addGroup(jPanelPedidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanelPedidoLayout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(jLabelEstado)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jComboBoxEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabelTotal)
                                .addGap(18, 18, 18)
                                .addComponent(jTextFieldTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanelPedidoLayout.createSequentialGroup()
                                .addComponent(jLabelID_Pedido)
                                .addGap(18, 18, 18)
                                .addComponent(jTextFieldIdPedido, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(30, 30, 30)
                                .addComponent(jLabelID_Cliente)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jComboBoxCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(30, 30, 30)
                                .addComponent(jLabelSudadera)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jComboBoxSudadera, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(32, 32, 32)
                                .addComponent(jLabelCantidad)
                                .addGap(18, 18, 18)
                                .addComponent(jTextFieldCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 40, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanelPedidoLayout.setVerticalGroup(
            jPanelPedidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelPedidoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 390, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanelPedidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelID_Pedido)
                    .addComponent(jTextFieldIdPedido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelID_Cliente)
                    .addComponent(jLabelCantidad)
                    .addComponent(jTextFieldCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jComboBoxCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelSudadera)
                    .addComponent(jComboBoxSudadera, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanelPedidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelEstado)
                    .addComponent(jComboBoxEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelTotal)
                    .addComponent(jTextFieldTotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(11, 11, 11))
        );

        jTabbedPane1.addTab("Pedido", jPanelPedido);

        jTableSudaderas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "ID_Sudadera", "Nombre", "Marca", "Talla", "Color", "Precio", "Sudadera"
            }
        ));
        jTableSudaderas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableSudaderasMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTableSudaderas);

        jLabelIdSudadera.setText("ID_Sudadera:");

        jTextFieldIdSudadera.setEditable(false);

        jLabelNombreSudadera.setText("Nombre");

        jLabelMarca.setText("Marca:");

        jLabelTalla.setText("Talla:");

        jComboBoxTalla.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "---", "XS", "S", "M", "L", "XL", "XXL" }));

        jLabelColor.setText("Color:");

        jLabelPrecio.setText("Precio:");

        jLabelStock.setText("Stock:");

        javax.swing.GroupLayout jPanelSudaderasLayout = new javax.swing.GroupLayout(jPanelSudaderas);
        jPanelSudaderas.setLayout(jPanelSudaderasLayout);
        jPanelSudaderasLayout.setHorizontalGroup(
            jPanelSudaderasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelSudaderasLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelSudaderasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(jPanelSudaderasLayout.createSequentialGroup()
                        .addGroup(jPanelSudaderasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanelSudaderasLayout.createSequentialGroup()
                                .addComponent(jLabelColor)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jTextFieldColor, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabelPrecio)
                                .addGap(18, 18, 18)
                                .addComponent(jTextFieldPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabelStock)
                                .addGap(18, 18, 18)
                                .addComponent(jTextFieldStock, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanelSudaderasLayout.createSequentialGroup()
                                .addComponent(jLabelIdSudadera)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jTextFieldIdSudadera, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabelNombreSudadera)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jTextFieldNombreSudadera, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(31, 31, 31)
                                .addComponent(jLabelMarca)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jTextFieldMarca, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabelTalla)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jComboBoxTalla, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 148, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanelSudaderasLayout.setVerticalGroup(
            jPanelSudaderasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelSudaderasLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 351, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addGroup(jPanelSudaderasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelIdSudadera)
                    .addComponent(jTextFieldIdSudadera, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelNombreSudadera)
                    .addComponent(jTextFieldNombreSudadera, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextFieldMarca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelMarca)
                    .addComponent(jLabelTalla)
                    .addComponent(jComboBoxTalla, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25)
                .addGroup(jPanelSudaderasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelColor)
                    .addComponent(jTextFieldColor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelPrecio)
                    .addComponent(jTextFieldPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelStock)
                    .addComponent(jTextFieldStock, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(29, 29, 29))
        );

        jTabbedPane1.addTab("Sudaderas", jPanelSudaderas);

        jButtonAgregar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/agregar-2.png"))); // NOI18N
        jButtonAgregar.setText("Agregar");
        jButtonAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonAgregarActionPerformed(evt);
            }
        });

        jButtonModificar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/guardar-el-archivo.png"))); // NOI18N
        jButtonModificar.setText("Modficar");
        jButtonModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonModificarActionPerformed(evt);
            }
        });

        jButtonFinalizar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/cerrar-sesion.png"))); // NOI18N
        jButtonFinalizar.setText("Finalizar");
        jButtonFinalizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonFinalizarActionPerformed(evt);
            }
        });

        jLabel2.setText("Filtrar Busqueda: ");

        jComboBoxCampo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "----", "Nombre", "Apellido", "Email", "Telefono", "Direccion" }));
        jComboBoxCampo.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jComboBoxCampoItemStateChanged(evt);
            }
        });

        jComboBoxValor.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " " }));
        jComboBoxValor.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jComboBoxValorItemStateChanged(evt);
            }
        });

        jButtonFiltrar.setText("Filtrar Busqueda");
        jButtonFiltrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonFiltrarActionPerformed(evt);
            }
        });

        jButtonEliminar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/eliminar.png"))); // NOI18N
        jButtonEliminar.setText("Eliminar");
        jButtonEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonEliminarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jComboBoxCampo, 0, 171, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(45, 45, 45)
                                .addComponent(jLabel2))
                            .addComponent(jComboBoxValor, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(15, 15, 15)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jButtonFiltrar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jButtonAgregar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jButtonModificar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jButtonFinalizar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jButtonEliminar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jTextFieldEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jTabbedPane1)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 514, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(45, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jTextFieldEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(54, 54, 54)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jComboBoxCampo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jComboBoxValor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButtonFiltrar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButtonAgregar)
                        .addGap(18, 18, 18)
                        .addComponent(jButtonModificar)
                        .addGap(18, 18, 18)
                        .addComponent(jButtonEliminar)
                        .addGap(49, 49, 49)
                        .addComponent(jButtonFinalizar)
                        .addGap(54, 54, 54))))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonFinalizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonFinalizarActionPerformed
        // TODO add your handling code here:
        System.exit(0);
    }//GEN-LAST:event_jButtonFinalizarActionPerformed

    private void jTableClienteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableClienteMouseClicked
        // TODO add your handling code here:
        int filaSeleccionada = jTableCliente.getSelectedRow();
        
        if (filaSeleccionada != -1) {
        // Extraemos los datos de la tabla y los ponemos en los campos
        // Usamos .toString() porque la tabla devuelve objetos
        
        jTextFieldId.setText(jTableCliente.getValueAt(filaSeleccionada, 0).toString());
        jTextFieldNombreCL.setText(jTableCliente.getValueAt(filaSeleccionada, 1).toString());
        jTextFieldApellido.setText(jTableCliente.getValueAt(filaSeleccionada, 2).toString());
        jTextFieldEmail.setText(jTableCliente.getValueAt(filaSeleccionada, 3).toString());
        jTextFieldTelefono.setText(jTableCliente.getValueAt(filaSeleccionada, 4).toString());
        jTextFieldDireccion.setText(jTableCliente.getValueAt(filaSeleccionada, 5).toString());
        }
    }//GEN-LAST:event_jTableClienteMouseClicked

    private void jTableSudaderasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableSudaderasMouseClicked
        // TODO add your handling code here:
        // 1. Identificamos la fila seleccionada
        int fila = jTableSudaderas.getSelectedRow();

        // 2. Verificamos que se haya seleccionado algo
        if (fila != -1) {
            // Ponemos los datos en los JTextField correspondientes
            jTextFieldIdSudadera.setText(jTableSudaderas.getValueAt(fila, 0).toString());
            jTextFieldNombreSudadera.setText(jTableSudaderas.getValueAt(fila, 1).toString());
            jTextFieldMarca.setText(jTableSudaderas.getValueAt(fila, 2).toString());

            // Para el JComboBox de la Talla:
            String talla = jTableSudaderas.getValueAt(fila, 3).toString();
            jComboBoxTalla.setSelectedItem(talla);

            jTextFieldColor.setText(jTableSudaderas.getValueAt(fila, 4).toString());
            jTextFieldPrecio.setText(jTableSudaderas.getValueAt(fila, 5).toString());
            jTextFieldStock.setText(jTableSudaderas.getValueAt(fila, 6).toString());
        }
    }//GEN-LAST:event_jTableSudaderasMouseClicked

    private void jTablePedidosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTablePedidosMouseClicked
        // TODO add your handling code here:
        int fila = jTablePedidos.getSelectedRow();
    
        // 2. Verificamos que sea una fila válida
        if (fila != -1) {
            // Pasamos los datos a los JTextField y JComboBox correspondientes
            // El orden depende de cómo configuraste el método listarPedidos()

            jTextFieldIdPedido.setText(jTablePedidos.getValueAt(fila, 0).toString());
            String idCliente = jTablePedidos.getValueAt(fila, 1).toString();
            for (int i = 0; i < jComboBoxCliente.getItemCount(); i++) {
                if (jComboBoxCliente.getItemAt(i).startsWith(idCliente + " - ")) {
                    jComboBoxCliente.setSelectedIndex(i);
                    break;
                }
            }


            // Si tienes la cantidad en la tabla (columna 2 por ejemplo)
            // jTextFieldCantidad.setText(jTablePedidos.getValueAt(fila, 2).toString());

            // Para el JComboBox del Estado (Pendiente, Enviado, etc.)
            String estado = jTablePedidos.getValueAt(fila, 4).toString();
            jComboBoxEstado.setSelectedItem(estado);

            // Para el Total
            jTextFieldTotal.setText(jTablePedidos.getValueAt(fila, 3).toString());
        }
    }//GEN-LAST:event_jTablePedidosMouseClicked

    private void jButtonModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonModificarActionPerformed
        // TODO add your handling code here:
        try {
            Connection con = Conexion.conectar();
            PreparedStatement ps;

            int pestaña = jTabbedPane1.getSelectedIndex();

            switch (pestaña) {
                case 0:
                    // Cliente
                    ps = con.prepareStatement("UPDATE cliente SET nombre=?, apellido=?, email=?, telefono=?, direccion=? WHERE id_cliente=?");
                    ps.setString(1, jTextFieldNombreCL.getText());
                    ps.setString(2, jTextFieldApellido.getText());
                    ps.setString(3, jTextFieldEmail.getText());
                    ps.setString(4, jTextFieldTelefono.getText());
                    ps.setString(5, jTextFieldDireccion.getText());
                    ps.setInt(6, Integer.parseInt(jTextFieldId.getText()));
                    break;
                case 1:
                    // Pedido
                    ps = con.prepareStatement("UPDATE pedido SET id_cliente=?, id_sudadera=?, cantidad=?, estado=?, total=? WHERE id_pedido=?");
                    ps.setInt(1, Integer.parseInt(jComboBoxCliente.getSelectedItem().toString().split(" - ")[0]));
                    ps.setInt(2, Integer.parseInt(jComboBoxSudadera.getSelectedItem().toString().split(" - ")[0]));
                    ps.setInt(3, Integer.parseInt(jTextFieldCantidad.getText()));
                    ps.setString(4, jComboBoxEstado.getSelectedItem().toString());
                    ps.setDouble(5, Double.parseDouble(jTextFieldTotal.getText()));
                    ps.setInt(6, Integer.parseInt(jTextFieldIdPedido.getText()));
                    break;
                default:
                    // Sudaderas
                    ps = con.prepareStatement("UPDATE sudadera SET nombre=?, marca=?, talla=?, color=?, precio=?, stock=? WHERE id_sudadera=?");
                    ps.setString(1, jTextFieldNombreSudadera.getText());
                    ps.setString(2, jTextFieldMarca.getText());
                    ps.setString(3, jComboBoxTalla.getSelectedItem().toString());
                    ps.setString(4, jTextFieldColor.getText());
                    ps.setDouble(5, Double.parseDouble(jTextFieldPrecio.getText()));
                    ps.setInt(6, Integer.parseInt(jTextFieldStock.getText()));
                    ps.setInt(7, Integer.parseInt(jTextFieldIdSudadera.getText()));
                    break;
            }

            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Guardado correctamente");
            listarClientes();
            listarPedidos();
            listarSudaderas();
            cargarCombos();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }//GEN-LAST:event_jButtonModificarActionPerformed

    private void jTabbedPane1StateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_jTabbedPane1StateChanged
        // 1. Identificamos qué tabla toca ver ahora
        JTable tablaActual = obtenerTablaActiva();

        // 2. IMPORTANTE: Limpiamos AMBOS combos al cambiar de pestaña
        // Así evitamos que se queden datos de la tabla anterior
        jComboBoxCampo.removeAllItems();
        jComboBoxValor.removeAllItems();

        // 3. Si la tabla existe, llenamos el primer combo con sus columnas
        if (tablaActual != null) {
            for (int i = 0; i < tablaActual.getColumnCount(); i++) {
                jComboBoxCampo.addItem(tablaActual.getColumnName(i));
            }
        }
    }//GEN-LAST:event_jTabbedPane1StateChanged

    private void jComboBoxValorItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jComboBoxValorItemStateChanged
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBoxValorItemStateChanged

    private void jButtonFiltrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonFiltrarActionPerformed
        JTable tabla = obtenerTablaActiva();
    
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(modelo);
        tabla.setRowSorter(sorter);

        String valorABuscar = jComboBoxValor.getSelectedItem().toString();
        int columnaIndex = jComboBoxCampo.getSelectedIndex();

        sorter.setRowFilter(RowFilter.regexFilter("^" + java.util.regex.Pattern.quote(valorABuscar) + "$", columnaIndex));
    }//GEN-LAST:event_jButtonFiltrarActionPerformed

    private void jComboBoxCampoItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jComboBoxCampoItemStateChanged
        // TODO add your handling code here:
        if (evt.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
                System.out.println("DEBUG: Se ha seleccionado la columna: " + jComboBoxCampo.getSelectedItem());

                JTable tabla = obtenerTablaActiva();
                int columnaSeleccionada = jComboBoxCampo.getSelectedIndex();

                if (columnaSeleccionada == -1) return; //Si el usuario no ha seleccionado columna no hacemos nada

                jComboBoxValor.removeAllItems();

                java.util.TreeSet<String> valoresUnicos = new java.util.TreeSet<>();

                for (int i = 0; i < tabla.getRowCount(); i++) {
                    Object valor = tabla.getValueAt(i, columnaSeleccionada);
                    if (valor != null) {
                        valoresUnicos.add(valor.toString());
                    }
                }

                for (String v : valoresUnicos) {
                    jComboBoxValor.addItem(v);
                }
            }   
    }//GEN-LAST:event_jComboBoxCampoItemStateChanged

    private void jButtonAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonAgregarActionPerformed
        try {
            Connection con = Conexion.conectar();
            PreparedStatement ps;

            int pestana = jTabbedPane1.getSelectedIndex();

            if (pestana == 0) { // Cliente
                ps = con.prepareStatement("INSERT INTO cliente (nombre, apellido, email, telefono, direccion) VALUES (?, ?, ?, ?, ?)");
                ps.setString(1, jTextFieldNombreCL.getText());
                ps.setString(2, jTextFieldApellido.getText());
                ps.setString(3, jTextFieldEmail.getText());
                ps.setString(4, jTextFieldTelefono.getText());
                ps.setString(5, jTextFieldDireccion.getText());

            } else if (pestana == 1) { // Pedido
                ps = con.prepareStatement("INSERT INTO pedido (id_cliente, id_sudadera, cantidad, estado, total) VALUES (?, ?, ?, ?, ?)");
                ps.setInt(1, Integer.parseInt(jComboBoxCliente.getSelectedItem().toString().split(" - ")[0]));
                ps.setInt(2, Integer.parseInt(jComboBoxSudadera.getSelectedItem().toString().split(" - ")[0]));
                ps.setInt(3, Integer.parseInt(jTextFieldCantidad.getText()));
                ps.setString(4, jComboBoxEstado.getSelectedItem().toString());
                ps.setDouble(5, Double.parseDouble(jTextFieldTotal.getText()));

            } else { // Sudaderas
                ps = con.prepareStatement("INSERT INTO sudadera (nombre, marca, talla, color, precio, stock) VALUES (?, ?, ?, ?, ?, ?)");
                ps.setString(1, jTextFieldNombreSudadera.getText());
                ps.setString(2, jTextFieldMarca.getText());
                ps.setString(3, jComboBoxTalla.getSelectedItem().toString());
                ps.setString(4, jTextFieldColor.getText());
                ps.setString(5, jTextFieldPrecio.getText());
                ps.setString(6, jTextFieldStock.getText());
            }

            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Agregado correctamente");

            if (pestana == 0) {
                listarClientes();
            } else if (pestana == 1) {
                listarPedidos();
            } else {
                listarSudaderas();
                cargarCombos();
            }
            limpiarCampos();

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Linea: " + e.getStackTrace()[0].getLineNumber() + " - " + e.toString());
        }
    }//GEN-LAST:event_jButtonAgregarActionPerformed

    private void jButtonEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonEliminarActionPerformed
        // TODO add your handling code here:
        JTable tabla = obtenerTablaActiva();
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una fila para eliminar.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "¿Seguro que deseas eliminar este registro?", "Confirmar Eliminacion", JOptionPane.YES_NO_CANCEL_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        try (Connection con = Conexion.conectar()) {
            PreparedStatement ps;
            int pestana = jTabbedPane1.getSelectedIndex();
            switch (pestana) {
                case 0:
                    ps = con.prepareStatement("DELETE FROM cliente WHERE id_cliente=?");
                    ps.setInt(1, Integer.parseInt(tabla.getValueAt(fila, 0).toString()));
                    break;
                case 1:
                    ps = con.prepareStatement("DELETE FROM pedido WHERE id_pedido=?");
                    ps.setInt(1, Integer.parseInt(tabla.getValueAt(fila, 0).toString()));
                    break;
                default:
                    ps = con.prepareStatement("DELETE FROM sudadera WHERE id_sudadera=?");
                    ps.setInt(1, Integer.parseInt(tabla.getValueAt(fila, 0).toString()));
                    break;
            }
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Eliminado correctamente");
            listarClientes();
            listarPedidos();
            listarSudaderas();
            limpiarCampos();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }//GEN-LAST:event_jButtonEliminarActionPerformed

    /*private JTable obtenerTablaActiva() {
        int index = jTabbedPane1.getSelectedIndex();
        
        switch (index) {
            case 0:
                return jTableCliente;
            case 1:
                return jTablePedidos;
            case 2:
                return jTableSudaderas;
            default:
                return jTableCliente;
        }
    }*/
    
    /*private void actualizarComboColumnas(JTable tabla) {
        jComboBoxCampo.removeAllItems();
        int totalColumnas = tabla.getColumnCount();
        
        for (int i = 0; i < totalColumnas; i++) {
        String nombreColumna = tabla.getColumnName(i);
        jComboBoxCampo.addItem(nombreColumna);
        }
    }*/
    
    
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(VentanaPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(VentanaPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(VentanaPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(VentanaPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new VentanaPrincipal().setVisible(true);
            }
        });
    }
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonAgregar;
    private javax.swing.JButton jButtonEliminar;
    private javax.swing.JButton jButtonFiltrar;
    private javax.swing.JButton jButtonFinalizar;
    private javax.swing.JButton jButtonModificar;
    private javax.swing.JComboBox<String> jComboBoxCampo;
    private javax.swing.JComboBox<String> jComboBoxCliente;
    private javax.swing.JComboBox<String> jComboBoxEstado;
    private javax.swing.JComboBox<String> jComboBoxSudadera;
    private javax.swing.JComboBox<String> jComboBoxTalla;
    private javax.swing.JComboBox<String> jComboBoxValor;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabelApellido;
    private javax.swing.JLabel jLabelCantidad;
    private javax.swing.JLabel jLabelColor;
    private javax.swing.JLabel jLabelDireccion;
    private javax.swing.JLabel jLabelEmail;
    private javax.swing.JLabel jLabelEstado;
    private javax.swing.JLabel jLabelIDCliente;
    private javax.swing.JLabel jLabelID_Cliente;
    private javax.swing.JLabel jLabelID_Pedido;
    private javax.swing.JLabel jLabelIdSudadera;
    private javax.swing.JLabel jLabelMarca;
    private javax.swing.JLabel jLabelNombreCL;
    private javax.swing.JLabel jLabelNombreSudadera;
    private javax.swing.JLabel jLabelPrecio;
    private javax.swing.JLabel jLabelStock;
    private javax.swing.JLabel jLabelSudadera;
    private javax.swing.JLabel jLabelTalla;
    private javax.swing.JLabel jLabelTelefono;
    private javax.swing.JLabel jLabelTotal;
    private javax.swing.JPanel jPanelCliente;
    private javax.swing.JPanel jPanelPedido;
    private javax.swing.JPanel jPanelSudaderas;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable jTableCliente;
    private javax.swing.JTable jTablePedidos;
    private javax.swing.JTable jTableSudaderas;
    private javax.swing.JTextField jTextFieldApellido;
    private javax.swing.JTextField jTextFieldCantidad;
    private javax.swing.JTextField jTextFieldColor;
    private javax.swing.JTextField jTextFieldDireccion;
    private javax.swing.JTextField jTextFieldEmail;
    private javax.swing.JTextField jTextFieldEstado;
    private javax.swing.JTextField jTextFieldId;
    private javax.swing.JTextField jTextFieldIdPedido;
    private javax.swing.JTextField jTextFieldIdSudadera;
    private javax.swing.JTextField jTextFieldMarca;
    private javax.swing.JTextField jTextFieldNombreCL;
    private javax.swing.JTextField jTextFieldNombreSudadera;
    private javax.swing.JTextField jTextFieldPrecio;
    private javax.swing.JTextField jTextFieldStock;
    private javax.swing.JTextField jTextFieldTelefono;
    private javax.swing.JTextField jTextFieldTotal;
    // End of variables declaration//GEN-END:variables
}
