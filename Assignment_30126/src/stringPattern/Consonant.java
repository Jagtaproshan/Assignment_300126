
// Count consonant in a String

package stringPattern;

public class Consonant {
	public static void main(String[] args) {
		String s = "Hello World";
        System.out.println(countConsonant(s));
	}
	 public static int countConsonant(String s){
	        int count = 0;


	        for (int i = 0; i < s.length(); i++){
	            char ch = s.charAt(i);

	             ch = Character.toLowerCase(s.charAt(i));

	            if(ch == ' '){
	                System.out.print(" ");

	            }

	            if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')){
	                if (ch != 'a' && ch != 'e' && ch != 'i' && ch != 'o' && ch != 'u' &&
	                        ch != 'A' && ch != 'E' && ch != 'I' && ch != 'O' && ch != 'U'){
	                    count++;
	                    System.out.print(ch+ " ");
	                }
	            }
	        }
	        System.out.println();
	        return count;
	    }
}
