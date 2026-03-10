import java.util.*;

public class duplicate_integer {

    public static int findDuplicate(int arr[]) {
        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {
            if (set.contains(num)) {
                return num;
            }
            set.add(num);
        }

        return -1; 
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int result = findDuplicate(arr);

        if (result != -1)
            System.out.println("Duplicate number = " + result);
        else
            System.out.println("No duplicate found");
    }
}