package view;

import java.awt.EventQueue;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;

import controller.logic_view_principal;

public class view_principal extends JFrame {
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	public JButton btn_generar;
	public JTextArea txt_resultado;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					view_principal frame = new view_principal();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public view_principal() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1000, 600);
		setTitle("Notas por docente");
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		btn_generar = new JButton("GENERAR NOTAS");
		btn_generar.setBounds(10, 11, 160, 25);
		contentPane.add(btn_generar);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 47, 964, 503);
		contentPane.add(scrollPane);

		txt_resultado = new JTextArea();
		txt_resultado.setEditable(false);
		txt_resultado.setFont(new Font("Monospaced", Font.PLAIN, 12));
		scrollPane.setViewportView(txt_resultado);

		new logic_view_principal(this);
	}
}
