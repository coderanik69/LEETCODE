import java.util.*;
public class number_linear_search {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] arr= new int[10];
        System.out.println("Enter the elements : ");
        for(int i=0;i<arr.length;i++){
            arr[i] =sc.nextInt();
        }
        System.out.print("Enter the target : ");
        int target=sc.nextInt();


        int startingRange= 3;
        int endingRange= 9;

        System.out.println(search(arr,target,startingRange,endingRange));
    }
    public static boolean search(int[] arr,int target , int stRange , int endRange){
        for(int i=stRange;i<endRange;i++){
            if(arr[i]==target)
                return true;
        }
        return false;
    }
}
