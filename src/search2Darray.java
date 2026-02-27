import java.util.Arrays;

public class search2Darray {
    public static void main(String[] args){
        int[][] arr = {
                {24,56,71},
                {34,5645,9345,45,3423},
                {345,93},
                {84,4242,784,999},
                {485,749,900}
        };
        int target = 422;
        int[] ans=search(arr,target);
        System.out.println(Arrays.toString(ans));
        System.out.println(Integer.MIN_VALUE);
    }
    public static int[] search(int[][] arr,int target){
        for(int row=0;row<arr.length;row++)
            for(int col=0;col<arr[row].length;col++){
                if(arr[row][col]==target)
                    return new int[]{row,col};
            }
        return new int[]{-1,-1};
    }
}
