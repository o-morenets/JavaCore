package interview.EY._2026_11_30_interview;

import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Stream;

public class Interview {

    public static void main(String[] args) {

        // Find 3rd largest number in array
        Integer[] arr = {1, 1, 2, 2, 3, 3, 4, 4, 2};

        Set<Integer> set = new TreeSet<>(Comparator.reverseOrder()); // TreeSet with custom comparator for descending order
        set.addAll(List.of(arr));

        // Get the 3rd largest element
        int count = 0;
        for (Integer num : set) {
            count++;
            if (count == 3) {
                System.out.println("3rd largest number: " + num);
                break;
            }
        }

        // using stream api
        Integer thirdLargest = Stream.of(arr)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(2)
                .findFirst()
                .orElse(null);
        System.out.println("3rd largest number using stream: " + thirdLargest);
    }
}
