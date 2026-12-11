import java.util.Scanner;

public class NestedLoops {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		// TODO Auto-generated method stub
//		Read in 2 numbers
//		Create a multiplication table based on those.
//		Example: 2,6
//		x	2	3	4	5	6
//		2	4	6	8	10	12
//		3	6	9	12	15	18
//		4	8	12	16	20	24
//		5	10	15	20	25	30
//		6	12	18	24	30	36
		System.out.println("What is the first number?");
		int num1 = in.nextInt();
		in.nextLine();
		System.out.println("What is the second number? (must be higher than first number)");
		int num2 = in.nextInt();
		if (num1 > num2) {
			System.out.println("The numbers are invalid, input a number greater than the first one");
			num2 = in.nextInt();
		}
		String output = "x \t";
		for (int j = num1; j <= num2; j++) {
			output += j + "\t";
		}
		output += "\n";
		for (int y = num1; y <= num2; y++) {
			output+=y;
			for (int i = num1; i <= num2; i++) {
				output += i * y + "\t";
			}

			output +="\n";

		}

		System.out.println(output);
	}

}
