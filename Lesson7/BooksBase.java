public class BooksBase {
    private static final String[] BOOKS = {
        "Преступление и наказание", "Мастер и Маргарита",
        "Отцы и дети", "Герой нашего времени", "Евгений Онегин",
        "Мёртвые души", "Война и мир", "Анна Каренина"
    };

    public static String[] getBooks() {
        return BOOKS.clone();
    }
}
