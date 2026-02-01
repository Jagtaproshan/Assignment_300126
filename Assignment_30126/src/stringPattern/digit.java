package stringPattern;

public class digit {
    public static void main(String[] args) {
        String s = "Hell0 W0rld7 07Thala For a reason";
        countDigit(s);
    }
    public static void countDigit(String s){
        int count = 0;

        for (int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);

            if (ch >= '0' && ch <= '9'){
                count++;
                System.out.print(ch+ " ");
            }
        }
        System.out.println();
        System.out.println(count);
    }
}
