public class SmallestElement {
    public static void main(String[] args) {
        int[] arr = {17, 34, -99, 33, 67, 1, -89, -97};
        int ans = searchSmallest(arr);
        System.out.println(ans);
    }
    static int i =0;
    static int min =Integer.MAX_VALUE;
    static int searchSmallest  (int[] arr){
        if(arr[i]<min) min = arr[i];
        if(i<arr.length-1) {
            i++;
            return searchSmallest(arr);
        }
        return min;
    }
}
