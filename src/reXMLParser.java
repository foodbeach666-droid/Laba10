import org.w3c.dom.*;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.util.Scanner;
public class reXMLParser {
    private static final String FILE_PATH = "library.xml";
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== XML ПАРСЕР ===");
            System.out.println("1. Показать все книги");
            System.out.println("2. Добавить книгу");
            System.out.println("3. Поиск по автору");
            System.out.println("4. Поиск по году");
            System.out.println("5. Удалить книгу по названию");
            System.out.println("0. Выход");
            System.out.print("Выберите действие: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1 -> showBooks();
                case 2 -> addBook(scanner);
                case 3 -> searchByAuthor(scanner);
                case 4 -> searchByYear(scanner);
                case 5 -> deleteBook(scanner);
                case 0 -> {
                    System.out.println("Выход...");
                    return;
                }
                default -> System.out.println("Неверный выбор!");
            }
        }
    }
    private static Document loadXML() throws Exception {
        File file = new File(FILE_PATH);
        DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        return builder.parse(file);
    }
    private static void saveXML(Document doc) throws Exception {
        Transformer transformer = TransformerFactory.newInstance().newTransformer();
        transformer.transform(new DOMSource(doc), new StreamResult(new File(FILE_PATH)));
    }
    private static void showBooks() throws Exception {
        Document doc = loadXML();
        NodeList books = doc.getElementsByTagName("book");
        System.out.println("\n=== СПИСОК КНИГ ===");
        for (int i = 0; i < books.getLength(); i++) {
            Element book = (Element) books.item(i);
            System.out.println("Название: " + book.getElementsByTagName("title").item(0).getTextContent());
            System.out.println("Автор: " + book.getElementsByTagName("author").item(0).getTextContent());
            System.out.println("Год: " + book.getElementsByTagName("year").item(0).getTextContent());
            System.out.println("-------------------------");
        }
    }
    private static void addBook(Scanner scanner) throws Exception {
        Document doc = loadXML();
        Element root = doc.getDocumentElement();
        System.out.print("Введите название: ");
        String title = scanner.nextLine();
        System.out.print("Введите автора: ");
        String author = scanner.nextLine();
        System.out.print("Введите год: ");
        String year = scanner.nextLine();
        Element book = doc.createElement("book");
        Element titleEl = doc.createElement("title");
        titleEl.setTextContent(title);
        Element authorEl = doc.createElement("author");
        authorEl.setTextContent(author);
        Element yearEl = doc.createElement("year");
        yearEl.setTextContent(year);
        book.appendChild(titleEl);
        book.appendChild(authorEl);
        book.appendChild(yearEl);
        root.appendChild(book);
        saveXML(doc);
        System.out.println("Книга добавлена!");
    }
    private static void searchByAuthor(Scanner scanner) throws Exception {
        Document doc = loadXML();
        System.out.print("Введите автора: ");
        String author = scanner.nextLine();
        NodeList books = doc.getElementsByTagName("book");
        System.out.println("\n=== РЕЗУЛЬТАТЫ ПОИСКА ===");
        for (int i = 0; i < books.getLength(); i++) {
            Element book = (Element) books.item(i);
            String a = book.getElementsByTagName("author").item(0).getTextContent();
            if (a.equalsIgnoreCase(author)) {
                System.out.println("Название: " + book.getElementsByTagName("title").item(0).getTextContent());
                System.out.println("Год: " + book.getElementsByTagName("year").item(0).getTextContent());
                System.out.println("-------------------------");
            }
        }
    }
    private static void searchByYear(Scanner scanner) throws Exception {
        Document doc = loadXML();
        System.out.print("Введите год: ");
        String year = scanner.nextLine();
        NodeList books = doc.getElementsByTagName("book");
        System.out.println("\n=== РЕЗУЛЬТАТЫ ПОИСКА ===");
        for (int i = 0; i < books.getLength(); i++) {
            Element book = (Element) books.item(i);
            String y = book.getElementsByTagName("year").item(0).getTextContent();

            if (y.equals(year)) {
                System.out.println("Название: " + book.getElementsByTagName("title").item(0).getTextContent());
                System.out.println("Автор: " + book.getElementsByTagName("author").item(0).getTextContent());
                System.out.println("-------------------------");
            }
        }
    }
    private static void deleteBook(Scanner scanner) throws Exception {
        Document doc = loadXML();
        NodeList books = doc.getElementsByTagName("book");
        System.out.print("Введите название книги для удаления: ");
        String title = scanner.nextLine();
        for (int i = 0; i < books.getLength(); i++) {
            Element book = (Element) books.item(i);
            String t = book.getElementsByTagName("title").item(0).getTextContent();
            if (t.equalsIgnoreCase(title)) {
                book.getParentNode().removeChild(book);
                saveXML(doc);
                System.out.println("Книга удалена!");
                return;
            }
        }
        System.out.println("Книга не найдена.");
    }
}

