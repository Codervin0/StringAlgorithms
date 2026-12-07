public class StringAlgorithmsV1 {

    /**
     * Challenge 1:
     * Write a method that takes a String 'word' and returns
     * a String where each character is placed on its own line.
     */
   public static String printCharacters(String word) {
        // TODO: Implement this method
	   String output = "";
	   for (int ii = 0; ii < word.length() ; ii++) {
		   output += word.substring(ii, ii + 1) + "\n";
	   }
      return output;
   }


    /**
     * Challenge 2:
     * Write a method that takes a String 'word' and returns
     * a new String with the characters reversed.
     */
   public static String reverseWord(String word) {
        // TODO: Implement this method
	   String output = "";
	   for (int ii = word.length() - 1; ii >= 0 ; ii--) {
		output += word.charAt(ii);
	   }
      return output;
   }


    /**
     * Challenge 3:
     * Write a method that takes a String 'sentence' and returns
     * the sentence with the first letter of each word capitalized.
     */
   public static String capitalizeString(String sentence) {
        // TODO: Implement this method
	   String output = "";
	   boolean shouldCap = true;
	   for (int ii = 0; ii < sentence.length() ; ii++) {
	   	String letter = sentence.substring(ii, ii + 1);
	   	if (shouldCap) {
	   		letter = letter.toUpperCase();
	           }
                   output += letter;
                   shouldCap = letter.equals(" ");
	   }
      return output;
   }


    /**
     * Challenge 4:
     * Write a method that takes a String 'word' and returns true
     * if the word is a palindrome (ignoring case), false otherwise.
     */
    public static boolean detectPalindrome(String word) {

	   for (int ii = 0; ii < (word.length() / 2) ; ii++) {
 		   int startIndex = ii;
		   String start = word.substring(ii, ii + 1);
		   int endIndex = word.length() - ii;
            String end = word.substring(endIndex - 1, endIndex);
		   if (start != end) {
			return false;
		   }
	   }
      return true;
    }


    /**
     * Challenge 5:
     * Write a method that takes a String 'word' and returns the
     * first character that appears exactly once. If no such
     * character exists, return a space ' '.
     */
    public static char firstUniqueChar(String word) {
      String reversed = reverseWord(word);
 	   for (int ii = 0; ii < word.length(); ii++) {
		   char letter = word.charAt(ii);
         if (word.indexOf(letter) == word.lastIndexOf(letter)) {
			return letter;
         }
	   }
    return ' ';
    }


    /**
     * Main method:
     * Test each method at least once.
     */
    public static void main(String[] args) {

        // TODO: Add test calls for each challenge method
        
        System.out.println("Testing printCharacters:" + printCharacters("John"));
        // Example:
        // System.out.println(printCharacters("hello"));

        System.out.println("\nTesting reverseWord:" + reverseWord("jimmy"));
        // Example:
        // System.out.println(reverseWord("hello"));

        System.out.println("\nTesting capitalizeString:" + capitalizeString("i havent found the shift key"));
        // Example:
        // System.out.println(capitalizeString("the quick brown fox"));

        System.out.println("\nTesting detectPalindrome:" + detectPalindrome("tacocat"));
        // Example:
        // System.out.println(detectPalindrome("racecar"));

        System.out.println("\nTesting firstUniqueChar:" + firstUniqueChar("baby"));
        // Example:
        // System.out.println(firstUniqueChar("swiss"));
    }
}
