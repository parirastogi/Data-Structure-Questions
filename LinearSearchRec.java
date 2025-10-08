public class LinearSearchRec {
    public static void main(String[] args) {
        int[] arr = {17, 34, -99, 33, 67, 1, 89, 97};
        int target = 89;
        int ans = linearsearch(arr, target);
        System.out.println(ans);
    }
    static int i=0;
    static int linearsearch (int[] arr, int target){
        if(arr.length==0) {
            return -1;
        }
        if (arr[i] == target) return i;
        if(i< arr.length-1){
            i++;
            return linearsearch(arr, target);
        }
        return -1;
    }
}
