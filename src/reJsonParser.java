import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Iterator;
import java.util.Scanner;
public class reJsonParser {
    private static final String FILE_PATH = "example-json.json";
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== JSON ПАРСЕР ===");
            System.out.println("1. Показать все книги");
            System.out.println("2. Добавить книгу");
            System.out.println("3. Поиск по автору");
            System.out.println("4. Удалить книгу по названию");
            System.out.println("0. Выход");
            System.out.print("Выберите действие: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1 -> showBooks();
                case 2 -> addBook(scanner);
                case 3 -> searchByAuthor(scanner);
                case 4 -> deleteBook(scanner);
                case 0 -> {
                    System.out.println("Выход...");
                    return;
                }
                default -> System.out.println("Неверный выбор!");
            }
        }
    }
    private static JSONObject loadJSON() throws Exception {
        JSONParser parser = new JSONParser();
        return (JSONObject) parser.parse(new FileReader(FILE_PATH));
    }
    private static void saveJSON(JSONObject jsonObject) throws Exception {
        FileWriter writer = new FileWriter(FILE_PATH);
        writer.write(jsonObject.toJSONString());
        writer.close();
    }
    private static void showBooks() throws Exception {
        JSONObject jsonObject = loadJSON();
        JSONArray books = (JSONArray) jsonObject.get("books");
        System.out.println("\n=== СПИСОК КНИГ ===");
        for (Object obj : books) {
            JSONObject book = (JSONObject) obj;
            System.out.println("Название: " + book.get("title"));
            System.out.println("Автор: " + book.get("author"));
            System.out.println("Год: " + book.get("year"));
            System.out.println("-------------------------");
        }
    }
    private static void addBook(Scanner scanner) throws Exception {
        JSONObject jsonObject = loadJSON();
        JSONArray books = (JSONArray) jsonObject.get("books");
        System.out.print("Введите название: ");
        String title = scanner.nextLine();
        System.out.print("Введите автора: ");
        String author = scanner.nextLine();
        System.out.print("Введите год: ");
        String year = scanner.nextLine();
        JSONObject newBook = new JSONObject();
        newBook.put("title", title);
        newBook.put("author", author);
        newBook.put("year", year);
        books.add(newBook);
        saveJSON(jsonObject);
        System.out.println("Книга добавлена!");
    }
    private static void searchByAuthor(Scanner scanner) throws Exception {
        JSONObject jsonObject = loadJSON();
        JSONArray books = (JSONArray) jsonObject.get("books");
        System.out.print("Введите автора: ");
        String author = scanner.nextLine();
        System.out.println("\n=== РЕЗУЛЬТАТЫ ПОИСКА ===");
        boolean found = false;
        for (Object obj : books) {
            JSONObject book = (JSONObject) obj;
            String bookAuthor = (String) book.get("author");
            if (author.equalsIgnoreCase(bookAuthor)) {
                System.out.println("Название: " + book.get("title"));
                System.out.println("Год: " + book.get("year"));
                System.out.println("--------------------------");
                found = true;
            }
        }
        if (!found) {
            System.out.println("Книги с таким автором не найдены.");
        }
    }
    private static void deleteBook(Scanner scanner) throws Exception {
        JSONObject jsonObject = loadJSON();
        JSONArray books = (JSONArray) jsonObject.get("books");
        System.out.print("Введите название книги для удаления: ");
        String title = scanner.nextLine();
        Iterator iterator = books.iterator();
        boolean found = false;
        while (iterator.hasNext()) {
            JSONObject book = (JSONObject) iterator.next();
            if (title.equalsIgnoreCase((String) book.get("title"))) {
                iterator.remove();
                found = true;
            }
        }
        if (found) {
            saveJSON(jsonObject);
            System.out.println("Книга удалена!");
        } else {
            System.out.println("Книга не найдена.");
        }
    }
}
