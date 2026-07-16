import java.util.Scanner;
public class KadanesAlgorithm {
    static int longestSum(int[] nums) {
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;
        for (int val : nums) {
            currSum += val;
            if (currSum > maxSum) {
                maxSum = currSum;
            }
            if (currSum < 0) {
                currSum = 0;
            }
        }
        return maxSum;
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < nums.length; i++) {
            nums[i] = scan.nextInt();
        }
        int result = longestSum(nums);
        System.out.println(result);
    }
}
