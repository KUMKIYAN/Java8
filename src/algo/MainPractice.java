package algo;

import java.util.*;
import java.util.stream.*;

public class MainPractice {

    public static int longestConsecutive(int[] arr) {
        Set<Integer> collect = Arrays.stream(arr).boxed().collect(Collectors.toSet());
        int longConsecutiveLength = 0;
        for(int num : collect){
            if(!collect.contains(num-1)){
                int currentNumber = num;
                int currentConsecutiveLength = 1;
                while(collect.contains(currentNumber+1)){
                    currentNumber++;
                    currentConsecutiveLength++;
                }
                longConsecutiveLength = Math.max(longConsecutiveLength, currentConsecutiveLength);
            }
        }
        return longConsecutiveLength;
    }

    public static void main(String[] args) {

        int[] arr = {100, 4, 200, 1, 3, 2};

        int result = longestConsecutive(arr);

        System.out.println("Longest Consecutive Sequence Length: " + result);
    }
}