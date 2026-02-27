import java.util.Arrays;

public class find_min {
    public static void main(String[] args) {
        int[] arr = {42, 7, 89, 13, 56, 91, 28, 64, 3, 75};
        System.out.println(min(arr));
    }

    public static int min(int[] arr) {
        int ans = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < ans)
                ans = arr[i];
        }
        return ans;
    }
}


