/*
Problem:
  Given an array with any number of sheep and only one wolf,
  if the last element of the array is the wolf, return "Pls go away and stop eating my sheep".
  Otherwise, return "Oi! Sheep number N! You are about to be eaten by a wolf!" where N is the sheep's position in the queue.

Inputs:
- Array of strings

Outputs:
- String

Examples:
Input: ["sheep", "sheep", "sheep", "wolf", "sheep"]
Output: "Oi! Sheep number 1! You are about to be eaten by a wolf!"

Input: ["sheep", "sheep", "wolf"]
Output: "Pls go away and stop eating my sheep" 

Algorithm:
- Create integer variable sheepInDanger and initialize it to the length of the input minus 1
- Iterate through the input array to the length of the input array minus 1
  - If the element at the current iteration is "wolf",
    return "Oi! Sheep number [sheepInDanger]! You are about to be eaten by a wolf!"
  - Decrement sheepInDanger
- Return "Pls go away and stop eating my sheep" 

*/

public class ZywOo {

  public static String warnTheSheep(String[] array) {
    int sheepInDanger = array.length - 1;
    
    for (int i = 0; i < array.length - 1; i++) {
      if (array[i] == "wolf") return "Oi! Sheep number " + sheepInDanger + "! You are about to be eaten by a wolf!";
      sheepInDanger--;
    }
    
    return "Pls go away and stop eating my sheep";
  }

}