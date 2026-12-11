/*
Problem: Your classmates asked you to copy some paperwork for them. You know that there are 'n' classmates and the paperwork has 'm' pages.
Your task is to calculate how many blank pages do you need. If n < 0 or m < 0 return 0.

Examples:
n= 5, m=5: 25
n=-5, m=5:  0

Input:
- Integer
- Integer

Output:
- Integer

Algorithm:
- If input variables n or m are less then 0, return 0;
- Return n * m;

*/

public class Paper
{
  public static int paperWork(int n, int m) 
  {
    if (n < 0 || m < 0) return 0;
    
    return n * m;
  }
}