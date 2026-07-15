import java.util.Scanner;
public class BalancedParentheses {
    static void generateBalancedParentheses(char[] arr, int n, int index, int open, int close) {
        if (index == arr.length) {
            System.out.println(arr);
            return;
        }
        if (open < n) {
            arr[index] = '(';
            generateBalancedParentheses(arr, n, index + 1, open + 1, close);
        }
        if (close < open) {
            arr[index] = ')';
            generateBalancedParentheses(arr, n, index + 1, open, close + 1);
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of pairs: ");
        int n = scanner.nextInt();
        char[] arr = new char[n * 2];
        System.out.println("Balanced Parentheses Combinations:");
        generateBalancedParentheses(arr, n, 0, 0, 0);
    }
}
