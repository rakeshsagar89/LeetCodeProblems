package LeetCodeProblems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AddTwoNumbers {

    public int[] addingTwoNum(int[] l1, int[] l2) {
        List<Integer> sum = new ArrayList<>();
        int carry = 0;

        for (int i = 0; i < l1.length || i < l2.length || carry != 0; i++) {
            int digit1 = i < l1.length ? l1[i] : 0;
            int digit2 = i < l2.length ? l2[i] : 0;
            int total = digit1 + digit2 + carry;
            sum.add(total % 10);
            carry = total / 10;
        }

        return sum.stream().mapToInt(Integer::intValue).toArray();
    }

    public static void main(String[] args) {
        int[] l1 = {2, 4, 3};
        int[] l2 = {5, 6, 4};
        int[] result = new AddTwoNumbers().addingTwoNum(l1, l2);
        System.out.println(Arrays.toString(result));
    }

}
