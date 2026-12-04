package q3.operationimpl;

import java.awt.BorderLayout;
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
import q3.pojo.DoctorPojo;

public class Docoperationimpl implements Operation<DoctorPojo> {
	Map<String, String> db = new HashMap<String, String>();

	public JPanel getDoctorInfoPanel() {
		JPanel panel = new JPanel(new GridLayout());
		loadFromDb();

		if (db.isEmpty()) {
			panel.add(new JLabel("Doctor Username: None"));
			panel.add(new JLabel("Doctor Password: None"));
		} else {
			for (Map.Entry<String, String> entry : db.entrySet()) {
				panel.add(new JLabel("Doctor Username: " + entry.getKey()));
				panel.add(new JLabel("Doctor Password: " + entry.getValue()));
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
			preparedStatement = Conectionn.getConnection().prepareStatement("insert into info values(?,?)");
			for (Map.Entry<String, String> m : obj.entrySet()) {
				preparedStatement.setString(1, m.getKey());
				preparedStatement.setString(2, m.getValue());
				preparedStatement.executeUpdate();
				System.out.println("doctor is inserted");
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
//			System.out.println("doctor inserted in db ");
//			preparedStatement.executeUpdate();
//			showdata(obj);
		} catch (SQLException e) {
			System.out.println(e);
			e.printStackTrace();
		}

	}

	public Map<String, String> loadFromDb() {
		db.clear();
		try (PreparedStatement ps = Conectionn.getConnection().prepareStatement("SELECT uname, pass FROM info");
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
	public void updatedata(DoctorPojo obj) {
		loadFromDb();
		if (db.containsKey(obj.getUname())) {
			db.replace(obj.getUname(), obj.getPass());
			System.out.println("updated doctor:" + obj.getUname());
			PreparedStatement preparedStatement;
			try {
				preparedStatement = Conectionn.getConnection()
						.prepareStatement("update info set pass = ? where uname  = ?");
				preparedStatement.setString(1, obj.getPass());
				preparedStatement.setString(2, obj.getUname());
				preparedStatement.executeUpdate();
				System.out.println("Doctor updated in db");
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				System.out.println(e);
			}

		} else {
			System.out.println("doctor not found:" + obj.getUname());

		}

//		PreparedStatement preparedStatement;
//		try {
//			preparedStatement = Conectionn.getConnection().prepareStatement("update info pass = ? where uname  = ?");
//			preparedStatement.setString(1, obj.getPass());
//			preparedStatement.setString(2, obj.getUname());
//			preparedStatement.executeUpdate();
//			System.out.println("Doctor updated in db");
//		} catch (SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}

		// TODO Auto-generated method stub

	}

	@Override
	public void deletedata(HashMap<String, String> obj) {
//		System.out.println("doctor removed with username: "+((Entry<String, String>) db.entrySet()).getKey());
//		db.remove(obj);
		loadFromDb();
		for (String uname : obj.keySet()) {
			if (db.containsKey(uname)) {
				db.remove(uname);
				PreparedStatement preparedStatement;
				try {
					preparedStatement = Conectionn.getConnection().prepareStatement("delete from info where uname = ?");
					preparedStatement.setString(1, uname);
					preparedStatement.executeUpdate();
					System.out.println("Doctor Deleted from db");

					System.out.println("doctor removed:" + uname);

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
//					.prepareStatement("delete from info where uname = ?");
//			preparedStatement.setString(1, obj.getUname());
//			preparedStatement.executeUpdate();
//			System.out.println("Doctor Deleted from db");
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
//			System.out.println("doctor\'s name :" + map.getKey() + " doctor\'s password:" + map.getValue() + "\n");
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
			System.out.println("Doctor name :" + object.getKey() + "\n Doctor password:" + object.getValue());
		}
		try {
			ResultSet resultSet = Conectionn.getConnection().prepareStatement("select * from info").executeQuery();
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
//			ResultSet resultSet = Conectionn.getConnection().prepareStatement("select * from info").executeQuery();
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
		DoctorPojo doctorPojo = new DoctorPojo();
		doctorPojo.setUname("bappik1");
		doctorPojo.setPass("bappiv1");
		HashMap<String, String> d1 = new HashMap<String, String>();
		d1.put(doctorPojo.getUname(), doctorPojo.getPass());
		DoctorPojo doctorPojo2 = new DoctorPojo();
		doctorPojo2.setUname("bappik2");
		doctorPojo2.setPass("bappiv2");
		HashMap<String, String> d2 = new HashMap<String, String>();
		d2.put(doctorPojo2.getUname(), doctorPojo2.getPass());

		Docoperationimpl docoperationimpl = new Docoperationimpl();
		docoperationimpl.insertdata(d1);
		docoperationimpl.insertdata(d2);
		docoperationimpl.showdata(d1);
		DoctorPojo doctorPojo3 = new DoctorPojo();
		doctorPojo3.setUname("bappik1");
		doctorPojo3.setPass("bappiv3");
		docoperationimpl.updatedata(doctorPojo3);
		docoperationimpl.deletedata(d2);
		docoperationimpl.showdata(d1);

//		docoperationimpl.showdata(d2);
//		new Docoperationimpl().insertdata(d1);
//		new Docoperationimpl().showdata(d1);

//		new Docoperationimpl().insertdata(doctorPojo);
//		new Docoperationimpl().deletedata(doctorPojo);

	}

}
