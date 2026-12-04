package q3;

import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;

import q1.Login;
import q2.Doctormain;
import q2.Patientmain;
import q3.operationimpl.Docoperationimpl;
import q3.operationimpl.Patientoperationimpl;

abstract class SwingEA extends MouseAdapter implements ActionListener, ItemListener {
	@Override
	public void actionPerformed(ActionEvent e) {
	}

	@Override
	public void itemStateChanged(ItemEvent e) {
	}
}

public class Main extends Login {
	public static void main(String[] args) {
		JFrame frame = new JFrame("Master Page");
		JMenuBar jMenuBar = new JMenuBar();
		JMenu home = new JMenu("Home");
		JMenu doctor = new JMenu("Doctor");
		JMenu patient = new JMenu("Patient");
		JMenu accountants = new JMenu("Accountants");

		jMenuBar.add(home);
		jMenuBar.add(doctor);
		jMenuBar.add(patient);
		jMenuBar.add(accountants);

		// home
		JMenuItem about = new JMenuItem("About us");
		about.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				System.out.println("About us");
			}
		});
		JMenuItem service = new JMenuItem("Services");
		service.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				System.out.println("Service Page");
			}
		});
		JMenuItem loc = new JMenuItem("Location");
		loc.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				System.out.println("Location Page");
			}
		});
		JMenuItem exit = new JMenuItem("Exit");
		home.add(about);
		home.add(service);
		home.add(loc);
		home.add(exit);

		// doctor
		JMenuItem info = new JMenuItem("Doctor Info");

		JMenuItem reg = new JMenuItem("Doctor Registration");
		JMenuItem pay = new JMenuItem("Payment");
		doctor.add(info);
		doctor.add(reg);
		doctor.add(pay);

		// patient
		JMenuItem detail = new JMenuItem("Patient Details");
		JMenu bill = new JMenu("Billing");
		JMenuItem patientreg = new JMenuItem("Registration");

		patient.add(detail);
		patient.add(bill);
		patient.add(patientreg);

		// billing
		JMenuItem gst = new JMenuItem("With GST");
		gst.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				System.out.println("SGST CGST");
			}
		});
		bill.add(gst);

		// acc
		JMenuItem ngo = new JMenuItem("NGO Accounts");
		ngo.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				System.out.println("Accounts NGO Page");
			}
		});
		JMenuItem billpaydetails = new JMenuItem("Payment Details");
		billpaydetails.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				System.out.println("Payment Page");
			}
		});
		accountants.add(ngo);
		accountants.add(billpaydetails);

		frame.setJMenuBar(jMenuBar);

		CardLayout cardLayout = new CardLayout();
		JPanel mainContainer = new JPanel(cardLayout);

		mainContainer.add(Login.getLoginMethod(), "LOGIN");
		mainContainer.add(q2.Doctormain.getSignUpPanel(), "REGISTER");
		mainContainer.add(q2.Patientmain.getSignUpPanel(), "PATIENT_REGISTER");

		frame.setLayout(new BorderLayout());
		frame.add(mainContainer, BorderLayout.CENTER);

		reg.addActionListener(new SwingEA() {
			@Override
			public void actionPerformed(ActionEvent e) {
				cardLayout.show(mainContainer, "REGISTER");
			}
		});

		patientreg.addActionListener(new SwingEA() {
			@Override
			public void actionPerformed(ActionEvent e) {
				cardLayout.show(mainContainer, "PATIENT_REGISTER");
			}
		});

		home.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				cardLayout.show(mainContainer, "LOGIN");
			}
		});

		exit.addActionListener(new SwingEA() {
			@Override
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		info.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				mainContainer.add(new Docoperationimpl().getDoctorInfoPanel(), "DOC_INFO");
				cardLayout.show(mainContainer, "DOC_INFO");
			}
		});
		detail.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				mainContainer.add(new Patientoperationimpl().getPatientInfoPanel(), "PATIENT_INFO");
				cardLayout.show(mainContainer, "PATIENT_INFO");
			}
		});

		frame.setDefaultCloseOperation(EXIT_ON_CLOSE);
		frame.setSize(500, 450);
		frame.setVisible(true);
	}
}
