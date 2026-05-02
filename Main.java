import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class Main {
    static ArrayList<Book> books = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        loadFromFile();

        do {
            System.out.println("\n===== JAVA LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("Total Books in Library: " + books.size());
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Search Book");
            System.out.println("6. Delete Book");
            System.out.println("7. Exit");
            System.out.print("Enter Choice: ");

            try {
                choice = input.nextInt();
            } catch (Exception e) {
                System.out.println("Invalid Input!");
                input.nextLine();
                choice = 0;
            }

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    viewBooks();
                    break;
                case 3:
                    issueBook();
                    break;
                case 4:
                    returnBook();
                    break;
                case 5:
                    searchBook();
                    break;
                case 6:
                    deleteBook();
                    break;
                case 7:
                    System.out.println("Thank you for using Library Management System!");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 7);
    }

    public static void addBook() {
    System.out.print("Enter Book ID: ");
    int id = input.nextInt();
    input.nextLine();

    for (Book b : books) {
        if (b.getId() == id) {
            System.out.println("Book ID already exists!");
            return;
        }
    }

    System.out.print("Enter Title: ");
    String title = input.nextLine();

    System.out.print("Enter Author: ");
    String author = input.nextLine();

    books.add(new Book(id, title, author, false));
    saveToFile();

    System.out.println("Book Added Successfully!");
}

public static void viewBooks() {
    if (books.isEmpty()) {
        System.out.println("No Books Available.");
    } else {
        for (Book b : books) {
            b.displayInfo();
        }
    }
}

public static void issueBook() {
    System.out.print("Enter Book ID to Issue: ");
    int id = input.nextInt();

    for (int i = 0; i < books.size(); i++) {
        Book b = books.get(i);

        if (b.getId() == id) {
            if (b.getIsIssued()) {
                System.out.println("Book already issued!");
                return;
            }

            System.out.print("Enter Number of Days Issued: ");
            int days = input.nextInt();

            books.set(i, new IssuedBook(b.getId(), b.getTitle(), b.getAuthor(), true, days));
            saveToFile();

            System.out.println("Book Issued Successfully!");
            return;
        }
    }

    System.out.println("Book Not Found.");
}

public static void returnBook() {
    System.out.print("Enter Book ID to Return: ");
    int id = input.nextInt();

    for (int i = 0; i < books.size(); i++) {
        Book b = books.get(i);

        if (b.getId() == id) {
            if (!b.getIsIssued()) {
                System.out.println("This book is not issued.");
                return;
            }

            int fine = 0;

            if (b instanceof IssuedBook) {
                IssuedBook ib = (IssuedBook) b;

                if (ib.getIssueDays() > 7) {
                    fine = (ib.getIssueDays() - 7) * 20;
                }
            }

            books.set(i, new Book(b.getId(), b.getTitle(), b.getAuthor(), false));
            saveToFile();

            System.out.println("Book Returned Successfully!");
            System.out.println("Fine Amount: Rs." + fine);
            return;
        }
    }

    System.out.println("Book Not Found.");
}

public static void searchBook() {
    input.nextLine();
    System.out.print("Enter Book Title to Search: ");
    String title = input.nextLine();

    boolean found = false;

    for (Book b : books) {
        if (b.getTitle().equalsIgnoreCase(title)) {
            b.displayInfo();
            found = true;
        }
    }

    if (!found) {
        System.out.println("Book Not Found.");
    }
}

public static void saveToFile() {
    try {
        FileWriter writer = new FileWriter("books.txt");

        for (Book b : books) {
            if (b instanceof IssuedBook) {
                IssuedBook ib = (IssuedBook) b;
                writer.write(ib.getId() + "," + ib.getTitle() + "," + ib.getAuthor() + ",true," + ib.getIssueDays() + "\n");
            } else {
                writer.write(b.getId() + "," + b.getTitle() + "," + b.getAuthor() + ",false,0\n");
            }
        }

        writer.close();
    } catch (Exception e) {
        System.out.println("Error Saving File.");
    }
}

public static void deleteBook() {
    System.out.print("Enter Book ID to Delete: ");
    int id = input.nextInt();

    for (int i = 0; i < books.size(); i++) {
        if (books.get(i).getId() == id) {
            books.remove(i);
            saveToFile();
            System.out.println("Book Deleted Successfully!");
            return;
        }
    }

    System.out.println("Book Not Found.");
}

public static void loadFromFile() {
    try {
        File file = new File("books.txt");

        if (!file.exists()) {
            return;
        }

        Scanner reader = new Scanner(file);

        while (reader.hasNextLine()) {
            String line = reader.nextLine();
            String[] data = line.split(",");

            int id = Integer.parseInt(data[0]);
            String title = data[1];
            String author = data[2];
            boolean issued = Boolean.parseBoolean(data[3]);
            int days = Integer.parseInt(data[4]);

            if (issued) {
                books.add(new IssuedBook(id, title, author, true, days));
            } else {
                books.add(new Book(id, title, author, false));
            }
        }

        reader.close();
    } catch (Exception e) {
        System.out.println("Error Loading File.");
    }
}

}
