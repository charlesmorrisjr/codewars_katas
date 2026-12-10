/*
Problem: For a given quantity and price (per mango), calculate the total cost of the mangoes. Every third mango is free.

Input:
- quantity: int
- price: int

Output:
- Integer

Examples:
- 3 mangoes, $3 each -> 2 * 3 = $6
- 4 mangoes, $3 each -> 3 * 3 = $9
- 6 mangoes, $3 each -> 4 * 3 = $12

Algorithm:
  - Divide the quantity by 3 and set it to variable "howManyThirdMangoes"
  - Subtract the howManyThirdMangoes from the total quantity
  - Multiply the result by the price and return it

*/

public class Mango {
  public static int mango(int quantity, int price){
    int howManyThirdMangoes = quantity / 3;
    return (quantity - howManyThirdMangoes) * price; // your code here
  }
}