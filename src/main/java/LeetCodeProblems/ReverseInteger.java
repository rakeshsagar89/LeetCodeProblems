package LeetCodeProblems;

public class ReverseInteger {

    public int reverse(int x, int rev){
        if(x == 0){
            return rev;
        }
        if(rev > Integer.MAX_VALUE/10 || rev < Integer.MIN_VALUE/10){
            return 0;
        }
            int temp = x % 10;
            x = x / 10;
            rev = rev * 10 + temp;
        return reverse(x, rev);
    }


    public static void main(String[] args) {
        int x = -123;
        int rev = 0;
        ReverseInteger obj =  new ReverseInteger();
        int finalRev = obj.reverse(x, rev);
        System.out.println(finalRev);
    }

}
