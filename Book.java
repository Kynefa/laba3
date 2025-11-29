public class Book { // Клас, який описує книгу
    private final String title; // Поля книги
    private final String author;
    private final String publisher;
    private final int year;
    private final int pages;
    private final double price;

    // Конструктор для ініціалізації всіх полів
    public Book(String title, String author, String publisher, int year, int pages, double price) {
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.year = year;
        this.pages = pages;
        this.price = price;
    }

    // Геттери для доступу до полів
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getPublisher() {
        return publisher;
    }

    public int getYear() {
        return year;
    }

    public int getPages() {
        return pages;
    }

    public double getPrice() {
        return price;
    }

    @Override // Вивод інформації про книгу
    public String toString() {
        return String.format("%s | %s | %s | %d | %d стор. | %.2f грн",
                title, author, publisher, year, pages, price);
    }
}
