import java.util.List;
import java.util.Comparator;
import java.util.stream.Collectors;

public class BookController { // Клас контролер, який керує роботою зі списком книг
    private final List<Book> books; // Список книг
    private final BookView view; // View для виводу інформації

    public BookController(List<Book> books, BookView view) { // Конструктор для ініціалізації контролера
        this.books = books;
        this.view = view;
    }

    public void showAllBooks() { // Показує всі книги
        view.printBookList(books);
    }
 
    public void showBooksByAuthor(String author) { // Пошук книг за автором
        List<Book> result = books.stream()
                .filter(b -> b.getAuthor().equalsIgnoreCase(author)) // Фільтруємо за автором
                .collect(Collectors.toList());
        view.printBookList(result);
    }

    public void showBooksByPublisher(String publisher) {  // Пошук книг за видавництвом
        List<Book> result = books.stream()
                .filter(b -> b.getPublisher().equalsIgnoreCase(publisher)) // Фільтруємо за видавництвом
                .collect(Collectors.toList());
        view.printBookList(result);
    }

    public void showBooksAfterYear(int year) { // Пошук книг, виданих після певного року
        List<Book> result = books.stream()
                .filter(b -> b.getYear() > year) // Беремо книги з роком видання більшим за заданий
                .collect(Collectors.toList());
        view.printBookList(result);
    }

    public void sortBooksByPublisher() { // Сортування книг за видавництвом
        books.sort(Comparator.comparing(Book::getPublisher)); // Використовуємо Comparator для сортування
        showAllBooks();
    }
}
