package e_binarysearch.a_onedimentional;
import java.util.PriorityQueue;

class pair{
    double dist;
    int index;
    pair(double dist,int index){
        this.dist = dist;
        this.index = index;
    }
}
public class o_MinimiseMaximumDistanceToGasStations {
        public static void main(String[] args) {
        int[] arr = {1,13,17,23,29,33,37};
        System.out.println(gas(arr,18));
        System.out.println(usingBS(arr, 18));
    }
    // BEST Solution
    static double usingBS(int[] arr,int k){
        double start = 0;
        double end = 0;
        for(int i = 0; i < arr.length - 1; i++){
            end = Math.max(end,arr[i+1] - arr[i]);
        }
        double dif = 1e-6;
        double ans = 0;
        while(end - start > dif){
            double mid = (start + end) / (2.0);
            if(fun(arr,mid) > k){
                start = mid;
            } else {
                ans = mid;
                end = mid;
            }
        }
        return ans;
    }
    static int fun(int[] arr,double dist){
        int count = 0;
        for(int i = 0; i < arr.length - 1; i++){
            int newDist = (int)((arr[i+1] - arr[i]) / dist);
            if((arr[i+1] - arr[i]) == (dist * newDist)) newDist--;
            count += newDist;
        }
        return count;
    }
    // BETTER Solution
    static double gas(int[] arr,int k){
        PriorityQueue<pair> pq = new PriorityQueue<>((a,b) -> Double.compare(b.dist,a.dist));
        int[] gasStationsPlaced = new int[arr.length - 1];
        for(int i = 0; i < arr.length - 1; i++){
            pq.add(new pair(arr[i+1] - arr[i],i));
        }
        for(int i = 1; i <= k; i++){
            pair max = pq.peek();
            pq.poll();
            int index = max.index;
            gasStationsPlaced[index]++;
            double dist = (arr[index + 1] - arr[index]);
            double newSecLength = dist / (double)(gasStationsPlaced[index] + 1);
            pq.add(new pair(newSecLength,index));
        }
        return pq.peek().dist;
    }
}
