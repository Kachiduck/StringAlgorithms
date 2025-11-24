public class StringAlgorithms {

    /**
     * Challenge 1:
     * Write a method that takes a String 'word' and returns
     * a String where each character is placed on its own line.
     */
     
    public static String printCharacters(String word) {
        // TODO: Implement this method
        String returnWord = "";
        for (int i = 0; i <= word.length()-1; i++) {
         returnWord += (word.substring(i, i+1)) + "\n";
        }
         
         
        
        return returnWord;
    }


    /**
     * Challenge 2:
     * Write a method that takes a String 'word' and returns
     * a new String with the characters reversed.
     */
    public static String reverseWord(String word2) {
        // TODO: Implement this method
        String returnWord2 = "";
        for (int i2 = word2.length(); i2 >= 1; i2--) {
         returnWord2 += (word2.substring(i2-1, i2));
         
        }

        return returnWord2;
    }


    /**
     * Challenge 3:
     * Write a method that takes a String 'sentence' and returns
     * the sentence with the first letter of each word capitalized.
     */
    public static String capitalizeString(String sentence) {
        // TODO: Implement this method
        return "";
    }


    /**
     * Challenge 4:
     * Write a method that takes a String 'word' and returns true
     * if the word is a palindrome (ignoring case), false otherwise.
     */
    public static boolean detectPalindrome(String word3) {
        // TODO: Implement this method
        String returnWord3= "";
        for (int i3 = word3.length(); i3 >= 1; i3--) {
         returnWord3 += (word3.substring(i3-1, i3));
       }
       boolean answer = true;
       if (word3.equalsIgnoreCase(returnWord3)) {
         answer = true;
       }
       else {
            answer = false;
       }
       return answer;
                  
    } 


    /**
     * Challenge 5:
     * Write a method that takes a String 'word' and returns the
     * first character that appears exactly once. If no such
     * character exists, return a space ' '.
     */
    public static char firstUniqueChar(String word) {
        // TODO: Implement this method
        return ' ';
    }


    /**
     * Main method:
     * Test each method at least once.
     */
    public static void main(String[] args) {

        // TODO: Add test calls for each challenge method
        
        System.out.println("Testing printCharacters:");
        // Example:
        // System.out.println(printCharacters("hello"));
        System.out.println(printCharacters("helloo"));

        System.out.println("\nTesting reverseWord:");
        // Example:
        // System.out.println(reverseWord("hello"));
        System.out.println(reverseWord("hello"));


        System.out.println("\nTesting capitalizeString:");
        // Example:
        // System.out.println(capitalizeString("the quick brown fox"));

        System.out.println("\nTesting detectPalindrome:");
        // Example:
        // System.out.println(detectPalindrome("racecar"));
         System.out.println(detectPalindrome("Racecar"));

        System.out.println("\nTesting firstUniqueChar:");
        // Example:
        // System.out.println(firstUniqueChar("swiss"));
    }
}
