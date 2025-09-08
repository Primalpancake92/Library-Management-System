import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Main {
    Scanner sc = new Scanner(System.in);

    private static int getTerminalWidth() {
        try {
            Process process = new ProcessBuilder("bash", "-c", "tput cols").start();
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            return Integer.parseInt(reader.readLine().trim());
        } catch (Exception e) {
            return 160; // Fallback default
        }
    }

    private static void printBorder() {
        int consoleWidth = getTerminalWidth();
        String message = "Welcome to Malco's Library";
        String border = "*".repeat(consoleWidth);

        // Center text
        int padding = (consoleWidth - message.length()) / 2;
        String paddedMessage = " ".repeat(Math.max(0, padding-1)) + message + " ".repeat(Math.max(0, padding-1));

        System.out.println(border);
        System.out.println("*" + paddedMessage + "*");
        System.out.println(border);
    }

    public static void listOutUsers(){
        
    }

    public static void main(String[] args) {
        printBorder();
        UserDatabase Malco = new UserDatabase();
        User user1 = new User (101, "Joseph", "Swindler");
        User user2 = new User(102, "Anna", "Smith");
        User user3 = new User(103, "Michael", "Jones");
        User user4 = new User(104, "Emily", "Davis");
        User user5 = new User(105, "Christopher", "Wilson");
        Book book1 = new Book(1, "The Hitchhiker's Guide to the Galaxy", "Douglas Adams", "Science Fiction", 1979);
        Book randomBook1 = new Book(2, "Dune", "Frank Herbert", "Science Fiction", 1965);
        Book randomBook2 = new Book(3, "1984", "George Orwell", "Dystopian Fiction", 1949);
        Book randomBook3 = new Book(4, "The Hobbit", "J.R.R. Tolkien", "Fantasy", 1937);
        Book randomBook4 = new Book(5, "Pride and Prejudice", "Jane Austen", "Romance", 1813);
        System.out.println(user1);
        System.out.println(user2);
        System.out.println(user1.getBooksBorrowed());
        Malco.addUserToDatabase(user1.getUserId(), user1.getBooksBorrowed());
        System.out.println(Malco.existingUser(user1.getUserId()));
        System.out.println(Malco);
    }   
}