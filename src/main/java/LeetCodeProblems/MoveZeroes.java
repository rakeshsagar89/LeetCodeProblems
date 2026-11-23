package LeetCodeProblems;

import java.util.Arrays;

public class MoveZeroes {
    public static void moveZeroes(int[] nums) {
        int left = 0;
        for(int right =0; right < nums.length; right++){
            if(nums[right] != 0) {
                int temp = nums[right];
                nums[right] = nums[left];
                nums[left] = temp;
                left++;
            }
        }
//            nums[temp] = nums[i];
//            temp++;
//            }
//        }
//        while(temp < nums.length){
//            nums[temp] = 0;
//            temp++;
//        }
        System.out.println(Arrays.toString(nums));
    }

    public static void main(String[] args) {
        int[] nums = {0,1,0,3,12};
        moveZeroes(nums);

    }
}
