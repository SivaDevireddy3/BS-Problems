package e_binarysearch.a_onedimentional;

public class m_BookAllocation {
    public static void main(String[] args) {
        // Given an array ‘arr’ of integer numbers, ‘arr[i]’ represents the number of pages in the ‘i-th’ book.
        // There are ‘m’ number of students, and the task is to allocate all the books to the students.
        // Allocate books in such a way that:
        // 1. Each student gets at least one book.
        // 2. Each book should be allocated to only one student.
        // 3. Book allocation should be in a contiguous manner.
        // You have to allocate the book to ‘m’ students such that the maximum number of pages assigned to a student is minimum.
        // If the allocation of books is not possible, return -1

        int[] arr = {28,46,28,49,24};
        System.out.println(findPages(arr, 4));
    }
    static int findPages(int[] arr,int m) {
        // Write your code here.
        if(m > arr.length) return -1;
        int start = 0;
        int end = 0;
        for(int i : arr){
            start = Math.max(start,i);
            end += i;
        }
        int ans = start;
        while(start <= end){
            int mid = (start + end) / 2;
            if(fun(arr,mid) <= m){
                ans = mid;
                end = mid - 1;
            }
            else start = mid + 1;
        }
        return ans;
    }
    static int fun(int[] arr,int pages){
        int count = 0;
        int totalPages = 0;
        for(int i = 0; i < arr.length; i++){
            if((totalPages + arr[i]) <= pages) totalPages += arr[i];
            else {
                count++;
                totalPages = arr[i];
            }
        }
        if(totalPages != 0) count++;
        return count;
    }
}
