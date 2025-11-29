import java.util.List;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Random;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) throws Exception {
        System.setOut(new PrintStream(System.out, true, "UTF-8"));

        List<Book> books = new ArrayList<>();
        Random random = new Random();

        books.add(new Book("Гаррі Поттер", "Дж. Роулінг", "А-БА-БА-ГА-ЛА-МА-ГА", 2000,
                100 + random.nextInt(901), 50 + random.nextInt(451)));
        books.add(new Book("Енеїда", "І. Котляревський", "Веселка", 1798,
                100 + random.nextInt(901), 50 + random.nextInt(451)));
        books.add(new Book("Пригоди Шерлока Холмса", "Артур Конан Дойл", "George Newnes Ltd", 1892,
                100 + random.nextInt(901), 50 + random.nextInt(451)));
        books.add(new Book("Лісова школа", "В. Нестайко", "Школа", 1981,
                100 + random.nextInt(901), 50 + random.nextInt(451)));
        books.add(new Book("Божественна комедія", "Д. Аліг'єрі", "Азбука", 1320,
                100 + random.nextInt(901), 50 + random.nextInt(451)));
        books.add(new Book("Лісова пісня", "Л. Українка", "Веселка", 1911,
                100 + random.nextInt(901), 50 + random.nextInt(451)));
        books.add(new Book("Гордість і упередження", "Джейн Остін", "Penguin Books", 1813,
                100 + random.nextInt(901), 50 + random.nextInt(451)));
        books.add(new Book("Вбивство на вулиці В'язів", "Агата Крісті", "HarperCollins", 1934,
                100 + random.nextInt(901), 50 + random.nextInt(451)));
        books.add(new Book("Маленький принц", "Антуан де Сент-Екзюпері", "Gallimard", 1943,
                100 + random.nextInt(901), 50 + random.nextInt(451)));
        books.add(new Book("Вбивство у Східному експресі", "Агата Крісті", "HarperCollins", 1934,
                100 + random.nextInt(901), 50 + random.nextInt(451)));

        BookView view = new BookView();
        BookController controller = new BookController(books, view);

        System.out.println("Вихідний набір книг:");
        controller.showAllBooks();

        // Випадковий пошук за автору
        List<String> authors = books.stream().map(Book::getAuthor).distinct().collect(Collectors.toList());
        String randomAuthor = authors.get(random.nextInt(authors.size())); // Вибираємо випадкового автора
        System.out.println("Випадково обраний автор для пошуку: " + randomAuthor);
        controller.showBooksByAuthor(randomAuthor);

        // Випадковий пошук за видавництву
        List<String> publishers = books.stream().map(Book::getPublisher).distinct().collect(Collectors.toList());
        String randomPublisher = publishers.get(random.nextInt(publishers.size()));
        System.out.println("Випадково обране видавництво для пошуку: " + randomPublisher);
        controller.showBooksByPublisher(randomPublisher);

        // Випадковий пошук за роком
        int randomYear = books.get(random.nextInt(books.size())).getYear();
        System.out.println("Випадково обраний рік для пошуку: " + randomYear);
        controller.showBooksAfterYear(randomYear);

        // Сортування книг за видавництвом
        System.out.println("Відсортуємо книги за видавництвом:");
        controller.sortBooksByPublisher(); // Контролер відсортовує та виводить книги
    }
}
