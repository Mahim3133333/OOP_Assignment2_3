public class LibraryMain {
    public static void main(String[] args) {

        Book book1 = new Book("Introduction to Java Programming",
                "John Smith", 2020);

        Book book2 = new Book("Data Structures and Algorithms",
                "Jane Doe", 2018);

        Book book3 = new Book("The Art of Fiction",
                "Alice Johnson", 2019);

        Library library = new Library();

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        System.out.println("Library Catalog:");
        library.displayBooks();

        System.out.println("\nBooks by Author \"Jane Doe\":");
        library.findBooksByAuthor("Jane Doe");
        System.out.println("\nAfter borrowing a book:");
        library.borrowBook("Data Structures and Algorithms");
        library.displayBooks();

        System.out.println("\nAfter returning the book:");
        library.returnBook(book2);
        library.displayBooks();
        System.out.println("\nBook availability:");

        System.out.println("Is The Art of Fiction available? "
                + library.isBookAvailable("The Art of Fiction"));

        System.out.println("Is Harry Potter available? "
                + library.isBookAvailable("Harry Potter"));
        book1.setRating(4.5);
        book1.addReview("Very good book.");
        book1.addReview("Easy to understand.");

        book2.setRating(4.0);
        book3.setRating(5.0);

        System.out.println("\nBook ratings and reviews:");
        System.out.println("Book: " + book1.getTitle());
        System.out.println("Rating: " + book1.getRating());
        System.out.println("Reviews: " + book1.getReviews());
        System.out.println("\nLibrary Statistics:");

        System.out.println("Average book rating: "
                + library.getAverageBookRating());

        System.out.println("Most reviewed book: "
                + library.getMostReviewedBook().getTitle());
        User user1 = new User("John", 22);
        User user2 = new User("Anna", 25);

        library.addUser(user1);
        library.addUser(user2);

        user1.borrowBook(book1, library);
        user2.borrowBook(book2, library);

        System.out.println("\nLibrary users:");
        library.displayUsers();

        user1.returnBook(book1, library);

        System.out.println("\nAfter returning the book:");
        System.out.println("Book available: "
                + library.isBookAvailable(book1.getTitle()));

        System.out.println("\nFound user: "
                + library.findUser("John").getName());

        user2.returnBook(book2, library);
        library.removeUser(user2);

        System.out.println("\nUpdated user list:");
        library.displayUsers();
    }
}