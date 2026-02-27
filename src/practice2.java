import java.util.Arrays;

public class practice2{
    public static void main(String[] args){
        int[] arr = {34,65,87,69,35};
        System.out.println(max(arr));
    }

    static int max (int[] arr)
    {
        int maxVal = 0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>maxVal){
                maxVal = arr[i];
            }
        }
        return maxVal;
    }
}