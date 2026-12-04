package q3.operation;

import java.util.HashMap;

public interface Operation<C> {
	void insertdata(HashMap<String, String> obj);
	void updatedata(C obj);
	void deletedata(HashMap<String, String> obj);
	void showdata(HashMap<String, String> obj);

}
