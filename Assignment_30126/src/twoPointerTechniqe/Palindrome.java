package twoPointerTechniqe;

public class Palindrome {
	public static void main(String[] args) {
		String s = "madam";
        System.out.println(checkPalinIgnoringCase(s));  
	}
	
	public static boolean checkPalinIgnoringCase(String s) {
		int left = 0;
		int right = s.length()-1;
		
		while(right > left) {
			if(s.charAt(left) != s.charAt(right)) {
				return false;
			}
			left++;
			right--;
		}
		return true;
	}
}
