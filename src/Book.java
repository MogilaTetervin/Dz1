public class Book {
    // Поля класса
    private String title;          // название книги
    private String author;         // ФИО автора
    private int year;              // год выпуска
    private String publisher;      // название издательства
    private String genre;          // жанр книги
    private int pages;             // количество страниц

    // ========== КОНСТРУКТОРЫ ==========

    // Конструктор по умолчанию
    public Book() {
        this.title = "Неизвестно";
        this.author = "Неизвестно";
        this.year = 0;
        this.publisher = "Неизвестно";
        this.genre = "Неизвестно";
        this.pages = 0;
    }

    // Конструктор с названием и автором
    public Book(String title, String author) {
        this();
        this.title = title;
        this.author = author;
    }

    // Конструктор с основными параметрами
    public Book(String title, String author, int year, String publisher) {
        this(title, author);
        this.year = year;
        this.publisher = publisher;
    }

    // Полный конструктор со всеми параметрами
    public Book(String title, String author, int year,
                String publisher, String genre, int pages) {
        this(title, author, year, publisher);
        this.genre = genre;
        this.pages = pages;
    }

    public void setData(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    // ========== ГЕТТЕРЫ (получение данных) ==========

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public String getPublisher() {
        return publisher;
    }

    public String getGenre() {
        return genre;
    }

    public int getPages() {
        return pages;
    }
    public void setTitle(String title) {
        if (title != null && !title.trim().isEmpty()) {
            this.title = title;
        }
    }

    public void setAuthor(String author) {
        if (author != null && !author.trim().isEmpty()) {
            this.author = author;
        }
    }

    // Перегруженный сеттер для автора (имя и фамилия отдельно)
    public void setAuthor(String firstName, String lastName) {
        this.author = firstName + " " + lastName;
    }

    public void setYear(int year) {
        if (year >= 0 && year <= 2024) {
            this.year = year;
        }
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setPages(int pages) {
        if (pages > 0) {
            this.pages = pages;
        }
    }
    public void displayInfo() {
        System.out.println("=== Информация о книге ===");
        System.out.println("Название: " + title);
        System.out.println("Автор: " + author);
        System.out.println("Год выпуска: " + year);
        System.out.println("Издательство: " + publisher);
        System.out.println("Жанр: " + genre);
        System.out.println("Количество страниц: " + pages);
    }

    // Краткий вывод информации
    public void displayShortInfo() {
        System.out.println("\"" + title + "\" - " + author + " (" + year + ")");
    }

    // Перегруженный метод вывода с форматом
    public void displayInfo(boolean detailed) {
        if (detailed) {
            displayInfo();
        } else {
            displayShortInfo();
        }
    }

    // ========== ДОПОЛНИТЕЛЬНЫЕ МЕТОДЫ ==========

    // Проверка является ли книга антикварной (старше 50 лет)
    public boolean isAntique() {
        return (2024 - year) > 50;
    }

    // Проверка является ли книга толстой
    public boolean isThick() {
        return pages > 500;
    }

    // Метод для получения информации в виде строки
    public String getInfo() {
        return "Книга: " + title + ", Автор: " + author + ", " + year + " год";
    }
}
