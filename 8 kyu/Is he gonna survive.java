/*
Problem:
  Given an input of number of bullets and number of dragons, determine if the hero has enough
  bullets to defeat the dragons.

Inputs:
- Integer
- Integer

Outputs:
- Boolean

Examples:
- 10 bullets, 5 dragons -> True
- 7 bullets, 4 dragons -> False
- 0 bullets, 1 dragons -> False

Algorithm:
- Iterate from 0 to the number of dragons, but not including the number of dragons
  - Subtract 2 from bullets
- If bullets is less than 0, return false
  - Else, return true

*/

class Solution {
  public static boolean hero(int bullets, int dragons) {
    for (int i = 0; i < dragons; i++) {
      bullets -= 2;
    }

    if (bullets < 0) {
      return false;
    } else {
      return true;
    }
  }
}