package q3.operationimpl;

import java.awt.GridLayout;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.swing.JLabel;
import javax.swing.JPanel;

import q3.db.Conectionn;
import q3.operation.Operation;
import q3.pojo.PatentPojo;

public class Patientoperationimpl implements Operation<PatentPojo> {
	Map<String, String> db = new HashMap<String, String>();

	public JPanel getPatientInfoPanel() {
		JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));
		loadFromDb();

		if (db.isEmpty()) {
			panel.add(new JLabel("Patient Username: None"));
			panel.add(new JLabel("Patient Password: None"));
		} else {
			for (Map.Entry<String, String> entry : db.entrySet()) {
				panel.add(new JLabel("Patient Username: " + entry.getKey()));
				panel.add(new JLabel("Patient Password: " + entry.getValue()));
			}
		}
		return panel;
	}

	@Override
	public void insertdata(HashMap<String, String> obj) {
		PreparedStatement preparedStatement;
		try {
			db.putAll(obj);
//			Iterator<E>
//			String uname = null, pass = null;
			preparedStatement = Conectionn.getConnection().prepareStatement("insert into patient_info values(?,?)");
			for (Map.Entry<String, String> m : obj.entrySet()) {
				preparedStatement.setString(1, m.getKey());
				preparedStatement.setString(2, m.getValue());
				preparedStatement.executeUpdate();
				System.out.println("patient is inserted");
			}
//			for (String key : obj.keySet()) {
//				uname = key;
//
//			}
//			for (String val : obj.values()) {
//				pass = val;
//
//			}
//			preparedStatement.setString(1, uname);
//			preparedStatement.setString(2, pass);
//			preparedStatement.setString(1, obj.getUname());
//			preparedStatement.setString(2, obj.getPass());
//			System.out.println("patient inserted in db ");
//			preparedStatement.executeUpdate();
//			showdata(obj);
		} catch (SQLException e) {
			System.out.println(e);
			e.printStackTrace();
		}

	}

	public Map<String, String> loadFromDb() {
		db.clear();
		try (PreparedStatement ps = Conectionn.getConnection().prepareStatement("SELECT uname, pass FROM patient_info");
				java.sql.ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				db.put(rs.getString("uname"), rs.getString("pass"));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return db;
	}

	@Override
	public void updatedata(PatentPojo obj) {
		loadFromDb();
		if (db.containsKey(obj.getUname())) {
			db.replace(obj.getUname(), obj.getPass());
			System.out.println("updated patient:" + obj.getUname());
			PreparedStatement preparedStatement;
			try {
				preparedStatement = Conectionn.getConnection()
						.prepareStatement("update patient_info set pass = ? where uname  = ?");
				preparedStatement.setString(1, obj.getPass());
				preparedStatement.setString(2, obj.getUname());
				preparedStatement.executeUpdate();
				System.out.println("Patient updated in db");
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				System.out.println(e);
			}

		} else {
			System.out.println("patient not found:" + obj.getUname());

		}

//		PreparedStatement preparedStatement;
//		try {
//			preparedStatement = Conectionn.getConnection().prepareStatement("update patient_info pass = ? where uname  = ?");
//			preparedStatement.setString(1, obj.getPass());
//			preparedStatement.setString(2, obj.getUname());
//			preparedStatement.executeUpdate();
//			System.out.println("Patient updated in db");
//		} catch (SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}

		// TODO Auto-generated method stub

	}

	@Override
	public void deletedata(HashMap<String, String> obj) {
//		System.out.println("patient removed with username: "+((Entry<String, String>) db.entrySet()).getKey());
//		db.remove(obj);
		loadFromDb();
		for (String uname : obj.keySet()) {
			if (db.containsKey(uname)) {
				db.remove(uname);
				PreparedStatement preparedStatement;
				try {
					preparedStatement = Conectionn.getConnection().prepareStatement("delete from patient_info where uname = ?");
					preparedStatement.setString(1, uname);
					preparedStatement.executeUpdate();
					System.out.println("Patient Deleted from db");

					System.out.println("patient removed:" + uname);

				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
					System.out.println(e);
				}

			} else {
				System.out.println("not found" + uname);
			}

		}

//		try {
//			PreparedStatement preparedStatement = Conectionn.getConnection()
//					.prepareStatement("delete from patient_info where uname = ?");
//			preparedStatement.setString(1, obj.getUname());
//			preparedStatement.executeUpdate();
//			System.out.println("Patient Deleted from db");
		////			showdata(obj);
//
//		} catch (SQLException e) {
//			e.printStackTrace();
//		}

	}

	@Override
	public void showdata(HashMap<String, String> obj) {
//		System.out.println("for each loop entry method:\n");

//		for (Map.Entry<String, String> map : db.entrySet()) {
//			System.out.println("patient\'s name :" + map.getKey() + " patient\'s password:" + map.getValue() + "\n");
//		}
//		
		loadFromDb();
		Iterator iterator = db.entrySet().iterator();
		int i = 0;
		System.out.println("Iterator method:\n");

		while (iterator.hasNext()) {
			i++;
			System.out.println("hello:" + i);
			Map.Entry<String, String> object = (Map.Entry<String, String>) iterator.next();
			System.out.println("Patient name :" + object.getKey() + "\n Patient password:" + object.getValue());
		}
		try {
			ResultSet resultSet = Conectionn.getConnection().prepareStatement("select * from patient_info").executeQuery();
			while (resultSet.next()) {
				System.out.println(resultSet.getString(1));
				System.out.println(resultSet.getString(2));
			}

		} catch (SQLException e) {
			System.out.println(e);
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
//		for (String iterable_element : db.keySet()) {
//			System.out.println(iterable_element);
//
//			for (String iterable_element2 : db.values()) {
//				System.out.println(iterable_element2);
//			}
//
//		}
//		try {
//			ResultSet resultSet = Conectionn.getConnection().prepareStatement("select * from patient_info").executeQuery();
//			resultSet.next();
//			System.out.println("Uname: "+resultSet.getString(1)+"\n Password: "+resultSet.getString(2));
//
//		} catch (SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//			System.out.println(e);
//		}

	}

	public static void main(String[] args) {
		PatentPojo PatentPojo = new PatentPojo();
		PatentPojo.setUname("bappik1");
		PatentPojo.setPass("bappiv1");
		HashMap<String, String> p1 = new HashMap<String, String>();
		p1.put(PatentPojo.getUname(), PatentPojo.getPass());
		PatentPojo PatentPojo2 = new PatentPojo();
		PatentPojo2.setUname("bappik2");
		PatentPojo2.setPass("bappiv2");
		HashMap<String, String> p2 = new HashMap<String, String>();
		p2.put(PatentPojo2.getUname(), PatentPojo2.getPass());

		Patientoperationimpl patientoperationimpl = new Patientoperationimpl();
		patientoperationimpl.insertdata(p1);
		patientoperationimpl.insertdata(p2);
		patientoperationimpl.showdata(p1);
		PatentPojo PatentPojo3 = new PatentPojo();
		PatentPojo3.setUname("bappik1");
		PatentPojo3.setPass("bappiv3");
		patientoperationimpl.updatedata(PatentPojo3);
		patientoperationimpl.deletedata(p2);
		patientoperationimpl.showdata(p1);

//		patientoperationimpl.showdata(p2);
//		new Patientoperationimpl().insertdata(p1);
//		new Patientoperationimpl().showdata(p1);

//		new Patientoperationimpl().insertdata(PatentPojo);
//		new Patientoperationimpl().deletedata(PatentPojo);

	}

}
