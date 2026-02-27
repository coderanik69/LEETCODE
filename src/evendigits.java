public class evendigits {
    public static void main(String[] args) {
        int[] arr = {42, 7, 898, 134543, 5644345, 914234234};
        System.out.println(findNumbers(arr));

    }
    static int findNumbers(int[] nums){
        int count=0;
        for(int num : nums){
            if(even(num))
                count++;
        }
        return count;
    }
    //functions to check whether a number of digits is even or not
    static boolean even(int num){
        int numberDigits = numberDigits(num);
        if(numberDigits%2==0)
            return true;
        else
            return false;
    }

    static int numberDigits(int num){
        int count=0;
        while(num>0){
            count++;
            num=num/10;
        }
        return count;
    }



}
