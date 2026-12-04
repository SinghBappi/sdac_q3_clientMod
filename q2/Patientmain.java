package q2;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Vector;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import q3.db.Conectionn;
import q3.operationimpl.Patientoperationimpl;
import q3.pojo.PatentPojo;

public class Patientmain {
	static String name, contact, mobile, gender, comment, city, skills = "";
	static String photoPath = "";

	public static JPanel getSignUpPanel() {
		PatentPojo PatentPojo = new PatentPojo();

		JPanel jPanel = new JPanel(new FlowLayout());

		JLabel lname = new JLabel("Name:");
		JLabel lcontact = new JLabel("contact");
		JLabel lmobile = new JLabel("mobile/password");
		JLabel lgender = new JLabel("gender");
		JLabel lskills = new JLabel("Skills:");
		JLabel lcomment = new JLabel("comment");
		JLabel lcity = new JLabel("city");

		JButton submit = new JButton("Submit");
		JButton reset = new JButton("Reset");
		JButton btnPhoto = new JButton("Upload Photo");

		JTextField tfname = new JTextField(10);
		JTextField tfcontact = new JTextField(10);
		JTextField tfmobile = new JTextField(10);

		JTextArea jcomment = new JTextArea(4, 7);

		JRadioButton male = new JRadioButton("male");
		JRadioButton female = new JRadioButton("female");

		ButtonGroup radiogrp = new ButtonGroup();
		radiogrp.add(male);
		radiogrp.add(female);

		JCheckBox cbJava = new JCheckBox("Java");
		JCheckBox cbPython = new JCheckBox("Python");
		JCheckBox cbUpdate = new JCheckBox("Update");
		JCheckBox cbDelete = new JCheckBox("Delete");

		Vector<String> cities = new Vector<String>();
		cities.add("mumbai");
		cities.add("banglore");
		cities.add("nagpur");
		cities.add("kashmir");
		JComboBox<String> share = new JComboBox<>(cities);

		ItemListener radioListener = new ItemListener() {
			@Override
			public void itemStateChanged(ItemEvent e) {
				if (e.getStateChange() == ItemEvent.SELECTED) {
					JRadioButton selected = (JRadioButton) e.getItem();
					System.out.println("Gender changed to: " + selected.getText());
				}
			}
		};
		male.addItemListener(radioListener);
		female.addItemListener(radioListener);

		ItemListener skillListener = new ItemListener() {
			@Override
			public void itemStateChanged(ItemEvent e) {
				JCheckBox cb = (JCheckBox) e.getItem();
				if (cb.isSelected()) {
					System.out.println("Skill checked: " + cb.getText());
				} else {
					System.out.println("Skill unchecked: " + cb.getText());
				}
			}
		};
		ItemListener updateListerner = new ItemListener() {
			
			@Override
			public void itemStateChanged(ItemEvent e) {
				// TODO Auto-generated method stub
				JCheckBox cb = (JCheckBox) e.getItem();
				if (cb.isSelected()) {
					System.out.println("Update request");
					PatentPojo.setUname(tfname.getText());
					PatentPojo.setPass(tfmobile.getText());
					Patientoperationimpl patientoperationimpl = new Patientoperationimpl();
					patientoperationimpl.updatedata(PatentPojo);
					System.out.println("Updatation done");
				}
			}
		};
		cbUpdate.addItemListener(updateListerner);
		cbJava.addItemListener(skillListener);
		cbPython.addItemListener(skillListener);

		share.addItemListener(new ItemListener() {
			@Override
			public void itemStateChanged(ItemEvent e) {
				if (e.getStateChange() == ItemEvent.SELECTED) {
					System.out.println("City selected: " + e.getItem());
				}
			}
		});

		submit.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				System.out.println("Mouse hovered over Submit button");
			}
		});

		submit.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				name = tfname.getText();
				contact = tfcontact.getText();
				mobile = tfmobile.getText();
				comment = jcomment.getText();
				city = (String) share.getSelectedItem();

				if (male.isSelected()) {
					gender = male.getText();
				} else if (female.isSelected()) {
					gender = female.getText();
				} else {
					gender = "nothing selected";
				}

				skills = "";
				if (cbJava.isSelected()) {
					skills += "Java ";
				}
				if (cbPython.isSelected()) {
					skills += "Python ";
				}
				if (skills.isEmpty()) {
					skills = "None";
				}

				System.out.println("Name: " + name + "\nCity: " + city + "\nMobile: " + mobile + "\nComment: " + comment
						+ "\nContact: " + contact + "\nGender: " + gender + "\nSkills: " + skills.trim() + "\nPhoto: "
						+ photoPath);
				// submitt logic
				
				
				PatentPojo.setUname(name);
				PatentPojo.setPass(mobile);
				HashMap<String, String> mapojo = new HashMap<String, String>();
				mapojo.put(PatentPojo.getUname(), PatentPojo.getPass());

				Patientoperationimpl patientoperationimpl = new Patientoperationimpl();
				patientoperationimpl.insertdata(mapojo);
				
//				try {
//					// PreparedStatement preparedStatement = Conectionn.getConnection().prepareStatement("insert into patient_info values(?,?)");
//					
//					
//				} catch (SQLException e1) {
//					// TODO Auto-generated catch block
//					e1.printStackTrace();
//				}

			}
		});

		reset.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				tfname.setText("");
				tfmobile.setText("");
				tfcontact.setText("");
				jcomment.setText("");
				share.setSelectedIndex(0);
				radiogrp.clearSelection();
				cbJava.setSelected(false);
				cbPython.setSelected(false);
				cbUpdate.setSelected(false);
				cbDelete.setSelected(false);
				
				skills = "";
				photoPath = "";
				btnPhoto.setText("Upload Photo");
			}
		});

		btnPhoto.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				JFileChooser chooser = new JFileChooser();
				if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
					photoPath = chooser.getSelectedFile().getAbsolutePath();
					btnPhoto.setText(chooser.getSelectedFile().getName());
				}
			}
		});
		cbDelete.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if (cbDelete.isSelected()) {
					HashMap<String, String> delMap = new HashMap<String, String>();
					delMap.put(tfname.getText(), tfmobile.getText());
					new Patientoperationimpl().deletedata(delMap);
				}
			}
		});

		jPanel.add(lname);
		jPanel.add(tfname);
		jPanel.add(lcontact);
		jPanel.add(tfcontact);
		jPanel.add(lmobile);
		jPanel.add(tfmobile);
		jPanel.add(lgender);
		jPanel.add(male);
		jPanel.add(female);
		jPanel.add(lskills);
		jPanel.add(cbUpdate);
		jPanel.add(cbJava);
		jPanel.add(cbPython);
		jPanel.add(cbDelete);
		jPanel.add(lcomment);
		jPanel.add(jcomment);
		jPanel.add(lcity);
		jPanel.add(share);
		jPanel.add(btnPhoto);
		jPanel.add(submit);
		jPanel.add(reset);

		return jPanel;
	}

	public static void main(String[] args) {
		JFrame frame = new JFrame("Patient Sign up");
		frame.setLayout(new FlowLayout());
		frame.add(getSignUpPanel());

		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(400, 450);
		frame.setVisible(true);
	}
}
