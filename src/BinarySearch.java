import java.util.Scanner;

public class  BinarySearch {
    void main(String[] args) {
        System.out.println("Hey, please think of an integer between 1 and 1,000,000");
        guess(1,1000000);
    }

    public void guess(int low, int high) {
        try {
            if (low == high) {
                System.out.println("Your number must be " + low);
                return;
            } else {
                int midpoint = (low + high) / 2;

                Scanner sc = new Scanner(System.in);

                System.out.println("Is your number " + midpoint + "? (yes/no)");
                String answer = sc.nextLine();

                if (answer.equalsIgnoreCase("yes")) {
                    System.out.println("Great! Your number is " + midpoint+ "!");
                } else {
                    System.out.println("Is your number larger than " + midpoint + "? (yes/no)");
                    String larger = sc.nextLine();

                    if (larger.equalsIgnoreCase("yes")) {
                        guess(midpoint + 1, high);   //upper half
                    } else {
                        guess(low, midpoint - 1);    // lower half
                    }
                }
            }
        } catch (Exception e) {
            throw e;
        }
    }
}
