import java.util.*;

public class Driver {
    public static void main(String[] args) {
        List<Book> books = DatasetReader.readBooks("data.csv");
        

        System.out.println("All Books in dataset:");
        for (Book b : books) {
            b.printDetails();
        }

        System.out.println("\n1️⃣ Total books by George Orwell: " + countBooksByAuthor(books, "George Orwell"));
        System.out.println("\n2️⃣ All Authors: ");
        printAllAuthors(books);
        System.out.println("\n3️⃣ Books by George R. R. Martin:");
        printBooksByAuthor(books, "George R. R. Martin");
        System.out.println("\n4️⃣ Books with rating 4.9:");
        printBooksByRating(books, 4.9);
        System.out.println("\n5️⃣ Prices of books by JJ Smith:");
        printBookPricesByAuthor(books, "JJ Smith");
    }

    public static int countBooksByAuthor(List<Book> books, String author) {
        int count = 0;
        for (Book b : books) {
            if (b.getAuthor().equalsIgnoreCase(author)) {
                count++;
            }
        }
        return count;
    }

    public static void printAllAuthors(List<Book> books) {
        Set<String> authors = new HashSet<>();
        for (Book b : books) {
            authors.add(b.getAuthor());
        }
        for (String a : authors) {
            System.out.println(a);
        }
    }

    public static void printBooksByAuthor(List<Book> books, String author) {
        for (Book b : books) {
            if (b.getAuthor().equalsIgnoreCase(author)) {
                System.out.println(b.getTitle());
            }
        }
    }

    public static void printBooksByRating(List<Book> books, double rating) {
        for (Book b : books) {
            if (b.getUserRating() == rating) {
                System.out.println(b.getTitle() + " by " + b.getAuthor());
            }
        }
    }

    public static void printBookPricesByAuthor(List<Book> books, String author) {
        for (Book b : books) {
            if (b.getAuthor().equalsIgnoreCase(author)) {
                System.out.println(b.getTitle() + " - $" + b.getPrice());
            }
        }
    }
}
