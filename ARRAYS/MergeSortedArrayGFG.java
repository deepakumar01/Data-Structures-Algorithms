import java.util.Arrays;
public class MergeSortedArrayGFG {
    public static void mergeArrays(int a[], int b[]) {
        int m = a.length, n = b.length;
        int i=m-1, j=0;
        while(i>=0 && j<n){
            if(a[i]>b[j]){
                int temp = a[i];
                a[i] = b[j];
                b[j] = temp;
                i--;j++;
            }
            else{
                break;
            }
        }
        Arrays.sort(a);
        Arrays.sort(b);

        // Why compare the last of a with the first of b?
        // Because both arrays are already sorted.
        // If the largest element of a is greater than the smallest element of b, they are in the wrong arrays, so we swap them.

        // Using Two pointer approach with temp array
        // Using temp array array
        // int m = a.length;
        // int n = b.length;
        // int temp[] = new int[m + n];
        // for (int i = 0; i < m; i++) {
        //     temp[i] = a[i];
        // }
        // for (int i = 0; i < n; i++) {
        //     temp[i + m] = b[i];
        // }
        // Arrays.sort(temp);
        // for (int i = 0; i < m; i++) {
        //     a[i] = temp[i];
        // }
        // for (int i = 0; i < n; i++) {
        //     b[i] = temp[i + m];
        // }
    }
    public static void main(String[] args) {
        int[] a = {2, 4, 7, 10};
        int[] b = {2, 3};
        mergeArrays(a, b);
        System.out.println("a = " + Arrays.toString(a));
        System.out.println("b = " + Arrays.toString(b));
    }
}
