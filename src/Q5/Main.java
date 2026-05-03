package Q5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

class Student implements Comparable<Student>{

	String name;
	int marks;
	
	public Student(String name, int marks) {
		super();
		this.name = name;
		this.marks = marks;
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", marks=" + marks + "]";
	}

	@Override
	public int compareTo(Student o) {
		return Integer.compare(this.marks, o.marks);
	}
	
}

public class Main {
public static void main(String[] args) {
	List<Student> list=new ArrayList<Student>();
	list.add(new Student("harsa", 59));	
	list.add(new Student("panday", 40));
	
	Collections.sort(list);
	
	System.out.println(list);
	
}
}
