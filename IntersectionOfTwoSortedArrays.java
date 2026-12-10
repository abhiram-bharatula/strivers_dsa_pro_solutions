public class IntersectionOfTwoSortedArrays {

    public int size(int[] nums1,int[] nums2){
        int n1=nums1.length;
        int n2=nums2.length;
        int p1=0;
        int p2=0;
        int count=0;
        while(p1!=n1 && p2!=n2){
            if(nums1[p1]<nums2[p2]){
                p1++;
            }
            else if(nums2[p2]<nums1[p1]){
                p2++;
            }
            else{
                count++;
                p1++;
                p2++;
            }
        }

        return count;
    }

    public int[] intersectionArray(int[] nums1, int[] nums2) {
        int n=size(nums1,nums2);
        int[] arr= new int[n];
        int p=0;
        int p1=0;
        int p2=0;
        int n1=nums1.length;
        int n2=nums2.length;
        while(p1!=n1 && p2!=n2){
            if(nums1[p1]==nums2[p2]){
                arr[p++]=nums1[p1];
                p1++;
                p2++;
            }
            else if(nums1[p1]>nums2[p2]){
                p2++;
            }        
            else{
                p1++;
            }   
        }

        return arr;

    }
}