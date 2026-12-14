import java.util.ArrayList;

public class User {

    private String name;
    private int age;
    private ArrayList<Book> borrowedBooks = new ArrayList<>();

    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void borrowBook(Book book, Library library) {
        if (library.isBookAvailable(book.getTitle())) {
            library.borrowBook(book.getTitle());
            borrowedBooks.add(book);
        }
    }

    public void returnBook(Book book, Library library) {
        if (borrowedBooks.remove(book)) {
            library.returnBook(book);
        }
    }

    public void displayBorrowedBooks() {
        for (Book book : borrowedBooks) {
            System.out.println(book.getTitle());
        }
    }
}