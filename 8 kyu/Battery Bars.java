/*
Problem:
  Your phone shows its battery as a row of 5 bars. Each full bar represents 20% of charge. 
  A bar only lights up when its whole 20% is reached. Represent the phone battery indicator using ASCII text. 

Inputs:
  - Integer

Outputs:
  - String

Examples:
battery_bars(100)  # => "[#####]"
battery_bars(70)   # => "[###..]"
battery_bars(20)   # => "[#....]"
battery_bars(19)   # => "[.....]"
battery_bars(0)    # => "[.....]"

Algorithm:
  - Create integer variable numBars equal to the input number divided by 20
  - Create string variable batteryIndicator and initialize it to "["
  - Iterate from 1 to 5 using index variable i
    - If i less than or equal to numBars,
      - Append a "#" charactor to batteryIndicator
    - Else,
      - Append a "." charactor to batteryIndicator
  - Append a "]" charactor to batteryIndicator
  - Return batteryIndicator
*/

public class Kata {
  public static String batteryBars(int percent) {
    int numBars = percent / 20;
    String batteryIndicator = "[";
    
    for (int i = 1; i <= 5; i++) {
      if (i <= numBars) {
        batteryIndicator += "#";
      } else {
        batteryIndicator += ".";
      }
    }
    
    batteryIndicator += "]";
    
    return batteryIndicator;
  }
}