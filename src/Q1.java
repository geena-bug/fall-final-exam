/*
Regina Anyaso; 00523855
 * the program displays the count of each character from a text (ignoring spaces)
 */

import java.util.Arrays;

public class Q1 {

    public static void main(String[] args) {

        // the text you will be using [Do not change this]
        String text = "the more you know the more you realize you do not know";

        // the below code is not to be changed
        String[] charCounts = countEachCharacter(text);
        System.out.println(Arrays.toString(charCounts));

        // Expected output (order may vary, spaces ignored):
        // [t:3, h:2, e:7, m:2, o:8, r:3, y:3, u:3, k:2, n:4, w:2, a:1, l:1, i:1, z:1, d:1]
    }

    // TODO: complete the method provided below
    private static String[] countEachCharacter(String text) {
        String textRemoveSpaces = text.replace(" ", "");
        char[] chars = textRemoveSpaces.toCharArray();

        // stringbuilder to save output
        StringBuilder[] output = new StringBuilder[0];

        // for loop to iterate throuh each character once
        for (int i = 0; i < chars.length; i++) {
            char currentChar = chars[i];
            boolean alreadyCounted = false;

            // this loop will check if we already counted this character
            for (StringBuilder result : output) {
                if (result.charAt(0) == currentChar) {
                    alreadyCounted = true;
                }
            }
            if (!alreadyCounted) {
                // count occurrence using the helper method
                int count = countCharacter(textRemoveSpaces, currentChar);

                // create new array with increased size
                StringBuilder[] newOutput = new StringBuilder[output.length + 1];
                System.arraycopy(output, 0, newOutput, 0, output.length);

                // Add new count
                newOutput[output.length] = new StringBuilder().append(currentChar).append(":").append(count);

                output = newOutput;
            }
        }

        // Convert stringbuilder array to string array
        String[] stringResults = new String[output.length];
        for (int i = 0; i < output.length; i++) {
            stringResults[i] = output[i].toString();
        }

        return stringResults;
    }

    // TODO: complete the method provided below
    private static int countCharacter(String textToProcess, char charToSearch) {
        int counter = 0;
        for (int i = 0; i < textToProcess.length(); i++) {
            if (textToProcess.charAt(i) == charToSearch) {
                counter++;
            }
        }
        return counter;
    }

    // below is the recursive version.
    // you are free to add parameters as and when needed.
    // CAUTION: Do not remove the provided parameters
    // You are free to use the applicable logic from above non-recursive version in your recursive version, IF YOU LIKE TO
    // TODO: complete the method provided below
    private static int countCharacterRecursive(String textToProcess, char charToSearch) {
// Create a base case to terminate recursion process
        if (textToProcess.length() == 0) {
            return 0;
        }

        // Check first character and recurse with remaining string
        return (textToProcess.charAt(0) == charToSearch ? 1 : 0)
                + countCharacterRecursive(textToProcess.substring(1), charToSearch);
    }
}
