package LeetCodeProblems;

public class ReverseString {


    public static void main(String[] args){
        String A = "the sky is    blue   ";
//        String[] B = A.split(" ");
        A = A.trim();
        String[] B = A.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for(int i=B.length-1 ; i >= 0 ; i--){
            sb.append(B[i]);
            if(i!=0) {
                sb.append(" ");
            }
        }
        System.out.println(sb);
//        StringBuilder sb = new StringBuilder(A);
//        String reversed = String.valueOf(sb.reverse());
//        System.out.println(reversed);
    }
}
