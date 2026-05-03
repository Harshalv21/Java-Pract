package ArrayList;

public class Pojo {
String name;
int id;
double salary;
@Override
public String toString() {
	return "pojo [name=" + name + ", id=" + id + ", salary=" + salary + "]";
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public double getSalary() {
	return salary;
}
public void setSalary(double salary) {
	this.salary = salary;
}

}
