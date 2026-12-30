/*
Problem:
Given a string, determine whether every alphabetical character in the string in capitalized.

Inputs:
- String

Outputs:
- Boolean

Examples:
"c" -> False
"C" -> True
"hello I AM DONALD" -> False
"HELLO I AM DONALD" -> True
"ACSKLDFJSgSKLDFJSKLDFJ" -> False
"ACSKLDFJSGSKLDFJSKLDFJ" -> True

Algorithms:
- If input string converted to uppercase equals input string,
  - Return true
- Else
  - Return false

*/

public class Kata {
    public static boolean isUpperCase(String s) {
        return s.toUpperCase() == s;
    }
}