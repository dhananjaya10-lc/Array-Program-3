import java.util.*;

public class DeleteElement {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4};
        int index = 2;

        int[] result = new int[arr.length - 1];

        for (int i = 0, j = 0; i < arr.length; i++) {
            if (i != index) {
                result[j++] = arr[i];
            }
        }

        System.out.println(Arrays.toString(result));
    }
}