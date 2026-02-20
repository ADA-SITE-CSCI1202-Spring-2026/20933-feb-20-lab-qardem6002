import java.util.Scanner;

public class number2 {
	public static int findMin(int[] arr) {
		int min = arr[0];
		for (int i = 1; i< arr.length;i++) {
			if (arr[i]<min) {
				min = arr[i];
			}
		}
		return min;
	}
	
	public static int findMax(int[] arr) {
		int max = arr[0];
		for (int i=1; i<arr.length;i++) {
			if (arr[i]>max) {
				max = arr[i];
			}
		}
		return max;
	}
	
	
	public static void printMaxAndMin(int[] arr) {
		System.out.println("max in the array: "+findMax(arr));
		System.out.println("min in the array: "+findMin(arr));
	} // i couldve also just made this return an array instead of void but i felt like doing this
	
	
	public static void main(String[] args) {
		int[] arr = new int[args.length];
		if (args.length ==0) {
			System.err.println("No input for command line");
		}
		else {
			for (int i=0; i < args.length;i++) {
				arr[i] = Integer.parseInt(args[i]); 
			}
			System.out.println("min in array using input from command line: "+ findMin(arr));
			System.out.println("max in array using input from command line: "+ findMax(arr));
		}
		Scanner s = new Scanner(System.in);
		System.out.println("Enter number of elements: ");
		int len = s.nextInt();
		
		int[] sarr = new int[len];
		System.out.println("Type your numbers\n");
		for (int i=0;i<len;i++) {
			sarr[i]=s.nextInt();
		}
		
		System.out.println("min in array using Scanner: "+findMin(sarr));
		System.out.println("max in array using Scanner: "+findMax(sarr));
		s.close();
		
		printMaxAndMin(sarr);
	}

}
