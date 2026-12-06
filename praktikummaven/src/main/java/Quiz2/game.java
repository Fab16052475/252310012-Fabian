package Quiz2;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class game extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	int skorPlayer = 0;
    int skorKomputer = 0;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					game frame = new game();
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
	public game() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 402, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("SKOR");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblNewLabel.setBounds(175, 11, 38, 14);
		contentPane.add(lblNewLabel);
		
		JLabel lblSkorPlayer = new JLabel("0");
		lblSkorPlayer.setBounds(149, 49, 11, 14);
		contentPane.add(lblSkorPlayer);
		
		JLabel lblNewLabel_2 = new JLabel("-");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblNewLabel_2.setBounds(185, 47, 11, 14);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblPilihanPlayer = new JLabel("");
		lblPilihanPlayer.setBounds(133, 148, 64, 14);
		contentPane.add(lblPilihanPlayer);
		
		JLabel lblNewLabel_4 = new JLabel("KOMPUTER");
		lblNewLabel_4.setBounds(315, 49, 63, 14);
		contentPane.add(lblNewLabel_4);
		
		JLabel lblSkorKomputer = new JLabel("0");
		lblSkorKomputer.setBounds(224, 49, 11, 14);
		contentPane.add(lblSkorKomputer);
		
		JLabel lblNewLabel_6 = new JLabel("PLAYER");
		lblNewLabel_6.setBounds(24, 49, 48, 14);
		contentPane.add(lblNewLabel_6);
		
		JLabel lblPilihanKomputer = new JLabel("");
		lblPilihanKomputer.setBounds(214, 148, 63, 14);
		contentPane.add(lblPilihanKomputer);
		
		JButton btnBatu = new JButton("BATU");
		btnBatu.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String[] daftar = {"batu", "gunting", "kertas"};
				String komp = daftar[new java.util.Random().nextInt(3)];
				String hasil = "";

				if (komp.equals("batu")) hasil = "DRAW";
				else if (komp.equals("gunting")) { hasil = "PLAYER WINS"; skorPlayer++; }
				else { hasil = "COMPUTER WINS"; skorKomputer++; }

				javax.swing.JOptionPane.showMessageDialog(contentPane, hasil);
				lblPilihanPlayer.setText("batu");
				lblPilihanKomputer.setText(komp);
				lblSkorPlayer.setText("" + skorPlayer);
				lblSkorKomputer.setText("" + skorKomputer);
			}
		});
		btnBatu.setBackground(new Color(192, 192, 192));
		btnBatu.setBounds(24, 86, 88, 22);
		contentPane.add(btnBatu);
		
		JButton btnGunting = new JButton("GUNTING");
		btnGunting.setBackground(new Color(192, 192, 192));
		btnGunting.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String[] daftar = {"batu", "gunting", "kertas"};
				String komp = daftar[new java.util.Random().nextInt(3)];
				String hasil = "";

				if (komp.equals("gunting")) hasil = "DRAW";
				else if (komp.equals("kertas")) { hasil = "PLAYER WINS"; skorPlayer++; }
				else { hasil = "COMPUTER WINS"; skorKomputer++; }

				javax.swing.JOptionPane.showMessageDialog(contentPane, hasil);
				lblPilihanPlayer.setText("gunting");
				lblPilihanKomputer.setText(komp);
				lblSkorPlayer.setText("" + skorPlayer);
				lblSkorKomputer.setText("" + skorKomputer);
			}
		});
		btnGunting.setBounds(24, 140, 88, 22);
		contentPane.add(btnGunting);
		
		JButton btnKertas = new JButton("KERTAS");
		btnKertas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String[] daftar = {"batu", "gunting", "kertas"};
				String komp = daftar[new java.util.Random().nextInt(3)];
				String hasil = "";

				if (komp.equals("kertas")) hasil = "DRAW";
				else if (komp.equals("batu")) { hasil = "PLAYER WINS"; skorPlayer++; }
				else { hasil = "COMPUTER WINS"; skorKomputer++; }

				javax.swing.JOptionPane.showMessageDialog(contentPane, hasil);
				lblPilihanPlayer.setText("kertas");
				lblPilihanKomputer.setText(komp);
				lblSkorPlayer.setText("" + skorPlayer);
				lblSkorKomputer.setText("" + skorKomputer);
			}
		});
		btnKertas.setBackground(new Color(192, 192, 192));
		btnKertas.setBounds(24, 192, 88, 22);
		contentPane.add(btnKertas);

	}
}
