import java.util.Arrays;
import java.util.Scanner;

public class ArraysPractice {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		// TODO Auto-generated method stub
//		Ask the user for a size. Create an array of doubles.
//		Loop through and read in values for the elements of the array
//		Print out the max, the min, the average from the array.
//		Sort the array.
//		Print out the elements in sorted order.

		System.out.println("Choose a size for the array");
		int size=in.nextInt();
		double [] array= new double[size];
		for (int i=0;i<array.length;i++) {
			array [i]=(double)(Math.random()*100.001);
			array[i]*=100;
			array[i]=Math.round(array[i]);
			array[i]/=100;
		}
		double min=101;
		double max=-1;
		double avg=0;
		System.out.println("Values:");
		for (int j=0;j<array.length;j++) {
			if (array[j]>max) {
				max=array[j];
			}if (array[j]<min) {
				min=array[j];
			}
			avg += array[j];
			System.out.println(array[j]);
		}
		avg/=array.length;
		avg*=100;
		avg=Math.round(avg);
		avg/=100;
		Arrays.sort(array);
		System.out.println("The minimum number is "+min);
		System.out.println("The maximum number is "+max);
		System.out.println("the average of the array is "+avg);
		System.out.println("Sorted values:");
		for (double arrays:array) {
			System.out.println(arrays);
		}
	}

}
