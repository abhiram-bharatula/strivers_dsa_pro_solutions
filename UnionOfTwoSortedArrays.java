/*
 * 713. Union of Two Sorted Arrays
 *
 * Given two sorted arrays nums1 and nums2, return an array that
 * contains the union of these two arrays. The elements in the union
 * must be in ascending order.
 *
 * The union of two arrays is an array where all values are distinct
 * and are present in either the first array, the second array, or both.
 *
 * Example 1:
 * Input:  nums1 = [1, 2, 3, 4, 5], nums2 = [1, 2, 7]
 * Output: [1, 2, 3, 4, 5, 7]
 * Explanation:
 *   The elements 1, 2 are common to both, 3, 4, 5 are from nums1,
 *   and 7 is from nums2.
 *
 * Example 2:
 * Input:  nums1 = [3, 4, 6, 7, 9, 9], nums2 = [1, 5, 7, 8, 8]
 * Output: [1, 3, 4, 5, 6, 7, 8, 9]
 * Explanation:
 *   The element 7 is common to both, 3, 4, 6, 9 are from nums1,
 *   and 1, 5, 8 are from nums2.
 *
 * Constraints:
 * - 1 <= nums1.length, nums2.length <= 1000
 * - -10^4 <= nums1[i], nums2[i] <= 10^4
 * - Both nums1 and nums2 are sorted in non-decreasing order.
 */



public class UnionOfTwoSortedArrays {

    public int remove(int[] arr){
        int n=arr.length;
        if(n==1){
            return 1;
        }
        else{
            int count=1;
            int l=0;
            int r=1;
            while(r!=n){
                if(arr[l]==arr[r]){
                    r++;
                }
                else if(arr[l]!=arr[r]){
                    l++;
                    arr[l]=arr[r];
                    r++;
                    count++;
                }
            }
            return count;
        }
    }

    public int size(int[] num1,int n1,int[] num2,int n2){
        
        int count=0;
        int p1=0;
        int p2=0;

        while(p1!=n1 && p2!=n2){
            if(num1[p1]==num2[p2]){
                count++;
                p1++;
                p2++;
            }
            else if(num1[p1]>num2[p2]){
                count++;
                p2++;
            }
            else{
                count++;
                p1++;
            }
        }
        if(p1==n1){
            while(p2!=n2){
                count++;
                p2++;
            }
        }
        else if(p2==n2){
            while(p1!=n1){
                count++;
                p1++;
            }
        }

        return count;
    }

    public int[] unionArray(int[] nums1, int[] nums2) {
        
        int n1=remove(nums1);
        int n2=remove(nums2);
        int n=size(nums1,n1,nums2,n2);
        int[] arr=new int[n];
        int p1=0;
        int p2=0;
        int p=0;
        while(p1!=n1 && p2!=n2){
            if(nums1[p1]==nums2[p2]){
                arr[p++]=nums1[p1];
                p1++;
                p2++;
            }
            else if(nums1[p1]>nums2[p2]){
                arr[p++]=nums2[p2];
                p2++;
            }
            else{
                arr[p++]=nums1[p1];
                p1++;
            }
        }   

        if(p1==n1){
            while(p2!=n2){
                arr[p++]=nums2[p2];
                p2++;
            }
        }
        else if(p2==n2){
            while(p1!=n1){
                arr[p++]=nums1[p1];
                p1++;
            }
        }

        return arr;

    }
}