/*
Problem:
Given a string, reverse the order of the words in the string and return it.
Strings given will be separated by only one space and there are no leading or trailing spaces.

Inputs:
- String

Outputs:
- String

Examples:
"The greatest victory is that which requires no battle" --> "battle no requires which that is victory greatest The"

Algorithm:
- Split the input string into an array of strings
- Create a String variable reversedSentence
- Iterate through the array of strings in reverse
  - For each iteration, append the string at the current element in the array along with a space to reversedSentence
- Trim the trailing space from reversedSentence
- Return reversedSentence

*/

public class ReverseWords{
  public static String reverseWords(String str){
    String reversedSentence = "";
    String regex = "[\s]";
    String[] splitSentence = str.split(regex);
    
    for (int i = splitSentence.length - 1; i >= 0; i--) {
      reversedSentence += splitSentence[i] + " ";
    }  
   
    return reversedSentence.trim();
  }
}