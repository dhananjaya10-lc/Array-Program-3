import java.util.LinkedHashSet;

public class UnionArray {
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3};
        int[] arr2 = {3, 4, 5};

        LinkedHashSet<Integer> union = new LinkedHashSet<>();

        for (int num : arr1) {
            union.add(num);
        }

        for (int num : arr2) {
            union.add(num);
        }

        System.out.print("Union Array: {");
        
        int count = 0;
        for (int num : union) {
            if (count > 0)
                System.out.print(",");
            System.out.print(num);
            count++;
        }
        
        System.out.println("}");
    }
}