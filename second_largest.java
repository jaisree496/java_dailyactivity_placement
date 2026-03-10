
public class second_largest {

    public static int getSecondLargest(int[] arr) {
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for(int num : arr){
            if(num > first){
                second = first;
                first = num;
            }
            else if(num > second && num != first){
                second = num;
            }
        }

        return second;
    }

    public static void main(String[] args) {

        int arr[] = {10, 5, 20, 8};

        int result = getSecondLargest(arr);

        System.out.println("Second Largest = " + result);
    }
}