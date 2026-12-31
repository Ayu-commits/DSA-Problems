package array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LeetCode 18: 4Sum (Medium)
 * Date Solved: 2026-12-31
 * Topic: Array, Two Pointers, Sorting
 *
 * Hinglish Notes: ../notes/array/0018_4Sum.md
 */
public class FourSum {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;

        // Step 1: Array ko sort karo taaki two-pointer lag sake aur duplicates easily skip hon
        Arrays.sort(nums);

        // Step 2: Pehla element fix karo (i)
        for (int i = 0; i < n - 3; i++) {
            // Duplicate 'i' skip karo
            if (i > 0 && nums[i] == nums[i - 1])
                continue;

            // Step 3: Doosra element fix karo (j)
            for (int j = i + 1; j < n - 2; j++) {
                // Duplicate 'j' skip karo (j > i + 1 taaki nums[j] == nums[i] valid case miss na ho)
                if (j > i + 1 && nums[j] == nums[j - 1])
                    continue;

                // Step 4: Baaki 2 elements ke liye Two Pointer (k, l)
                int k = j + 1;
                int l = n - 1;

                while (k < l) {
                    // Integer overflow se bachne ke liye long cast zaroori hai
                    long sum = (long) nums[i] + nums[j] + nums[k] + nums[l];

                    if (sum == target) {
                        List<Integer> temp = Arrays.asList(nums[i], nums[j], nums[k], nums[l]);
                        ans.add(temp);

                        k++;
                        l--;
                        // Duplicate 'k' aur 'l' skip karo
                        while (k < l && nums[k] == nums[k - 1]) k++;
                        while (k < l && nums[l] == nums[l + 1]) l--;

                    } else if (sum < target) {
                        k++; // Sum chhota hai -> bada number chahiye
                    } else {
                        l--; // Sum bada hai -> chhota number chahiye
                    }
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        FourSum sol = new FourSum();

        // Test 1: Standard case
        int[] nums1 = {1, 0, -1, 0, -2, 2};
        System.out.println("Test 1 (target=0): " + sol.fourSum(nums1, 0));

        // Test 2: All duplicates
        int[] nums2 = {2, 2, 2, 2, 2};
        System.out.println("Test 2 (target=8): " + sol.fourSum(nums2, 8));

        // Test 3: Integer overflow edge case
        int[] nums3 = {1000000000, 1000000000, 1000000000, 1000000000};
        System.out.println("Test 3 (overflow, target=-294967296): " + sol.fourSum(nums3, -294967296));

        // Test 4: Less than 4 elements
        int[] nums4 = {1, 2, 3};
        System.out.println("Test 4 (n<4, target=6): " + sol.fourSum(nums4, 6));
    }
}
