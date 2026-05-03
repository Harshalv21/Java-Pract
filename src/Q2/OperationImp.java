package Q2;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OperationImp implements Operation {

	@Override
	public void insertData(Pojo pojo) {
		PreparedStatement preparedStatement;
		try {
			preparedStatement = GetConnection.GetConnection().prepareStatement("insert into emp values(?,?)");
			preparedStatement.setInt(1, pojo.getId());
			preparedStatement.setString(2, pojo.getName());
			
			preparedStatement.execute();
			System.out.println("Data inserted");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public void updateData(Pojo pojo) {
	try {
		PreparedStatement preparedStatement=GetConnection.GetConnection().prepareStatement("update emp set name=? where id=?");
		preparedStatement.setString(1, pojo.getName());
		preparedStatement.setInt(2, pojo.getId());
		System.out.println("data updatd");
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	}
	@Override
	public void deleteData(Pojo pojo) {
		try {
			PreparedStatement preparedStatement=GetConnection.GetConnection().prepareStatement("delete from emp where id-?");
			preparedStatement.setInt(1, pojo.getId());
			System.out.println("Data deleted");
			preparedStatement.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
		
	}

	@Override
	public void showData(Pojo pojo) {
		try {
			ResultSet set=GetConnection.GetConnection().prepareStatement("select * from emp").executeQuery();
			List<Object[]> dataList = new ArrayList<>();

			while (set.next()) {
			    dataList.add(new Object[]{
			        set.getInt(1),
			        set.getString(2)
			        
			    });
			}
			Object[][] data = new Object[dataList.size()][2];

			for (int i = 0; i < dataList.size(); i++) {
			    data[i] = dataList.get(i);
			}
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
