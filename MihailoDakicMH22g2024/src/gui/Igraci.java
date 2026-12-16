package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.DefaultComboBoxModel;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Igraci extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textFieldInput;
	private final DefaultListModel<String> dlm = new DefaultListModel<String>();
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Igraci frame = new Igraci();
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
	public Igraci() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 870, 574);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 240, 245));
		contentPane.add(panel, BorderLayout.NORTH);
		
		JLabel lblNewLabel = new JLabel("Forma za dodavanje igraca");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 22));
		panel.add(lblNewLabel);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(new Color(255, 240, 245));
		contentPane.add(panel_1, BorderLayout.SOUTH);
		
		JButton btnNewButton = new JButton("Dodavanje igraca");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DlgIgraci dlg = new DlgIgraci();
				dlg.setVisible(true);
				if(dlg.isValid()) {
					String igraci = dlg.getTextFieldIme().getText() + " " + dlg.getTextFieldPrezime().getText();
					dlm.add(0,  igraci);
				}
			}
		});
		panel_1.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Izmena igraca");
		panel_1.add(btnNewButton_1);
		
		JPanel panel_2 = new JPanel();
		panel_2.setBackground(new Color(250, 250, 210));
		contentPane.add(panel_2, BorderLayout.CENTER);
		GridBagLayout gbl_panel_2 = new GridBagLayout();
		gbl_panel_2.columnWidths = new int[]{40, 0, 0, 10, 10, 0, 20, 0, 40, 0};
		gbl_panel_2.rowHeights = new int[]{40, 0, 20, 0, 20, 0, 0, 20, 0, 40, 0};
		gbl_panel_2.columnWeights = new double[]{0.0, 0.0, 1.0, 0.0, 0.0, 1.0, 0.0, 1.0, 0.0, Double.MIN_VALUE};
		gbl_panel_2.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};
		panel_2.setLayout(gbl_panel_2);
		
		JButton btnMbappe = new JButton("Kylian Mbappe");
		btnMbappe.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dlm.add(0,  btnMbappe.getText());
			}
		});
		GridBagConstraints gbc_btnMbappe = new GridBagConstraints();
		gbc_btnMbappe.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnMbappe.insets = new Insets(0, 0, 5, 5);
		gbc_btnMbappe.gridx = 2;
		gbc_btnMbappe.gridy = 1;
		panel_2.add(btnMbappe, gbc_btnMbappe);
		
		JLabel lblMbappe = new JLabel("Kylian Mbappe");
		GridBagConstraints gbc_lblMbappe = new GridBagConstraints();
		gbc_lblMbappe.insets = new Insets(0, 0, 5, 5);
		gbc_lblMbappe.gridx = 5;
		gbc_lblMbappe.gridy = 1;
		panel_2.add(lblMbappe, gbc_lblMbappe);
		
		JScrollPane scrollPane = new JScrollPane();
		GridBagConstraints gbc_scrollPane = new GridBagConstraints();
		gbc_scrollPane.gridheight = 5;
		gbc_scrollPane.insets = new Insets(0, 0, 5, 5);
		gbc_scrollPane.fill = GridBagConstraints.BOTH;
		gbc_scrollPane.gridx = 7;
		gbc_scrollPane.gridy = 1;
		panel_2.add(scrollPane, gbc_scrollPane);
		
		JList<String> list = new JList<String>();
		list.setModel(dlm);
		scrollPane.setViewportView(list);
		
		JButton btnHaaland = new JButton("Erling Haaland");
		btnHaaland.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dlm.add(0,  btnHaaland.getText());
			}
		});
		GridBagConstraints gbc_btnHaaland = new GridBagConstraints();
		gbc_btnHaaland.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnHaaland.insets = new Insets(0, 0, 5, 5);
		gbc_btnHaaland.gridx = 2;
		gbc_btnHaaland.gridy = 3;
		panel_2.add(btnHaaland, gbc_btnHaaland);
		
		JLabel lblHaaland = new JLabel("Erling Haaland");
		GridBagConstraints gbc_lblHaaland = new GridBagConstraints();
		gbc_lblHaaland.insets = new Insets(0, 0, 5, 5);
		gbc_lblHaaland.gridx = 5;
		gbc_lblHaaland.gridy = 3;
		panel_2.add(lblHaaland, gbc_lblHaaland);
		
		JButton btnKane = new JButton("Hary Kane");
		btnKane.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dlm.add(0,  btnKane.getText());
			}
		});
		GridBagConstraints gbc_btnKane = new GridBagConstraints();
		gbc_btnKane.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnKane.insets = new Insets(0, 0, 5, 5);
		gbc_btnKane.gridx = 2;
		gbc_btnKane.gridy = 5;
		panel_2.add(btnKane, gbc_btnKane);
		
		JLabel lblKane = new JLabel("Hary Kane");
		GridBagConstraints gbc_lblKane = new GridBagConstraints();
		gbc_lblKane.insets = new Insets(0, 0, 5, 5);
		gbc_lblKane.gridx = 5;
		gbc_lblKane.gridy = 5;
		panel_2.add(lblKane, gbc_lblKane);
		
		textFieldInput = new JTextField();
		textFieldInput.addKeyListener(new KeyAdapter() {
			@Override
			public void keyTyped(KeyEvent e) {
				char key = e.getKeyChar();
				if(!( (key >= 'A' && key <= 'Z') || (key >= 'a' && key <= 'z') || key == KeyEvent.VK_SPACE || key == KeyEvent.VK_ENTER)) {
					e.consume(); 
				}else if(key == KeyEvent.VK_ENTER) {
					dlm.add(0,  textFieldInput.getText().strip());
					textFieldInput.setText("");
				}
			}
		});
		JCheckBox chckbxDozvoljenUnos = new JCheckBox("Dozvoljen unos");
		chckbxDozvoljenUnos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(chckbxDozvoljenUnos.isSelected()) {
					textFieldInput.setEnabled(true);
				}else {
					textFieldInput.setEnabled(false);
				}
			}
		});
		GridBagConstraints gbc_chckbxDozvoljenUnos = new GridBagConstraints();
		gbc_chckbxDozvoljenUnos.insets = new Insets(0, 0, 5, 5);
		gbc_chckbxDozvoljenUnos.gridx = 2;
		gbc_chckbxDozvoljenUnos.gridy = 6;
		panel_2.add(chckbxDozvoljenUnos, gbc_chckbxDozvoljenUnos);
		
		
		textFieldInput.setEnabled(false);
		GridBagConstraints gbc_textFieldInput = new GridBagConstraints();
		gbc_textFieldInput.insets = new Insets(0, 0, 5, 5);
		gbc_textFieldInput.fill = GridBagConstraints.HORIZONTAL;
		gbc_textFieldInput.gridx = 5;
		gbc_textFieldInput.gridy = 6;
		panel_2.add(textFieldInput, gbc_textFieldInput);
		textFieldInput.setColumns(10);
		
		JButton btnClear = new JButton("Ocisti listu");
		btnClear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dlm.clear();
			}
		});
		GridBagConstraints gbc_btnClear = new GridBagConstraints();
		gbc_btnClear.insets = new Insets(0, 0, 5, 5);
		gbc_btnClear.anchor = GridBagConstraints.EAST;
		gbc_btnClear.gridx = 7;
		gbc_btnClear.gridy = 6;
		panel_2.add(btnClear, gbc_btnClear);
		
		JComboBox<String> comboBox = new JComboBox<String>();
		comboBox.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dlm.add(0,  comboBox.getSelectedItem().toString());
			}
		});
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Kevin De bruyne", "Muhammed Salah", "Jamal Musiala", "Messi"}));
		GridBagConstraints gbc_comboBox = new GridBagConstraints();
		gbc_comboBox.insets = new Insets(0, 0, 5, 5);
		gbc_comboBox.fill = GridBagConstraints.HORIZONTAL;
		gbc_comboBox.gridx = 5;
		gbc_comboBox.gridy = 8;
		panel_2.add(comboBox, gbc_comboBox);

	}

}
