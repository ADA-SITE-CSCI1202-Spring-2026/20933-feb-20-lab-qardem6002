import java.util.Scanner;
public class number7 {
	public static String reversedString(String s) {
		StringBuilder sb = new StringBuilder();
		for (int i = s.length() - 1; i>=0;i--) {
			sb.append(s.charAt(i));
		}
		return sb.toString();
	}
	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
		System.out.println("Type the word:\n");
		String word = s.next();
		String reversedWord = reversedString(word);
		System.out.println(reversedWord);
		s.close();
		
	}

}
