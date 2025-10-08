public class MaxSum {
    public static void main(String[] args) {
        int[][] arr = {{5,4,7},{5,8,1},{3,4,5}};
        int ans= Maxi(arr);
        System.out.println(ans);
    }

    static int Maxi(int[][]arr) {
        int i= -1;
        int max = Integer.MIN_VALUE;
        for (int row =0; row < arr.length; row++){
            int sum =0;
            for(int col=0; col < arr[row].length; col++){
                sum+=arr[row][col];
            }if(sum>max){
                max=sum;
                i=row;
            }
            }
        return i;
    }

}



