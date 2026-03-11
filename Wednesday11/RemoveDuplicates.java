package Wednesday11;

import java.util.*;

public class RemoveDuplicates {

    public static void main(String[] args) {

        // Original list with duplicates
        List<Integer> numbers = new ArrayList<>(Arrays.asList(10, 20, 30, 20, 40, 10, 50));

        System.out.println("Original List: " + numbers);

        // Convert List to Set (removes duplicates)
        Set<Integer> set = new HashSet<>(numbers);

        // Convert Set back to List
        List<Integer> uniqueList = new ArrayList<>(set);

        System.out.println("List after removing duplicates: " + uniqueList);
    }
}