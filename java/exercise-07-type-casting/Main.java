public class Main {
    public static void main(String[] args) {
        double decimalValue = 45.87;
        int convertedInt = (int) decimalValue;

        int wholeNumber = 27;
        double convertedDouble = (double) wholeNumber;

        System.out.println("Original double: " + decimalValue);
        System.out.println("Double cast to int: " + convertedInt);
        System.out.println("Original int: " + wholeNumber);
        System.out.println("Int cast to double: " + convertedDouble);
    }
}
