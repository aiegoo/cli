import java.util.Scanner;

public class Rq {
    private Scanner scanner;

    public Rq(Scanner scanner) {
        this.scanner = scanner;
    }

    public String getCommand() {
        return scanner.nextLine().trim();
    }

    public String getString() {
        return scanner.nextLine().trim();
    }

    public int getInt() {
        String input = scanner.nextLine().trim();
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format. Returning 0.");
            return 0;
        }
    }
}
