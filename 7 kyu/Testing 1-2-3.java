/*
Problem: Write a function which takes a list of strings and returns each line prepended by the correct number.

Input: List<String>

Output: List<String>

Examples:
[] --> []
["a", "b", "c"] --> ["1: a", "2: b", "3: c"]

Algorithm:
  - Create a new ArrayList of strings named newList
  - Create integer variable "i"
  - Create iterator variable "it"
  - Loop through the input list using iterator while newList has another value
    - Add an item to newList. This item is i + ": " + the content at the current iteration of the input list
  - Return newList
*/

import java.util.*;

public class LineNumbering {
    public static List<String> number(List<String> lines) {
        ArrayList<String> newList = new ArrayList<String>();
        
        Iterator<String> it = lines.iterator();
        int i = 1;
        
        while(it.hasNext()) {
          newList.add(i + ": " + it.next());
          
          i++;
        }
        
        return newList;
    }
}