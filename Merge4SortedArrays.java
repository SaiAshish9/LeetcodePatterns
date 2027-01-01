// Online Java Compiler (Editor)
// Write and run Java online using this editor.

import java.util.*;

class Main {

    private static int[] merge(int[] arr1, int[] arr2){
        int m = arr1.length;
        int n = arr2.length;
        int k = 0;
        int[] res = new int[m+n];
        int left = 0;
        int right = 0;

        while (left < m && right < n) {
            if (arr1[left] <= arr2[right]) {
                res[k++] = arr1[left++];
            } else {
                res[k++] = arr2[right++];
            }
        }


        if (left < m) {
            while (left < m) {
                res[k++] = arr1[left++];
            }
        }

        if (right < n) {
            while (right < n) {
                res[k++] = arr2[right++];
            }
        }

        System.out.println(Arrays.toString(res));

        return res;
    }
    
    public static void main(String[] args) {
        int[] arr1 = {1,2,3,4};
        int[] arr2 = {3,5,6};
        int[] arr3 = {7,8};
        int[] arr4 = {9};
        System.out.println(Arrays.toString(merge(merge(arr1, arr2), merge(arr3, arr4))));
    }
}
