import java.util.Scanner;

public class NumberSystemConverter {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Number System Converter =====");
            System.out.println("1. Decimal to Binary");
            System.out.println("2. Decimal to Octal");
            System.out.println("3. Decimal to Hexadecimal");
            System.out.println("4. Binary to Decimal");
            System.out.println("5. Octal to Decimal");
            System.out.println("6. Hexadecimal to Decimal");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Decimal number: ");
                    int dec1 = sc.nextInt();
                    System.out.println("Binary: " + Integer.toBinaryString(dec1));
                    break;

                case 2:
                    System.out.print("Enter Decimal number: ");
                    int dec2 = sc.nextInt();
                    System.out.println("Octal: " + Integer.toOctalString(dec2));
                    break;

                case 3:
                    System.out.print("Enter Decimal number: ");
                    int dec3 = sc.nextInt();
                    System.out.println("Hexadecimal: " + Integer.toHexString(dec3).toUpperCase());
                    break;

                case 4:
                    System.out.print("Enter Binary number: ");
                    String bin = sc.next();
                    int decimalFromBin = Integer.parseInt(bin, 2);
                    System.out.println("Decimal: " + decimalFromBin);
                    break;

                case 5:
                    System.out.print("Enter Octal number: ");
                    String oct = sc.next();
                    int decimalFromOct = Integer.parseInt(oct, 8);
                    System.out.println("Decimal: " + decimalFromOct);
                    break;

                case 6:
                    System.out.print("Enter Hexadecimal number: ");
                    String hex = sc.next();
                    int decimalFromHex = Integer.parseInt(hex, 16);
                    System.out.println("Decimal: " + decimalFromHex);
                    break;

                case 7:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}