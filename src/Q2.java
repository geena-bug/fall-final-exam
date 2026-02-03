import java.util.Arrays;
/*
Regina Anyaso; 00523855
program to display the product of digits
 */
public class Q2 {

    public static void main(String []args){

        int []values = {523, 7, 2121, 8};
        int []sortedValues = sortByProductOfDigits(values);

        System.out.println(Arrays.toString(sortedValues));

        // expected output (based on product of digits)
        // [2121, 7, 8, 523]

        // Explanation of expected output
        // 523 -> 5*2*3 = 30
        // 7   -> 7
        // 2121-> 2*1*2*1 = 4
        // 8   -> 8

    }

    private static int[] sortByProductOfDigits(int[] values) {

        for(int index = 0 ; index < values.length ; index++) {
            for(int j = index+1 ; j < values.length ; j++ ){

                // TODO: write the required code which will sort values as per the product of digits
                int firstValue = productOfDigits(values[index]);
                int secondValue = productOfDigits(values[j]);

                if (firstValue > secondValue) {
// swap elements of the array
                    int temporaryHolder = values[index];
                    values[index] = values[j];
                    values[j] = temporaryHolder;
                }
            }
        }

        return values;
    }

    // DO NOT change the below code
    private static int productOfDigits(int number) {

        if (number == 0) {
            return 0;
        }

        int product = 1;
        for (; number > 0 ; number /= 10) {
            product *= (number % 10);
        }
        return product;
    }

    // TODO: rewrite productOfDigits method with recursion
    private static int productOfDigitsRc(int number) {
        // base case to terminate the recursion process
        if (number == 0) {
            return 0;
        }
        if (number < 10) {
            return number;
        }

        return (number % 10) * productOfDigitsRc(number / 10);
    }

}
