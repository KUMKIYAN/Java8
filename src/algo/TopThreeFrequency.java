package algo;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TopThreeFrequency {

    public static void findTopThree(int[] arr) {
        // Write your logic here

        Map<Integer, Long> collect = Arrays.stream(arr).boxed().collect(Collectors.groupingBy(Function.identity(),
                Collectors.counting()));

        collect.entrySet().stream()
                .sorted(Map.Entry.<Integer, Long>comparingByValue().reversed())
                .limit(3)
                .forEach(System.out::println);

    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 2, 4, 1, 2, 3, 3, 3, 4, 4, 4, 4, 5};

        findTopThree(arr);
    }
}