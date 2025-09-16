package vista;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.CardLayout;
import javax.swing.JDesktopPane;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JTextField;
import java.awt.Font;

public class GUIFactura extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	public JTextField txt_cargoFIjo;
	public JTextField txt_costoConsumo;
	public JTextField txt_consumo;
	public JTextField txt_idusuario;
	public JComboBox cbo_lectura;
	public JButton btn_factura;
	public JLabel lbl_total;
	public JTextField txt_exedente;
	private JLabel lblNewLabel_3;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					GUIFactura frame = new GUIFactura();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public GUIFactura() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 915, 557);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new CardLayout(0, 0));
		
		JDesktopPane desktopPane = new JDesktopPane();
		contentPane.add(desktopPane, "name_821571372916100");
		
		btn_factura = new JButton("");
		btn_factura.setIcon(new ImageIcon("C:\\Users\\Windows 11\\Documents\\Facultad\\LP 1\\img\\icons8-impresora-48.png"));
		btn_factura.setBounds(378, 407, 118, 57);
		desktopPane.add(btn_factura);
		
		cbo_lectura = new JComboBox();
		cbo_lectura.setBounds(354, 124, 171, 22);
		desktopPane.add(cbo_lectura);
		
		JLabel lblNewLabel = new JLabel("Lectura:");
		lblNewLabel.setBounds(268, 128, 59, 14);
		desktopPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Cargo fijo:");
		lblNewLabel_1.setBounds(255, 216, 72, 14);
		desktopPane.add(lblNewLabel_1);
		
		txt_cargoFIjo = new JTextField();
		txt_cargoFIjo.setBounds(354, 213, 171, 20);
		desktopPane.add(txt_cargoFIjo);
		txt_cargoFIjo.setColumns(10);
		
		JLabel lblNewLabel_2 = new JLabel("Costo consumo:");
		lblNewLabel_2.setBounds(227, 263, 100, 14);
		desktopPane.add(lblNewLabel_2);
		
		txt_costoConsumo = new JTextField();
		txt_costoConsumo.setBounds(354, 260, 171, 20);
		desktopPane.add(txt_costoConsumo);
		txt_costoConsumo.setColumns(10);
		
		JLabel lblNewLabel_4 = new JLabel("Total:");
		lblNewLabel_4.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblNewLabel_4.setBounds(378, 362, 46, 14);
		desktopPane.add(lblNewLabel_4);
		
		lbl_total = new JLabel("0");
		lbl_total.setFont(new Font("Tahoma", Font.BOLD, 14));
		lbl_total.setBounds(434, 362, 91, 14);
		desktopPane.add(lbl_total);
		
		JLabel lblNewLabel_5 = new JLabel("Consumo (M3):");
		lblNewLabel_5.setBounds(241, 170, 86, 14);
		desktopPane.add(lblNewLabel_5);
		
		txt_consumo = new JTextField();
		txt_consumo.setBounds(354, 167, 171, 20);
		desktopPane.add(txt_consumo);
		txt_consumo.setColumns(10);
		
		txt_idusuario = new JTextField();
		txt_idusuario.setBounds(36, 477, 86, 20);
		desktopPane.add(txt_idusuario);
		txt_idusuario.setColumns(10);
		
		txt_exedente = new JTextField();
		txt_exedente.setBounds(354, 304, 171, 20);
		desktopPane.add(txt_exedente);
		txt_exedente.setColumns(10);
		
		lblNewLabel_3 = new JLabel("Exedente:");
		lblNewLabel_3.setBounds(255, 307, 59, 14);
		desktopPane.add(lblNewLabel_3);

	}
}
