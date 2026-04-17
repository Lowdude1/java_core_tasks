package again1Collection.libraryVesterossa;

import java.util.HashMap;
import java.util.Map;

public class Main {

    public static Map<Book, String> books= new HashMap<>();

    public static void main(String[] args) {
        LibrarySystem library = new LibrarySystem();

        Book book1 = new Book("Война и мир", "Лев Николаевич Толстой", 1869);
        Book book2 = new Book("Преступление и наказание", "Федор Достоевский", 1866);
        Book book3 = new Book("Мастер и Маргарита", "Михаил Булгаков", 1967);


        library.addBook(book1, "1 полка");
        library.addBook(book2, "2 полка");
        library.addBook(book3, "3 полка");

        library.displayAllBooks();

        library.removeBook("Война и мир", "Лев Николаевич Толстой", 1869);

        library.findBook("Мастер и Маргарита", "Михаил Булгаков", 1967);

        library.displayAllBooks();
    }
}
