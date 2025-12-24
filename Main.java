package librarymanagement;

import java.util.Scanner;
import librarymanagement.controller.LibraryController;

public class Main {

    public static void main(String[] args) {

        LibraryController controller = new LibraryController();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Search Book (HashMap)");
            System.out.println("3. Search Book (Binary Search)");
            System.out.println("4. Issue Book");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();

                    controller.addBook(id, title, author);
                    System.out.println("Book added successfully!");
                    break;

                case 2:
                    System.out.print("Enter Book ID to search: ");
                    controller.searchBook(sc.nextInt());
                    break;

                case 3:
                    System.out.print("Enter Book ID to search: ");
                    controller.searchBookBinary(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Enter Book ID to issue: ");
                    int bookId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter User Name: ");
                    String user = sc.nextLine();

                    controller.issueBook(bookId, user);
                    break;

                case 5:
                    System.out.println("Exiting system...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
