import java.util.Scanner;

public class SortByParity {
public static int[] sortArrayByParity(int[] nums) {
        int even = 0;
        int odd = nums.length - 1;

        while(even < odd){
            if(nums[odd] % 2 == 0 && nums[even] % 2 != 0){
                int temp = nums[odd];
                nums[odd] = nums[even];
                nums[even] = temp;
                even++;
                odd--;
            }

            if(nums[even] % 2 == 0){
                even++;
            }

            if(nums[odd] % 2 != 0){
                odd--;
            }
        }

        return nums;
    }
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        nums = sortArrayByParity(nums);
        for (int x : nums) {
            System.out.print(x + " ");
        }
        System.out.println();
        sc.close();
    }
}
