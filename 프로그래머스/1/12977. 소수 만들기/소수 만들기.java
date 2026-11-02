import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    static int result;
    static Deque<Integer> selected = new ArrayDeque<>();

    public static int solution(int[] nums) {
        DFS(nums, 0);
        System.out.println(result);
        return result;
    }

    static void DFS(int[] nums, int n) {
        if (selected.size() == 3) {
            int sum = selected.stream()
                    .mapToInt(i -> i)
                    .sum();
            
            if (ifPrime(sum)) {
                result++;
                return;
            }
            
            return;
        }
        
        if (n == nums.length) return;

        // 선택한 경우
        selected.push(nums[n]);
        DFS(nums, n + 1);

        // 선택하지 않은 경우
        selected.pop();
        DFS(nums, n + 1);
    }

    static boolean ifPrime(int num) {
        if (num <= 1) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }
}
