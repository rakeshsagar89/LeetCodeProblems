package LeetCodeProblems;

import java.util.Arrays;

public class ValidAnagram {
        public static boolean isAnagram(String s, String t) {
            char[] st1 = s.toCharArray();
            char[] st2 = t.toCharArray();
            Arrays.sort(st1);
            Arrays.sort(st2);
            return Arrays.equals(st1,st2);
//            return String.valueOf(st1).equals(String.valueOf(st2));
        }

    public static void main(String[] args) {
        String s = "racecar", t = "carrace";
        System.out.println(isAnagram(s,t));

    }
}
