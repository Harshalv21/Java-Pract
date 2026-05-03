package ArrayList;

import java.util.List;

public interface operation {
	void insertData(List<Pojo> pojos);
	
	void updateData(int id,double salary);
	
	void deleteData(int id);
	
	void search(int id);
	
	void show();
}
