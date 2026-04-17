package again1Collection.libraryVesterossa;

import java.util.Map;

import static again1Collection.libraryVesterossa.Main.books;

public class LibrarySystem {

    public void addBook(Book book, String location) {
        if (books.containsKey(book)) {
            System.out.println("Книга " + book.getTitle() + " уже есть!");
        }
        else {
            books.put(book, location);
            System.out.println("Добавлена книга " + book.getTitle() + "!");
        }
    }

    public String findBook(String title, String author, int year) {
        Book foundBook = findBookByDetails(title, author, year);

        if (foundBook != null) {
            String location = books.get(foundBook);
            System.out.println("Книга '" + title + "' находится: " + location);
            return location;
        } else {
            System.out.println("Книга не найдена: " + title);
            return null;
        }
    }

    public boolean removeBook(String title, String author, int year) {
        Book bookToRemove = findBookByDetails(title, author, year);

        if (bookToRemove != null) {
            books.remove(bookToRemove);
            System.out.println("Удалена книга: " + title + " (" + author + ", " + year + ")");
            return true;
        }
        else {
            System.out.println("Книга не найдена: " + title);
            return false;
        }
    }

    private Book findBookByDetails(String title, String author, int year) {
        for (Book book : books.keySet()) {
            if (book.getTitle().equalsIgnoreCase(title) &&
                    book.getAuthor().equalsIgnoreCase(author) &&
                    book.getYear() == year) {
                return book;
            }
        }

        return null;
    }

    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("\nБиблиотека пуста.");
            return;
        }

        System.out.println("Всего книг: " + books.size());

        for (Map.Entry<Book, String> entry : books.entrySet()) {
            System.out.println(entry.getKey() + " находится на полке " + entry.getValue());
        }
    }
}
