
// Count UpperCase and LowerCase letters

package stringPattern;

public class Count {
	public static void main(String[] args) {
		 String s = "Hello WoRlD";
		 upperCaseAndLowerCase(s);
	}
	
	public static void upperCaseAndLowerCase(String s) {
		int upper = 0;
		int lower = 0;
		
		for (int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if (ch >= 'A' && ch <= 'Z'){
                upper++;
            }else if (ch >= 'a' && ch <= 'z'){
                lower++;
            }
        }
		System.out.println(upper);
        System.out.println(lower);
	}
}
