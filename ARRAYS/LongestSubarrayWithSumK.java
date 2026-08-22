package ARRAYS;

import java.util.HashMap;

public class LongestSubarrayWithSumK {

    public static int longestSubarray(int[] nums, int k) {

        // This is Better approach using HashMap and PrefixSum for only Postive numbers and zeros
        // This is Optimal approach for Positive and negative numbers

        
        // Optimal approach using Two pointers works only for Positive numbers and zeros
        // int i=0,j=0;
        // int n = nums.length;
        // int len = 0;
        // int sum = nums[0];
        // while(j<n){
        //     while(i<=j && sum>k){
        //         sum = sum - nums[i];
        //         i++;
        //     }
        //     if(sum==k){
        //         len = Math.max(len, j-i+1);
        //     }
        //     j++;
        //     if(j<n){
        //         sum = sum + nums[j];
        //     }
        // }
        // return len;

        // Brute force approach optimized, TC - O(n2)
        // int len = 0;
        // int n = arr.length;
        // for(int i=0;i<n;i++){
        //     int sum = 0;
        //     for(int j=i;j<n;j++){
        //         sum+=arr[j];
        //         if(sum==k){
        //             len = Math.max(len, j-i+1);
        //         }
        //     }
        // }
        // return len;

        // Brute force appraoch using all subarrays, TC - O(n3)
        // int len = 0;
        // int n =  nums.length;
        // for(int i=0;i<n;i++){
        //     for(int j=i;j<n;j++){
        //         int sum = 0;
        //         for(int a=i;a<=j;a++){
        //             sum += nums[a];
        //         }
        //         if(sum==k){
        //             len = Math.max(len, j-i+1);
        //         }
        //     }
        // }
        // return len;

        // Using HashMap
        // HashMap<Integer, Integer> map = new HashMap<>();
        // int sum = 0;
        // int maxLength = 0;
        // for (int i = 0; i < nums.length; i++) {
        //     sum += nums[i];
        //     // If the entire subarray from 0 to i has sum k
        //     if (sum == k) {
        //         maxLength = i + 1;
        //     }
        //     // Store the first occurrence of the prefix sum
        //     if (!map.containsKey(sum)) {
        //         map.put(sum, i);
        //     }
        //     // Check if there is a previous prefix sum = sum - k
        //     if (map.containsKey(sum - k)) {
        //         int length = i - map.get(sum - k);
        //         maxLength = Math.max(maxLength, length);
        //     }
        // }
        // return maxLength;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 1, 1, 1, 1};
        int k = 3;
        int result = longestSubarray(nums, k);
        System.out.println("Longest subarray length: " + result);
    }
}