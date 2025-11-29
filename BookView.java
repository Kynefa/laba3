import java.util.List;

public class BookView { 
    public void printBookList(List<Book> books) { // Виводить список книг
        if (books.isEmpty()) {
            System.out.println("Книги не знайдено.");// Якщо список пустий, виводимо повідомлення Книги не знайдено
            return;
        }
        for (Book book : books) { // Виводимо кожну книгу
            System.out.println(book);
        }
    }

    public void printMessage(String message) {
        System.out.println(message);
    }
}
