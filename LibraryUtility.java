package Assessment.LibraryManagment;

import java.util.ArrayList;

public class LibraryUtility {

    public static int countTotalBooks(ArrayList<LibraryBook> books) {
        return books.size();
    }

    public static void displaySystemMessage() {
        System.out.println("Welcome to Library Management System");
    }

    public static void main(String[] args) {

        displaySystemMessage();

        LibraryBook book1 = new LibraryBook("Java Basic", 101, "Ubed Khan");
        LibraryBook book2 = new LibraryBook("The Kite Runner", 102, "Vipul", "Action Drama");

        ReferenceBook refBook = new ReferenceBook("Everything Man Know About Women", 201, "Alan");

        book1.issueBook("Vipul");
        book2.issueBook("Rakesh", 10);

        refBook.issueBook("Student");

        book1.returnBook();

        ArrayList<LibraryBook> books = new ArrayList<>();
        books.add(book1);
        books.add(book2);

        System.out.println("Total Books: " + countTotalBooks(books));
    }
}
