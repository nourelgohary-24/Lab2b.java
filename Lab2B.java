import java.util.Scanner;

//Lab2B.java

public class Lab2B {
	public static void main(String[] args){
		double maxNumber1 = Math.max(22.3, 34.5); //output: 34.5
		double minNumber1 = Math.min(3.6/7.2, 3.8/6.9); //output: 0.5
		double maxNumber2 = Math.max(2/3, 0.1); //outout: 0.1
		double minNumber2 = Math.min(13.5555, 13.5556);  //output:13.5555   
		System.out.println("Thank you! Here are your sorted numbers.");
		System.out.println("maxNumber1 = " + maxNumber1);
		System.out.println("minNumber1 = " + minNumber1);
		System.out.println("maxNumber 2 = " + maxNumber2);
		System.out.println("minNumber 2 = " + minNumber2);

		Scanner input = new Scanner(System.in);
			System.out.println("Please enter your name followed by three numbers separated by spaces: ");

		String name = input.next();
		double num1 = input.nextDouble();
		double num2 = input.nextDouble();
		double num3 = input.nextDouble();
		double maxUserNumber = Math.max(num1, Math.max(num2, num3));
		double minUserNumber = Math.min(num1, Math.min(num2, num3));
		double midUserNumber = num1 + num2 + num3 - maxUserNumber - minUserNumber;
		System.out.println("Hello " + name + "! Here are your sorted numbers.");
		System.out.println("maxUserNumber = " + maxUserNumber);
		System.out.println("minUserNumber = " + minUserNumber);
		System.out.println("midUserNumber = " + midUserNumber);
		System.out.println("Thank you " + name + "!");
		input.close();



	}
}
