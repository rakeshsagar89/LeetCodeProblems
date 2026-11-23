package LeetCodeProblems;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class Streams {
    private static final Logger logger = Logger.getLogger(Streams.class.getName());

    public static void printWithGap(Object msg){
        System.out.println(msg);
        System.out.println();
    }

    public static void main(String[] args) {

// Even Numbers
        List<Integer> nums = Arrays.asList(5, 2, 8, 2, 3, 8, 6);
        List<Integer> result = nums.stream().distinct().filter(n-> n%2 == 0).sorted().toList();
//        logger.info("Filtering EVEN Numbers : "+result);
        printWithGap("Filtering EVEN Numbers : "+result);

//Count word frequency
        String text = "apple banana apple orange banana apple";
        Map<Object, Long> mapData = Arrays.stream(text.split(" ")).collect(Collectors.groupingBy(w->w,Collectors.counting()));
//        logger.info("Count Word Frequency : " + mapData);
        printWithGap("Count Word Frequency : " + mapData);

//Find average salary of employees
        class Employee {
            String name;
            double salary;
            Employee(String n, double s) { name = n; salary = s; }
            double getSalary() { return salary; }
        }
        List<Employee> emps = Arrays.asList(
                new Employee("A", 50000),
                new Employee("B", 60000),
                new Employee("C", 70000)
        );
        double avg = emps.stream().collect(Collectors.averagingDouble(Employee::getSalary));
        printWithGap("Find Avg Salary of employee : " +avg);

// Flatten list of Strings
        List<String> words = Arrays.asList("Java", "Python");
        List<String> chars = words.stream()
                .flatMap(w -> Arrays.stream(w.split("")))
                .toList();
        printWithGap("Flatten list of Strings : "+ chars);

//Diff of map and flat map
        List<String> data = Arrays.asList("Hello", "World");
        data.stream().map(w-> Arrays.stream(w.split(""))).forEach(System.out::println);  //it prints stream object reference
        System.out.println();

        data.stream().flatMap(w->Arrays.stream(w.split(""))).forEach(System.out::println); // it prints flattened string
        System.out.println();

        data.stream().map(w-> Arrays.asList(w.split(""))).forEach(System.out::println); // it prints characters of word not flatten
        System.out.println();


//Reduce and collect
        List<Integer> numbers = Arrays.asList(0,1,2,3);
        int sumResult = numbers.stream().reduce(0,Integer::sum);
        printWithGap("Adding numbers using Reduce : "+sumResult);

        List<Integer> collectedNum = numbers.stream().toList();
        printWithGap("Collected numbers from array using Collect : "+collectedNum);


//Finding Vowels in a String
        String str = "Java Interview";
        long numb = str.toLowerCase().chars().filter(c->"aeiou".indexOf(c)!=-1).count();
        System.out.println("Finding vowels : "+numb);

//duplicate chars
        String strData = "programming";
        Map<Character, Integer> map = new HashMap<>();
        for(char ch : strData.toCharArray()){
//            if()
        }

    }

}
