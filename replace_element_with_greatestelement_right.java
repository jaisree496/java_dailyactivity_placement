import java.util.*;

public class replace_element_with_greatestelement_right {

    public static void replaceElements(int arr[]) {

        int maxRight = -1;

        for(int i = arr.length - 1; i >= 0; i--) {

            int current = arr[i];
            arr[i] = maxRight;

            if(current > maxRight) {
                maxRight = current;
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter array elements:");
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        replaceElements(arr);

        System.out.println("Modified Array:");
        for(int num : arr) {
            System.out.print(num + " ");
        }
    }
}