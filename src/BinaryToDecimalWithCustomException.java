import java.util.Scanner;

// Custom Exception class
class BinaryFormatException extends Exception {
    public BinaryFormatException(String message) {
        super(message);
    }
}

public class BinaryToDecimalWithCustomException {
    public static int bin2Dec(String binaryString) throws BinaryFormatException {
        // Check if string is binary
        for (char c : binaryString.toCharArray()) {
            if (c != '0' && c != '1') {
                throw new BinaryFormatException("Not a binary number");
            }
        }

        // Convert binary to decimal
        int decimal = 0;
        for (int i = 0; i < binaryString.length(); i++) {
            decimal = decimal * 2 + (binaryString.charAt(i) - '0');
        }
        return decimal;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a binary number: ");
        String binaryString = input.nextLine();

        try {
            int decimal = bin2Dec(binaryString);
            System.out.println("The decimal value is " + decimal);
        } catch (BinaryFormatException ex) {
            System.out.println(ex.getMessage());
        }

        input.close();
    }
}
