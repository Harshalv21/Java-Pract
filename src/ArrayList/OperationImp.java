package ArrayList;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class OperationImp implements operation{

	List<Pojo> ob=new ArrayList<Pojo>();
	@Override
	public void insertData(List<Pojo> pojos) {
		ob.addAll(pojos);
		System.out.println("Data Inserted");
		
	}

	@Override
	public void updateData(int id, double salary) {
		Iterator<Pojo> iterator=ob.iterator();
		while (iterator.hasNext()) {
			Pojo pojo =  iterator.next();
			if(pojo.getId()==id) {
				pojo.setSalary(salary);
				System.out.println("Data updated");
			}
			
		}
		
	}

	@Override
	public void deleteData(int id) {
		Iterator<Pojo> iterator=ob.iterator();
		while (iterator.hasNext()) {
			Pojo pojo =iterator.next();
			if(pojo.getId()==id) {
				iterator.remove();
				System.out.println("data deleted");
			}
		}
		
	}

	@Override
	public void search(int id) {
		Iterator<Pojo> iterator=ob.iterator();
		while (iterator.hasNext()) {
			Pojo pojo =  iterator.next();
			if(pojo.getId()==id) {
				System.out.println(pojo);
			}
		}
		
	}

	@Override
	public void show() {
		Iterator<Pojo> iterator=ob.iterator();
		while (iterator.hasNext()) {
			Pojo pojo =  iterator.next();
			System.out.println(pojo);
		}
		
	}

}
