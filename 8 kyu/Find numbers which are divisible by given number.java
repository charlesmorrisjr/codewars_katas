/*
Problem:
  Given a function with an array of numbers, return an array that contains only the numbers divisible by a given number.
  
Inputs:
- Array of integers
- Integer

Output:
- Array of integers

Example:
[1, 2, 3, 4, 5, 6], 2 --> [2, 4, 6]

Algorithm:
- Create a new array list of integers divisibleNumbersList
- Iterate through the given array list
  - If dividing the integer at the current iteration by the given divider has a remainder of zero,
    append the integer at the current iteration to divisibleNumbersList
- Create a new integer array divisibleNumbers the same length as divisibleNumbersList
- Iterate through divisibleNumbers
  - Copy the value at each iteration from divisibleNumbersList to divisibleNumbers
- Return divisibleNumbers

*/
import java.util.ArrayList;
import java.util.List;

public class EvenNumbers {
  public static int[] divisibleBy(int[] numbers, int divider) {
    List<Integer> divisibleNumbersList = new ArrayList<>();
    for (int i = 0; i < numbers.length; i++) {
      if (numbers[i] % divider == 0) {
//         System.out.println(numbers[i]);
        divisibleNumbersList.add(numbers[i]);
      }
    }
    System.out.println(divisibleNumbersList);
    
    int[] divisibleNumbers = new int[divisibleNumbersList.size()];

    for (int i = 0; i < divisibleNumbersList.size(); i++) {
      divisibleNumbers[i] = divisibleNumbersList.get(i);
    }
    
    return divisibleNumbers;
  }
}