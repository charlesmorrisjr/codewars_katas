/*
Problem:
Create a function which answers the question "Are you playing banjo?".
If your name starts with the letter "R" or lower case "r", you are playing banjo!

Input:
- String

Output:
- String

Example:
name = "Richard" -> return "Richard plays banjo"
name = "richard" -> return "richard plays banjo"
name = "Charles" -> return "Charles does not play banjo"

Algorithm:
- Convert the name to lowercase
- Extract the first letter of the input string
- If the letter is "r", return input name +" plays banjo";
- If the letter is "r", return input name +" does not play banjo";
  - Else, return input name + " does not play banjo"

*/

public class Banjo {
  public static String areYouPlayingBanjo(String name) {
    if (name.toLowerCase().charAt(0) == 'r') {
      return name + " plays banjo";
    } else {
      return name + " does not play banjo";
    }
  }
}