import java.util.Arrays;
/*
Regina Anyaso; 00523855
Program to display the statistics of words in aa sentence
 */
public class Q3 {

    final static int INDEX_WORD = 0;
    final static int INDEX_LENGTH = 1;
    final static int INDEX_CONSONANTS = 2;
    final static int INDEX_VOWELS = 3;

    public static void main(String []args) {

        // the text you will be using [Do not change this]
        String text = "the quick brown fox jumps over the lazy dog";

        // Do not change the below statement
        String [][]wordStats = calculateWordStats(text);

        // the method to display
        // output format explanation
        // [word: length: vowels: consonants]
        display2DArray(wordStats);
        // generated output
        //the 3 th e
        //quick 5 qck ui
        //brown 5 brwn o
        //fox 3 fx o
        //jumps 5 jmps u
        //over 4 vr oe
        //the 3 th e
        //lazy 4 lzy a
        //dog 3 dg o

        display2DArrayYourVersion(wordStats);
        // expected output

        //the        03 th         e
        //quick      05 qck        ui
        //brown      05 brwn       o
        //fox        03 fx         o
        //jumps      05 jmps       u
        //over       04 vr         oe
        //the        03 th         e
        //lazy       04 lzy        a
        //dog        03 dg         o

    }



    private static String[][] calculateWordStats(String text) {

        String [][]computedWordStatistics = new String[(int) Arrays.stream(text.split(" ")).count()][4];

        String []words = text.split(" ");
        for (int index = 0 ; index < words.length ; index++ ){
            computedWordStatistics[index][INDEX_WORD] = words[index];
            computedWordStatistics[index][INDEX_LENGTH] = getLengthAsString(words[index]);
            computedWordStatistics[index][INDEX_CONSONANTS] = extractConsonants(words[index]);
            computedWordStatistics[index][INDEX_VOWELS] = extractVowels(words[index]);
        }

        return computedWordStatistics;
    }

    // TODO: complete the method below
    private static String getLengthAsString(String word) {
        int length = word.length();
        String wordCountStr= Integer.toString(length);
        return wordCountStr;
    }

    // TODO: complete the method below
    private static String extractConsonants(String word) {
        String lowerCaseWord = word.toLowerCase();
        String consonants = "";
        for(int i = 0; i < lowerCaseWord.length(); i++){
            char currentLetter = word.charAt(i);
            boolean isThisAVowel = isVowel(currentLetter);
            if(isThisAVowel == false){
                consonants += currentLetter;
            }
        }
        return consonants;
    }

    private static boolean isVowel(char letter) {
        if(letter == 'a' || letter == 'e' || letter == 'i' || letter == 'o' || letter == 'u' || letter == 'y'){
            return true;
        }
        return false;
    }

    // TODO: complete the method below
    private static String extractVowels(String word) {
        String lowerCaseWord = word.toLowerCase();
        String vowels = "";
        for (int i = 0; i < lowerCaseWord.length(); i++) {
            char currentL = word.charAt(i);
            boolean isThisAVowel = isVowel(currentL);
            if (isThisAVowel == true) {
                vowels += currentL;
            }
        }
        return vowels;
    }

        private static void display2DArray (String[][]wordStats){
            for (String[] row : wordStats) {
                System.out.print(row[INDEX_WORD] + " ");
                System.out.print(row[INDEX_LENGTH] + " ");
                System.out.print(row[INDEX_CONSONANTS] + " ");
                System.out.print(row[INDEX_VOWELS] + " ");
                System.out.println();
            }
        }

        // TODO: complete the method below
        private static void display2DArrayYourVersion (String[][]array2D){
            System.out.println("Word\t Length\t Consonants\t Vowels");
            for (String[] row : array2D) {

                // TODO: fill in the applicable code
                System.out.printf("%-10s %2s %-10s %-10s%n", row[INDEX_WORD], row[INDEX_LENGTH], row[INDEX_CONSONANTS], row[INDEX_VOWELS]);

                System.out.println();
            }
        }


    }
