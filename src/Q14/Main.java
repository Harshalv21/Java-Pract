package Q14;

class Pojo{
	String name;
	int salary;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	
}
public class Main {
public static void main(String[] args) {
	Pojo p=new Pojo();
	p.setName("Harsha");
	p.setSalary(21000);
	
	System.out.println(p.getName());
	System.out.println(p.getSalary());
}
}
