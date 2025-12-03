/*
 * Activity 3.3.1
 */
public class TileTester
{
  private static String[] tileValues =
  { "lion", "lion",
    "penguin", "penguin",
    "dolphin", "dolphin",
    "fox", "fox",
    "monkey", "monkey",
    "turtle", "turtle" }; 

  public static void main(String[] args)
  {
    // for (int i = 0; i < tileValues.length; i++) {
    //   System.out.println(tileValues[i]);
    // }
    /* your code here */
    int tileCount = 0;
    for (int r = 0; r < 3; r++) {
      for (int c = 0; c < 4; c++) {
        // System.out.printf("%s ", tileValues[tileCount]); // used for testing only
        tileCount++;
      }
      // System.out.println(); // used for testing only
    }
    
  }
}
