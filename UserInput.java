import java.util.Scanner;

public class UserInput {

    // Method to get slot input
    public static int getSlot() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter slot number (1-9): ");
        int slot = sc.nextInt();
        return slot;
    }

    public static void main(String[] args) {
        int slot = getSlot();
        System.out.println("You selected slot: " + slot);
    }
}