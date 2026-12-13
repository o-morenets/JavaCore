package misc;

import java.util.Comparator;
import java.util.stream.Collectors;

/**
 * <a href="https://www.youtube.com/shorts/fGJ4LLJgi-Q">6174</a>
 */
public class BlackHoleNumber6174 {

    public static void main(String[] args) {
        for (int i = 1234; i <= 9876; i++) {
            String separator = "";
            long number = i;
            long prevDiff = -1;
            boolean fixedPoint;

            System.out.print(i + ": ");

            do {
                long sortedDesc = getSortedDesc(number);
                long sortedAsc = getSortedAsc(number);
                long diff = sortedDesc - sortedAsc;

                System.out.print(separator + sortedDesc + "-" + sortedAsc + "=" + diff);
                separator = " -> ";

                fixedPoint = diff == prevDiff;
                prevDiff = diff;
                number = diff;
            } while (!fixedPoint);

            System.out.println();
        }
    }

    private static long getSortedDesc(long num) {
        String s = String.valueOf(num).chars()
                .boxed()
                .sorted(Comparator.reverseOrder())
                .map(i -> String.valueOf((char) i.intValue()))
                .collect(Collectors.joining());
        return Long.parseLong(s);
    }

    private static long getSortedAsc(long num) {
        String s = String.valueOf(num).chars()
                .sorted()
                .mapToObj(i -> String.valueOf((char) i))
                .collect(Collectors.joining());
        return Long.parseLong(s);
    }
}
