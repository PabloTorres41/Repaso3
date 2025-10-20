import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;

public class Ventana {
    // ---- Panel raíz ----
    private JPanel Principal;

    // ---- Entradas de usuario ----
    private JTextField txtCedula;            // cédula (int)
    private JComboBox<String> cboPelicula;   // PIRATAS, NARUTO, ANTMAN
    private JTextField txtEntradas;          // 1..5

    // ---- Botones ----
    private JButton btnComprar;
    private JButton btnListar;

    // ---- Área de listado ----
    private JTextArea txtListar;

    // ---- Labels: vendidas / disponibles / total por película ----
    private JLabel lblVendidasPiratas;
    private JLabel lblVendidasNaruto;
    private JLabel lblVendidasAntman;

    private JLabel lblDispPiratas;
    private JLabel lblDispNaruto;
    private JLabel lblDispAntman;

    private JLabel lblTotalPiratas;
    private JLabel lblTotalNaruto;
    private JLabel lblTotalAntman;

    // ---- Lógica ----
    private final ColaCine cola = new ColaCine();

    public Ventana() {
        // Modelos/estado inicial
        cboPelicula.setModel(new DefaultComboBoxModel<>(new String[]{"PIRATAS", "NARUTO", "ANTMAN"}));

        txtListar.setEditable(false);
        txtListar.setLineWrap(true);
        txtListar.setWrapStyleWord(true);

        actualizarLabels();

        // --- Botón LISTAR ---
        btnListar.addActionListener(e -> txtListar.setText(cola.toString()));

        // --- Botón COMPRAR ---
        btnComprar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String cedulaTexto = (txtCedula.getText() != null) ? txtCedula.getText().trim() : "";
                String pelicula    = cboPelicula.getSelectedItem().toString();
                String entradasStr = (txtEntradas.getText() != null) ? txtEntradas.getText().trim() : "";

                // 1) cédula obligatoria y numérica
                if (cedulaTexto.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Ingrese la cédula del cliente.");
                    return;
                }
                int cedula;
                try {
                    cedula = Integer.parseInt(cedulaTexto);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Ingrese una cédula numérica válida (solo dígitos).");
                    return;
                }

                // 2) cédula única global
                if (cola.cedulasYaRegistradas(cedula)) {
                    JOptionPane.showMessageDialog(null, "La cédula ya fue registrada en una compra anterior.");
                    return;
                }

                // 3) entradas 1..5
                int entradas;
                try {
                    entradas = Integer.parseInt(entradasStr);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Ingrese un número válido de entradas (1 a 5).");
                    return;
                }
                if (entradas < 1 || entradas > 5) {
                    JOptionPane.showMessageDialog(null, "La compra debe ser entre 1 y 5 entradas.");
                    return;
                }

                // 4) capacidad por película (17 por cada una)
                int disponibles = cola.disponibles(pelicula);
                if (entradas > disponibles) {
                    JOptionPane.showMessageDialog(null,
                            "No hay suficientes asientos para " + pelicula + ". Disponibles: " + disponibles);
                    return;
                }

                // 5) registrar compra
                Comprar compra = new Comprar(pelicula, cedula, entradas, ColaCine.PRECIO);
                cola.encolarCompra(compra);

                // 6) refrescar UI
                actualizarLabels();
                txtListar.setText(cola.toString());
                JOptionPane.showMessageDialog(null, "Compra registrada correctamente.");
            }
        });

        // Mantener el mismo estilo de tu ejemplo
        txtListar.addComponentListener(new ComponentAdapter() {});
        lblTotalPiratas.addComponentListener(new ComponentAdapter() {});
    }

    // ---- Actualiza labels desde ColaCine ----
    private void actualizarLabels() {
        lblVendidasPiratas.setText("PIRATAS - Vendidas: " + cola.getVendidas("PIRATAS"));
        lblVendidasNaruto.setText("NARUTO  - Vendidas: " + cola.getVendidas("NARUTO"));
        lblVendidasAntman.setText("ANTMAN  - Vendidas: " + cola.getVendidas("ANTMAN"));

        lblDispPiratas.setText("Disponibles: " + cola.disponibles("PIRATAS"));
        lblDispNaruto.setText("Disponibles: " + cola.disponibles("NARUTO"));
        lblDispAntman.setText("Disponibles: " + cola.disponibles("ANTMAN"));

        lblTotalPiratas.setText("Total PIRATAS: $" + String.format("%.2f", cola.getTotal("PIRATAS")));
        lblTotalNaruto.setText("Total NARUTO:  $" + String.format("%.2f", cola.getTotal("NARUTO")));
        lblTotalAntman.setText("Total ANTMAN:  $" + String.format("%.2f", cola.getTotal("ANTMAN")));
    }

    // ---- Main para lanzar la ventana ----
    public static void main(String[] args) {
        JFrame frame = new JFrame("Cine - Ventas");
        frame.setContentPane(new Ventana().Principal);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
