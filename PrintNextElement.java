public class PrintNextElement {
    public static void main(String[] args) {
        int[] arr = {17, 34, -99, 33, 67, 1, 89, 97};
        int target = 97;
        int ans = linearsearch(arr, target);
        System.out.println(ans);
    }
    static int linearsearch (int[] arr,int target){
        if(arr.length==0) {
            return -1;
        }
        for (int i=0 ; i<arr.length; i++) {
            if (arr[i] == target && i!=arr.length-1) return arr[i+1];
            if(arr[i]==target && i==arr.length-1) return arr[0];

        }
        return -1;

    }
}
