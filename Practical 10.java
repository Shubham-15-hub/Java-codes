import java.util.*;

public class LibraryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<String> books = new ArrayList<>();
        HashMap<Integer, String> bookMap = new HashMap<>();

        int choice;

        do {
            System.out.println("\n1. Add Book");
            System.out.println("2. Delete Book");
            System.out.println("3. Search Book");
            System.out.println("4. Update Book");
            System.out.println("5. Display Books");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Book Name: ");
                    String name = sc.nextLine();

                    if (bookMap.containsKey(id)) {
                        System.out.println("Book ID already exists");
                    } else {
                        books.add(name);
                        bookMap.put(id, name);
                        System.out.println("Book added successfully");
                    }
                    break;

                case 2:
                    System.out.print("Enter Book ID: ");
                    id = sc.nextInt();

                    if (bookMap.containsKey(id)) {
                        String removed = bookMap.remove(id);
                        books.remove(removed);
                        System.out.println("Book deleted successfully");
                    } else {
                        System.out.println("Book not found");
                    }
                    break;

                case 3:
                    System.out.print("Enter Book ID: ");
                    id = sc.nextInt();

                    if (bookMap.containsKey(id)) {
                        System.out.println("Book Found: " + bookMap.get(id));
                    } else {
                        System.out.println("Book not found");
                    }
                    break;

                case 4:
                    System.out.print("Enter Book ID: ");
                    id = sc.nextInt();
                    sc.nextLine();

                    if (bookMap.containsKey(id)) {
                        System.out.print("Enter New Book Name: ");
                        name = sc.nextLine();

                        String oldName = bookMap.put(id, name);
                        books.remove(oldName);
                        books.add(name);

                        System.out.println("Book updated successfully");
                    } else {
                        System.out.println("Book not found");
                    }
                    break;

                case 5:
                    System.out.println("Library Books:");

                    for (Map.Entry<Integer, String> entry : bookMap.entrySet()) {
                        System.out.println(entry.getKey() + " : " + entry.getValue());
                    }
                    break;

                case 6:
                    System.out.println("Exiting Library System");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 6);

        sc.close();
    }
}
