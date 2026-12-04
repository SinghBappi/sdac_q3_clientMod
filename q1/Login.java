package q1;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Map;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

import q3.operationimpl.Docoperationimpl;
import q3.operationimpl.Patientoperationimpl;

public class Login {
	static String logincontainer, passwordcontainer;

	public static JPanel getLoginMethod() {
//		JFrame panel = new JFrame("Login Page");
		// declarations
		JPanel panel = new JPanel(new FlowLayout());
//		panel.setBackground(Color.green);
		JLabel loginlabel = new JLabel("Login id");
		JLabel passlabel = new JLabel("Password");
		JTextField loginfield = new JTextField(10);
		JPasswordField passfield = new JPasswordField(10);
		JRadioButton doctorRadio = new JRadioButton("Doctor");
		JRadioButton patientRadio = new JRadioButton("Patient");
		ButtonGroup roleGroup = new ButtonGroup();
		roleGroup.add(doctorRadio);
		roleGroup.add(patientRadio);
		JButton submit = new JButton("Submit");
		JButton reset = new JButton("Reset");

		// action listeners

		submit.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
//			System.out.println(loginfield.getText());

				logincontainer = loginfield.getText();
				passwordcontainer = new String(passfield.getPassword());
//				System.out.println("Login id:" + logincontainer + "\n" + "Password is:" + passwordcontainer);
				if ((logincontainer.equals("SDAC") && (passwordcontainer.equals("SDAC")))) {
					System.out.println("admin login");
//					frame.dispose();

				} else if (doctorRadio.isSelected()) {
					Map<String, String> db = new Docoperationimpl().loadFromDb();
					if (db.containsKey(logincontainer) && db.get(logincontainer).equals(passwordcontainer)) {
						System.out.println("Welcome " + logincontainer);
						JOptionPane.showMessageDialog(panel, "Welcome " + logincontainer);
					} else {
						System.out.println("Invalid input");
						JOptionPane.showMessageDialog(panel, "Invalid input");
					}
				} else if (patientRadio.isSelected()) {
					Map<String, String> db = new Patientoperationimpl().loadFromDb();
					if (db.containsKey(logincontainer) && db.get(logincontainer).equals(passwordcontainer)) {
						System.out.println("Welcome " + logincontainer);
						JOptionPane.showMessageDialog(panel, "Welcome " + logincontainer);
					} else {
						System.out.println("Invalid Patient credentials");
						JOptionPane.showMessageDialog(panel, "Invalid input");
					}
				} else {
					System.out.println(logincontainer + " user");
					JOptionPane.showMessageDialog(panel, "Please be Doctor or Patent");
				}

			}

		});

		reset.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				loginfield.setText(null);
				passfield.setText(null);
				roleGroup.clearSelection();

			}
		});

//	panel.setLayout(null);
		// settings
//		panel.setLayout(new FlowLayout());

		// addings
		panel.add(doctorRadio);
		panel.add(patientRadio);
		panel.add(loginlabel);
		panel.add(loginfield);
		panel.add(passlabel);
		panel.add(passfield);
		panel.add(submit);
		panel.add(reset);
		panel.setSize(500, 300);
		return panel;
//		panel.add(panel);

//		panel.setDefaultCloseOperation(panel.EXIT_ON_CLOSE);
//		panel.setVisible(true);

		// TODO Auto-generated method stub

	}

	public static void loginMethod() {
		JFrame frame = new JFrame("Login Page");
		frame.setLayout(new FlowLayout());
		frame.add(getLoginMethod());
		frame.setDefaultCloseOperation(frame.EXIT_ON_CLOSE);
		frame.setSize(500, 300);
		frame.setVisible(true);
		// TODO Auto-generated method stub

	}

	public static void main(String[] args) {
		loginMethod();

	}
}
