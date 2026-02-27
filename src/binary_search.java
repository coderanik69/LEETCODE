public class binary_search
{
    public static void main(String[] args){
        int[] arr = { -18 , -12 , -8 , 0 , 4, 65, 456, 8979, 84233};
        int target = 4560;
        int ans=binarySearch(arr,target);
        int ceil=ceiling(arr,target);
        int floor = flooring(arr,target);
        System.out.println(ans);
        System.out.println(ceil);
        System.out.println(floor);
    }
    static int binarySearch(int[] arr,int target) {
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (target < arr[mid])
                end = mid - 1;
            else if (target > arr[mid])
                start = mid + 1;
            else
                return mid;
        }
        return end;
    }
    static int ceiling(int[] arr, int target){
        int start=0;
        int end=arr.length -1;

        while(start<=end){
            int mid = start + (end -start)/2;
            if(target < arr[mid])
                end = mid - 1;
            else if (target > arr[mid])
                start = mid + 1;
            else
                return mid;
        }
        return start;
    }
    static int flooring(int[] arr, int target){
        int start = 0;
        int end = arr.length -1;
        while(start<=end){
            int mid = start + (end - start)/2;
            if(target < arr[mid])
                end = mid - 1;
            else if (target > arr[mid])
                start = mid + 1;
            else
                return mid;
        }
        return end;
    }
}
