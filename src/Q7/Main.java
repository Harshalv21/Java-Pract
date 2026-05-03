package Q7;

class AgeException extends Exception{
	public AgeException(String message) {
		super(message);
	}
}
class AgeValidator{
	static void validate(int age) throws AgeException{
		if(age<18) {
			throw new AgeException("Age must be above 18");
		}
		System.out.println("Valid Age: "+ age);
	}
}
public class Main {
public static void main(String[] args) {
	try {
		AgeValidator.validate(15);
	} catch (AgeException e) {
		System.out.println("Caughtt: "+ e);
	}
}
}
