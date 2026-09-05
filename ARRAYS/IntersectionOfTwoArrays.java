import java.util.*;

public class IntersectionOfTwoArrays {

    public static int[] intersection(int[] nums1, int[] nums2) {
        

        // My brute force approach using Arrays.sort, Visited array, ArrayList and HashSet
        // Arrays.sort(nums1);
        // Arrays.sort(nums2);
        // int m = nums1.length;
        // int n = nums2.length;
        // int[] vis = new int[n];
        // ArrayList<Integer> list = new ArrayList<>();
        // for (int i = 0; i < m; i++) {
        //     for (int j = 0; j < n; j++) {
        //         if(nums2[j]>nums1[i]) break;
        //         if (nums1[i] == nums2[j] && vis[j] == 0) {
        //             list.add(nums1[i]);
        //             vis[j] = 1;
        //             break;
        //         }
        //     }
        // }
        // HashSet<Integer> set = new HashSet<>();
        // ArrayList<Integer> newList = new ArrayList<>();
        // for (int nums : list) {
        //     if (!set.contains(nums)) {
        //         set.add(nums);
        //         newList.add(nums);
        //     }
        // }
        // int[] ans = new int[newList.size()];
        // for (int i = 0; i < ans.length; i++) {
        //     ans[i] = newList.get(i);
        // }
        // return ans;

        // Without using second list
        // Set does not have .get() function so we used enhance for loop
        // HashSet<Integer> set = new HashSet<>();
        // for(int nums:list){
        //     if(!set.contains(nums)){
        //         set.add(nums);
        //     }
        // }
        // int[] ans = new int[set.size()];
        // int index=0;
        // for(int nums:set){
        //     ans[index++] = nums;
        // }
        // return ans;
    }
    public static void main(String[] args) {
        int[] nums1 = {1, 2, 2, 1};
        int[] nums2 = {2, 2};
        int[] result = intersection(nums1, nums2);
        System.out.println(Arrays.toString(result));
    }
}
