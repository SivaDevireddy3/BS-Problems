package e_binarysearch.a_onedimentional;

public class p_MedianOfTwoSortedArrays {
    public static void main(String[] args) {
        
    }
    // BETTER Solution Without Using Extra Array
    static double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n1 = nums1.length;
        int n2 = nums2.length;
        int len = n1 + n2;
        int count = 0;
        int i = 0;
        int j = 0;
        int ind1 = len / 2;
        int ind2 = ind1 - 1;
        int ele1 = -1;
        int ele2 = -1;
        while(i < n1 && j < n2){
            if(nums1[i] <= nums2[j]){
                if(count == ind1) ele1 = nums1[i];
                if(count == ind2) ele2 = nums1[i];
                i++;
                count++;
            } else {
                if(count == ind1) ele1 = nums2[j];
                if(count == ind2) ele2 = nums2[j];
                j++;
                count++;
            }
        }
        while(i < n1){
            if(count == ind1) ele1 = nums1[i];
            if(count == ind2) ele2 = nums1[i];
            i++;
            count++;
        }
        while(j < n2){
            if(count == ind1) ele1 = nums2[j];
            if(count == ind2) ele2 = nums2[j];
            j++;
            count++;
        }
        if(len % 2 == 1) return (double)(ele1);
        double sum = ele1 + ele2;
        return (double)(sum / 2);
    }
}
