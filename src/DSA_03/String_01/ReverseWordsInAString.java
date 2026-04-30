package DSA_03.String_01;

public class ReverseWordsInAString {
    public static String reverseWordLeetcode(String str){
        int n = str.length();
        StringBuilder s =new StringBuilder();
        int start =0;
        for (int i = n - 1; i >= 0; i--){
            s.append(str.charAt(start));
            start++;
        }
        start = 0;
        int end = 0;

        return s.toString();
    }
    public static String swichString(String s, int l, int r){
        StringBuilder ans = new StringBuilder(s);
        while (l <= r){
            char sChar = s.charAt(l);
            char rChar = s.charAt(r);
            ans.setCharAt(l,rChar);
            ans.setCharAt(r,sChar);
            l++;
            r--;
        }
        return ans.toString();
    }

    public static void main(String[] args) {
        System.out.println(swichString("eulb",0,3));
    }
}
