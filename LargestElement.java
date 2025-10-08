public class LargestElement {
    public static void main(String[] args) {
        int[] arr = {17, 34, -99, 33, 67, 1, -89, -97};
        int ans = searchLargest(arr);
        System.out.println(ans);
    }
    static int i=0;
    static int max=Integer.MIN_VALUE;
    static int searchLargest(int[] arr){
        if(arr[i]>max) max=arr[i];
        if(i<arr.length-1){
            i++;
            return searchLargest(arr);
        }
        return max;
    }
}
