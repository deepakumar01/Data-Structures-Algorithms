package ARRAYS;
import java.util.ArrayList;
import java.util.Arrays;
public class MergeSortedArrayLeetcode {

    public static void merge(int[] nums1, int m, int[] nums2, int n) {

        int idx=m+n-1;
        int i=m-1;
        int j=n-1;
        while(i>=0 && j>=0){
            if(nums1[i]>=nums2[j]){
                nums1[idx--]=nums1[i--];
            }
            else{
                nums1[idx--]=nums2[j--];
            }
        }
        // does not require
        // while(i>=0){
        //     nums1[idx--]=nums1[i--];
        // }
        
        // Copy remaining elements from nums2
        while(j>=0){
            nums1[idx--]=nums2[j--];
        }

        //With extra space using array
        // int[] temp = new int[m+n];
        // int i=0,j=0;
        // int index=0;
        // while(i<m && j<n){
        //     if(nums1[i]<=nums2[j]){
        //         temp[index++]=nums1[i];
        //         i++;
        //     }
        //     else{
        //         temp[index++]=nums2[j];
        //         j++;
        //     }
        // }
        // while(i<m){
        //     temp[index++]=nums1[i];
        //     i++;
        // }
        // while(j<n){
        //     temp[index++]=nums2[j];
        //     j++;
        // }
        // int idx=0;
        // for(int k=0;k<temp.length;k++){
        //     nums1[idx++] = temp[k];
        // }

        //With extra space using ArrayList
        // ArrayList<Integer> list = new ArrayList<>();
        // int i=0,j=0;
        // while(i<m && j<n){
        //     if(nums1[i]<=nums2[j]){
        //         list.add(nums1[i]);
        //         i++;
        //     }
            
        //     else{
        //         list.add(nums2[j]);
        //         j++;
        //     }
            
        // }
        // while(i<m){
        //     list.add(nums1[i]);
        //     i++;
        // }
        // while(j<n){
        //     list.add(nums2[j]);
        //     j++;
        // }
        // int idx = 0;
        // for(int nums:list){
        //     nums1[idx++] = nums;
        // }
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 2, 3, 0, 0, 0};
        int m = 3;
        int[] nums2 = {2, 5, 6};
        int n = 3;
        merge(nums1, m, nums2, n);
        System.out.println("Merged Array: " + Arrays.toString(nums1));
    }
}