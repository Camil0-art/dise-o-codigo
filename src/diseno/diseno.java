package diseno;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JPasswordField;
import javax.swing.JToggleButton;
import javax.swing.SwingConstants;
import javax.swing.JTextField;

public class diseno extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel panel;
	private JPasswordField contenedor;
	private JTextField textField;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					diseno frame = new diseno();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public diseno() {

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);

		panel = new JPanel();
		panel.setBackground(new Color(25, 35, 70));
		panel.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(panel); // panel es la pantalla //
		panel.setLayout(null);

		// titulo de actividad//
		JLabel titulo = new JLabel("ACTIVIDAD DE CONTEXTUALIZACION 3.1");
		titulo.setForeground(Color.WHITE);
		titulo.setBounds(122, 0, 221, 20);
		titulo.setFont(new Font("Tahoma", Font.BOLD, 11));
		panel.add(titulo); // se agrega tiulo al panel //
		
		
		JLabel casotitulo = new JLabel("CASO 15: CONTROL  DE ACCESO");
		casotitulo.setFont(new Font("Tahoma", Font.BOLD, 11));
		casotitulo.setHorizontalAlignment(SwingConstants.CENTER); // el texto que se encuentra en ese componente quede centrado //
		casotitulo.setForeground(new Color(255, 255, 255));
		casotitulo.setBounds(143, 28, 180, 14);
		panel.add(casotitulo); // se agrega el subtitulo al panel //
		
		// TITULO DE LA ACTIVIDAD Y NOMBRE DE LA ACTIVIDAD //
		
		

		// subtitulo //
		JLabel subtitulo = new JLabel("CONTROL DE ACCESO");
		subtitulo.setForeground(Color.WHITE);
		subtitulo.setHorizontalAlignment(SwingConstants.CENTER); // el texto que se encuentra en ese componente quede centrado //
		subtitulo.setBounds(122, 53, 210, 25);
		subtitulo.setFont(new Font("Tahoma", Font.BOLD, 14));
		panel.add(subtitulo);
		
		
		// texto del usuario //
		JLabel usuario = new JLabel("Usuario:");
		usuario.setForeground(Color.WHITE);
		usuario.setFont(new Font("Tahoma", Font.BOLD, 12));
		usuario.setBounds(53, 94, 80, 20);
		panel.add(usuario);
		

		// texto de la contraseña //
		JLabel contraseña = new JLabel("Contraseña:");
		contraseña.setForeground(Color.WHITE);
		contraseña.setBounds(53, 138, 80, 20);
		contraseña.setFont(new Font("Tahoma", Font.BOLD, 12));
		panel.add(contraseña); // se agrega el texto al panel //

		// campo de la contraseña //
		contenedor = new JPasswordField(); // contenedor el componente para añadir la contraseña //
		contenedor.setForeground(Color.BLACK);
		contenedor.setBackground(Color.WHITE);
		contenedor.setBounds(143, 137, 180, 25);
		panel.add(contenedor); // se agrega contenedor al panel //

		// boton contraseña //
		JToggleButton btoncontraseña = new JToggleButton("Mostrar Contraseña");
		btoncontraseña.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 11)); // configuracion del font //
		btoncontraseña.setBounds(153, 173, 160, 30);
		panel.add(btoncontraseña);
		
		textField = new JTextField();
		textField.setHorizontalAlignment(SwingConstants.LEFT); // el texto que se encuentra en ese componente quede en toda la izquierda //
		textField.setBounds(143, 89, 180, 25);
		panel.add(textField);
		textField.setColumns(10);
		

		// accion del boton //
		btoncontraseña.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				if (btoncontraseña.isSelected()) {

				    contenedor.setEchoChar((char) 0);
				    btoncontraseña.setText("Ocultar Contraseña");
				    subtitulo.setText("CONTRASEÑA VISIBLE");

				    // Fondo azul //
				    panel.setBackground(new Color(20, 90, 110));

				} else {

				    contenedor.setEchoChar('•');
				    btoncontraseña.setText("Mostrar Contraseña");
				    subtitulo.setText("CONTROL DE ACCESO");

				    // Fondo azul oscuro //
				    panel.setBackground(new Color(25, 35, 70));
				}
			}
		});
	}
}