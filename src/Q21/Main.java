package Q21;

public class Main {

    public static void main(String[] args) {

        try {
			System.out.println("Thread is going to sleppp....");
			Thread.sleep(3000);
			System.out.println("Thread woke up");
		} catch (InterruptedException e) {
			System.out.println("Thread interrupted");
		}
    }
}
