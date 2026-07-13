public class Main {
    public static void main(String[] args) {
        Book book = new Book("Lap trinh Java", "Nguyen Van B", 150000.0);

        System.out.println("Title: " + book.title + " - Author: " + book.author + " - Price: " + book.price);
    }
}