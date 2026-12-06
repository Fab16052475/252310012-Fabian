package praktium8;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextArea;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class AppWindow extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPanel;
	private JTextField usernameField;
	private JTextField passwordField;
	
	private String username = "fabian maulana";
	private String password = "admin123";

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AppWindow frame = new AppWindow();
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
	public AppWindow() {
		getContentPane().setBackground(new Color(128, 0, 255));
		getContentPane().setLayout(null);
		
		JLabel usernameField = new JLabel("Username");
		usernameField.setForeground(new Color(255, 255, 255));
		usernameField.setBounds(39, 37, 69, 14);
		getContentPane().add(usernameField);
		
		textField = new JTextField();
		textField.setBounds(132, 34, 96, 20);
		getContentPane().add(textField);
		textField.setColumns(10);
		
		JLabel passwordField = new JLabel("Password");
		passwordField.setForeground(new Color(255, 255, 255));
		passwordField.setBounds(39, 90, 69, 14);
		getContentPane().add(passwordField);
		
		usernameField = new usernameField();
		usernameField.setBounds(132, 87, 96, 20);
		getContentPane().add(usernameField);
		usernameField.setColumns(10);
		
		JButton btnNewButton = new JButton("Login");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent args) {
				handlelogin();
			}
		});
		btnNewButton.setBounds(39, 173, 88, 22);
		getContentPane().add(btnNewButton);
		setForeground(new Color(255, 128, 255));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 382);

	}
	private void handlelogin() {
		String inputUsername = usernameField.getText();
		String inputPassword = new String(PasswordField.getPassword());
		
		if (inputUsername.equals(username) && inputPassword.equals(password)) {
			jop.showMessageDialog(contenPane, "Kredensial salah");
		}
	}
}
