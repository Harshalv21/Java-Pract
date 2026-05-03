package ArrayList;

import java.util.ArrayList;
import java.util.List;

public class Main {
public static void main(String[] args) {
	Pojo pojo=new Pojo();
	pojo.setId(1);
	pojo.setName("tim");
	pojo.setSalary(20000);
	
	Pojo pojo2=new Pojo();
	pojo2.setId(2);
	pojo2.setName("david");
	pojo2.setSalary(15000);
	
	List<Pojo> pojos=new ArrayList<Pojo>();
	pojos.add(pojo);
	pojos.add(pojo2);
	
	OperationImp imp=new OperationImp();
	imp.insertData(pojos);
	imp.show();
	System.out.println("---------------------------------------------");
	
	imp.updateData(1, 35000);
	imp.show();
	System.out.println("----------------------------------------------");
	
	imp.deleteData(2);
	imp.show();
	System.out.println("----------------------------------------------");
	
	imp.search(1);
}
}
