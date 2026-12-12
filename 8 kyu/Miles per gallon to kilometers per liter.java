/*
Problem:
Display the number of kilometers per liter (output) based on the number of miles per imperial gallon (input).
Make sure to round off the result to two decimal points.

Input:
- Integer

Output:
- Double

Examples: 
- 1 Imperial Gallon = 4.54609188 litres
- 1 Mile = 1.609344 kilometres
- 10 mpg = 3.54

Algorithm:
- Create variable conversionFactor = (1.609344 / 4.54609188)
- Create variable mpgToKpl = input mpg * conversionFactor
- Round mpgToKpl to two decimals
- Return mpgToKpl

*/

public class Converter {
  public static double mpgToKPM(int mpg) {
    double conversionFactor = 1.609344 / 4.54609188;
    double mpgToKpl = mpg * conversionFactor;
    
    mpgToKpl = Math.round(100.0 * mpgToKpl) / 100.0;
    
    return mpgToKpl;
  }
}