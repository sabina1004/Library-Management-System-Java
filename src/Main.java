import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Library[] libraries = new Library[100];
        int libraryCount = 0;
        int choice = 0;

        while (choice != 5) {
            System.out.println("\n===== LIBRARY MENU =====");
            System.out.println("1. Create Library");
            System.out.println("2. Add Book");
            System.out.println("3. Show Libraries");
            System.out.println("4. Show Books");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a number.");
                sc.nextLine();
                continue;
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Library name: ");
                    String name = sc.nextLine().trim();

                    boolean exists = false;

                    for (int i = 0; i < libraryCount; i++) {
                        if (libraries[i].getName().equalsIgnoreCase(name)) {
                            exists = true;
                        }
                    }

                    if (name.isEmpty() || exists) {
                        System.out.println("Invalid or existing library name.");
                        break;
                    }

                    System.out.print("Capacity: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Enter a valid number.");
                        sc.nextLine();
                        break;
                    }

                    int capacity = sc.nextInt();
                    sc.nextLine();

                    if (capacity <= 0) {
                        System.out.println("Capacity must be positive.");
                        break;
                    }

                    if (libraryCount == libraries.length) {
                        libraries = Arrays.copyOf(
                                libraries, libraries.length * 2
                        );
                    }

                    libraries[libraryCount] = new Library(name, capacity);
                    libraryCount++;
                    System.out.println("Library created!");
                    break;

                case 2:
                    if (libraryCount == 0) {
                        System.out.println("Create a library first.");
                        break;
                    }

                    System.out.print("Book title: ");
                    String title = sc.nextLine().trim();

                    System.out.print("Quantity: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Enter a valid number.");
                        sc.nextLine();
                        break;
                    }

                    int quantity = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Choose a library:");

                    for (int i = 0; i < libraryCount; i++) {
                        System.out.println(
                                (i + 1) + ". " + libraries[i].getName());
                    }

                    System.out.print("Your choice: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid choice.");
                        sc.nextLine();
                        break;
                    }

                    int libraryChoice = sc.nextInt();
                    sc.nextLine();

                    if (libraryChoice < 1 || libraryChoice > libraryCount) {
                        System.out.println("Invalid library.");
                        break;
                    }

                    libraries[libraryChoice - 1].addBook(title, quantity);
                    break;

                case 3:
                    if (libraryCount == 0) {
                        System.out.println("No libraries yet.");
                    }

                    for (int i = 0; i < libraryCount; i++) {
                        System.out.println(libraries[i]);
                        System.out.println("----------------");
                    }
                    break;

                case 4:
                    if (libraryCount == 0) {
                        System.out.println("No libraries yet.");
                        break;
                    }

                    for (int i = 0; i < libraryCount; i++) {
                        System.out.println((i + 1) + ". " + libraries[i].getName());
                    }

                    System.out.print("Choose a library: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid choice.");
                        sc.nextLine();
                        break;
                    }

                    int selected = sc.nextInt();
                    sc.nextLine();

                    if (selected < 1 || selected > libraryCount) {
                        System.out.println("Invalid library.");
                        break;
                    }

                    libraries[selected - 1].showBooks();
                    break;

                case 5:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Choose from 1 to 5.");
            }
        }

        sc.close();
    }
}

