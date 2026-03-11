package Wednesday11;

// Book class
class Book {
    int bookId;
    String title;
    String author;
    boolean isIssued;

    // Constructor
    Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    // Method to issue book
    void issueBook() {
        if (!isIssued) {
            isIssued = true;
            System.out.println("Book issued successfully.");
        } else {
            System.out.println("Book is already issued.");
        }
    }

    // Method to return book
    void returnBook() {
        if (isIssued) {
            isIssued = false;
            System.out.println("Book returned successfully.");
        } else {
            System.out.println("Book was not issued.");
        }
    }

    // Display book details
    void displayBook() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Issued: " + isIssued);
    }
}


// Member class
class Member {
    int memberId;
    String name;

    Member(int memberId, String name) {
        this.memberId = memberId;
        this.name = name;
    }

    void displayMember() {
        System.out.println("Member ID: " + memberId);
        System.out.println("Name: " + name);
    }
}


// Main class
public class LibraryManagement {
    public static void main(String[] args) {

        Book b1 = new Book(101, "Java Basics", "James Gosling");
        Member m1 = new Member(1, "Rahul");

        System.out.println("Book Details:");
        b1.displayBook();

        System.out.println("\nMember Details:");
        m1.displayMember();

        System.out.println("\nIssuing Book...");
        b1.issueBook();

        System.out.println("\nReturning Book...");
        b1.returnBook();
    }
}