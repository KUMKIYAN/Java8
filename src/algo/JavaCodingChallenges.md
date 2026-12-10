Java coding challenges – Practice set
Easy
Array and String problems
1. Find the second-largest element in an array. - Done
2. Find duplicate elements in an array. 
3. Find the frequency of each character in a string.
4. Find the first non-repeating character. - Done
5. Reverse words in a sentence. - Done
6. Check whether two strings are anagrams. - Done
7. Find the missing number in an array. - Done
8. Find the longest substring without repeating characters. - Done
   Medium
   Collections and problem solving
9. Find the top three highest-frequency elements. - Done
10. Find all pairs whose sum equals a target. - Done
11. Find the longest consecutive sequence in an array.
12. Find the first repeated element.
13. Sort employees by salary using Java Streams.
14. Group employees by department using Streams.
15. Find the third-highest distinct salary.
16. Merge two sorted arrays.
17. Find the intersection of two arrays.
18. Find the maximum occurring character in a string.
    Advanced
    Interview-level problems
19. Implement an LRU Cache. - Done
20. Implement a thread-safe Singleton. - Done
21. Implement a producer-consumer problem. - - Done
22. Find the maximum subarray sum.
23. Implement a custom HashMap.
24. Design a rate limiter.
25. Implement a concurrent task executor.


Level 1: Arrays and Strings
1. Find the second-largest element in an array.
2. Find duplicate elements in an array.
3. Find the frequency of each character in a string.
4. Find the first non-repeated character.
5. Find the longest substring without repeating characters.
6. Find the longest consecutive sequence.
7. Find two numbers whose sum equals the target.

                public class TwoSum { 
                    public static void main(String[] args) {
                    int[] numbers = {2, 7, 11, 15, 3, 6};
                    int target = 9;
                    findTwoSum(numbers, target);
                 }
                 static void findTwoSum(int[] numbers, int target) {
                   // Write your logic here
                   }
                }

8. Reverse words in a sentence.
   public class MainPractice {
      public static void main(String[] args) {
        String input = "Java is a powerful programming language";
        reverseWords(input);
   }
   static void reverseWords(String input) {
        // Write your logic here
   }
   }         
9. Check whether two strings are anagrams.
   public class MainPractice {
   public static void main(String[] args) {
        String str1 = "listen";
        String str2 = "silent";
        checkAnagram(str1, str2);
   }
   static void checkAnagram(String str1, String str2) {
        // Write your logic here
   } }
10. Find the top 3 highest-frequency elements.


        public class MainPractice {
            public static void main(String[] args) {
                int[] numbers = {1, 2, 3, 2, 4, 1, 2, 3, 3, 3, 5, 4};
                findTopThree(numbers);
            }
            static void findTopThree(int[] numbers) {
                // Write your logic here
            }
        }

Level 2: Collections and Streams
    record Employee(int id, String name, String department, double salary) {}
    public class EmployeeSorting {
        public static void main(String[] args) {
            List<Employee> employees = Arrays.asList(
                new Employee(1, "John", "IT", 60000),
                new Employee(2, "David", "HR", 45000),
                new Employee(3, "Smith", "IT", 75000),
                new Employee(4, "Mary", "Finance", 55000),
                new Employee(5, "Peter", "HR", 50000),
                new Employee(6, "Alex", "Finance", 65000)
                );
        // Group employees by department using Stream
        System.out.println(collect);
        }
    }
11. Group employees by department using Streams.
12. Find the second-highest salary.
13. Find duplicate elements using Java Streams.
14. Sort employees by salary and name.
15. Find the highest-paid employee in each department.
16. Convert a List into a Map.
17. Find the frequency of words using Streams.
    Level 3: Advanced coding
18. Implement an LRU Cache.
19. Implement a thread-safe Singleton.
20. Implement a custom rate limiter.
21. Implement producer-consumer using BlockingQueue.
22. Implement a basic in-memory MyCalendar.
23. Merge overlapping intervals.
24. Implement retry logic with exponential backoff.
25. Find the maximum subarray sum (Kadane's algorithm).